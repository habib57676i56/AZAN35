package com.example.core.billing

import android.app.Activity
import android.content.Context
import android.util.Log
import com.android.billingclient.api.AcknowledgePurchaseParams
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.PendingPurchasesParams
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.PurchasesUpdatedListener
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.QueryPurchasesParams
import com.android.billingclient.api.acknowledgePurchase
import com.android.billingclient.api.queryProductDetails
import com.android.billingclient.api.queryPurchasesAsync
import com.example.data.firebase.AppOperationsConfig
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.min

enum class PremiumPlanKind(val planId: String) {
    MONTHLY("MONTHLY"),
    YEARLY("YEARLY"),
    LIFETIME("LIFETIME")
}

data class BillingUiState(
    val isConnected: Boolean = false,
    val billingAvailable: Boolean = true,
    val isBusy: Boolean = false,
    val productPrices: Map<PremiumPlanKind, String> = emptyMap(),
    val loadedPlans: Set<PremiumPlanKind> = emptySet(),
    val lastSyncedPlanId: String? = null,
    val statusNotice: String? = null
)

class PlayBillingManager(
    context: Context,
    private val onVerifiedPurchaseSynced: suspend (planId: String, purchaseToken: String) -> Result<Unit>
) {
    private val appContext = context.applicationContext
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private var currentConfig = AppOperationsConfig()
    private val productDetailsByKind = mutableMapOf<PremiumPlanKind, ProductDetails>()
    private var reconnectAttempt = 0
    private var isDestroyed = false

    private val _uiState = MutableStateFlow(BillingUiState())
    val uiState: StateFlow<BillingUiState> = _uiState.asStateFlow()

    private val purchasesUpdatedListener = PurchasesUpdatedListener { billingResult, purchases ->
        when (billingResult.responseCode) {
            BillingClient.BillingResponseCode.OK -> {
                val list = purchases.orEmpty()
                if (list.isNotEmpty()) {
                    scope.launch { processPurchases(list, isRestore = false) }
                }
            }

            BillingClient.BillingResponseCode.USER_CANCELED -> {
                _uiState.update {
                    it.copy(
                        isBusy = false,
                        statusNotice = "تم إلغاء عملية الاشتراك."
                    )
                }
            }

            BillingClient.BillingResponseCode.ITEM_ALREADY_OWNED -> {
                scope.launch { restorePurchases(explicitUserAction = false) }
            }

            else -> {
                _uiState.update {
                    it.copy(
                        isBusy = false,
                        statusNotice = friendlyBillingMessage(billingResult)
                    )
                }
            }
        }
    }

    private val billingClient: BillingClient = BillingClient.newBuilder(appContext)
        .setListener(purchasesUpdatedListener)
        .enablePendingPurchases(
            PendingPurchasesParams.newBuilder()
                .enableOneTimeProducts()
                .enablePrepaidPlans()
                .build()
        )
        .build()

    fun updateOperationsConfig(config: AppOperationsConfig) {
        val skusChanged =
            config.premiumMonthlySku != currentConfig.premiumMonthlySku ||
                config.premiumYearlySku != currentConfig.premiumYearlySku ||
                config.premiumLifetimeSku != currentConfig.premiumLifetimeSku
        currentConfig = config
        if (skusChanged && billingClient.isReady) {
            scope.launch { queryCatalogProducts() }
        }
    }

    fun startConnection() {
        if (isDestroyed) return
        if (billingClient.isReady) {
            scope.launch {
                queryCatalogProducts()
                restorePurchases(explicitUserAction = false)
            }
            return
        }
        runCatching {
            billingClient.startConnection(object : BillingClientStateListener {
                override fun onBillingSetupFinished(billingResult: BillingResult) {
                    if (isDestroyed) return
                    if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                        reconnectAttempt = 0
                        _uiState.update { it.copy(isConnected = true, billingAvailable = true) }
                        scope.launch {
                            queryCatalogProducts()
                            restorePurchases(explicitUserAction = false)
                        }
                    } else {
                        val unavailable = billingResult.responseCode ==
                            BillingClient.BillingResponseCode.BILLING_UNAVAILABLE ||
                            billingResult.responseCode == BillingClient.BillingResponseCode.FEATURE_NOT_SUPPORTED
                        _uiState.update {
                            it.copy(
                                isConnected = false,
                                billingAvailable = !unavailable,
                                isBusy = false
                            )
                        }
                    }
                }

                override fun onBillingServiceDisconnected() {
                    if (isDestroyed) return
                    _uiState.update { it.copy(isConnected = false) }
                    scheduleReconnect()
                }
            })
        }.onFailure { err ->
            Log.w(TAG, "Billing startConnection error", err)
            _uiState.update { it.copy(isConnected = false, billingAvailable = false) }
        }
    }

    private fun scheduleReconnect() {
        if (isDestroyed || reconnectAttempt >= 5) return
        reconnectAttempt++
        val delayMs = min(30_000L, 1_500L shl (reconnectAttempt - 1))
        scope.launch {
            delay(delayMs)
            if (!isDestroyed && !billingClient.isReady) {
                startConnection()
            }
        }
    }

    suspend fun queryCatalogProducts() {
        if (!billingClient.isReady) return
        val monthlySku = currentConfig.premiumMonthlySku.trim()
        val yearlySku = currentConfig.premiumYearlySku.trim()
        val lifetimeSku = currentConfig.premiumLifetimeSku.trim()

        val subsProducts = listOfNotNull(
            monthlySku.takeIf { it.isNotEmpty() }?.let {
                QueryProductDetailsParams.Product.newBuilder()
                    .setProductId(it)
                    .setProductType(BillingClient.ProductType.SUBS)
                    .build()
            },
            yearlySku.takeIf { it.isNotEmpty() }?.let {
                QueryProductDetailsParams.Product.newBuilder()
                    .setProductId(it)
                    .setProductType(BillingClient.ProductType.SUBS)
                    .build()
            }
        )

        val updatedPrices = mutableMapOf<PremiumPlanKind, String>()
        val loadedKinds = mutableSetOf<PremiumPlanKind>()

        if (subsProducts.isNotEmpty()) {
            val subsResult = billingClient.queryProductDetails(
                QueryProductDetailsParams.newBuilder()
                    .setProductList(subsProducts)
                    .build()
            )
            if (subsResult.billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                subsResult.productDetailsList.orEmpty().forEach { pd ->
                    val kind = when (pd.productId) {
                        monthlySku -> PremiumPlanKind.MONTHLY
                        yearlySku -> PremiumPlanKind.YEARLY
                        else -> null
                    }
                    if (kind != null) {
                        productDetailsByKind[kind] = pd
                        loadedKinds.add(kind)
                        val price = pd.subscriptionOfferDetails
                            ?.firstOrNull()
                            ?.pricingPhases
                            ?.pricingPhaseList
                            ?.lastOrNull()
                            ?.formattedPrice
                        if (!price.isNullOrBlank()) {
                            updatedPrices[kind] = price
                        }
                    }
                }
            }
        }

        if (lifetimeSku.isNotEmpty()) {
            val inAppParams = QueryProductDetailsParams.newBuilder()
                .setProductList(
                    listOf(
                        QueryProductDetailsParams.Product.newBuilder()
                            .setProductId(lifetimeSku)
                            .setProductType(BillingClient.ProductType.INAPP)
                            .build()
                    )
                )
                .build()
            val inAppResult = billingClient.queryProductDetails(inAppParams)
            if (inAppResult.billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                inAppResult.productDetailsList.orEmpty().firstOrNull()?.let { pd ->
                    productDetailsByKind[PremiumPlanKind.LIFETIME] = pd
                    loadedKinds.add(PremiumPlanKind.LIFETIME)
                    pd.oneTimePurchaseOfferDetails?.formattedPrice?.takeIf { it.isNotBlank() }?.let { p ->
                        updatedPrices[PremiumPlanKind.LIFETIME] = p
                    }
                }
            }
        }

        _uiState.update {
            it.copy(
                productPrices = updatedPrices,
                loadedPlans = loadedKinds
            )
        }
    }

    fun launchPurchase(activity: Activity?, planKind: PremiumPlanKind) {
        if (activity == null) {
            _uiState.update {
                it.copy(statusNotice = "تعذر فتح نافذة متجر Google Play من هذه الشاشة.")
            }
            return
        }
        if (!billingClient.isReady) {
            startConnection()
            _uiState.update {
                it.copy(statusNotice = "خدمة الفوترة في Google Play غير متصلة حالياً على هذا الجهاز.")
            }
            return
        }

        val details = productDetailsByKind[planKind]
        if (details == null) {
            scope.launch {
                _uiState.update { it.copy(isBusy = true, statusNotice = null) }
                queryCatalogProducts()
                val refreshed = productDetailsByKind[planKind]
                if (refreshed == null) {
                    _uiState.update {
                        it.copy(
                            isBusy = false,
                            statusNotice = "هذه الخطة غير مفعّلة في Google Play Console بعد لهذا المعرّف."
                        )
                    }
                } else {
                    launchResolvedFlow(activity, planKind, refreshed)
                }
            }
            return
        }
        launchResolvedFlow(activity, planKind, details)
    }

    private fun launchResolvedFlow(
        activity: Activity,
        planKind: PremiumPlanKind,
        details: ProductDetails
    ) {
        val productParamsBuilder = BillingFlowParams.ProductDetailsParams.newBuilder()
            .setProductDetails(details)

        if (planKind != PremiumPlanKind.LIFETIME) {
            val offerToken = details.subscriptionOfferDetails?.firstOrNull()?.offerToken
            if (offerToken.isNullOrBlank()) {
                _uiState.update {
                    it.copy(
                        isBusy = false,
                        statusNotice = "لا يوجد عرض اشتراك نشط في Google Play لهذه الخطة."
                    )
                }
                return
            }
            productParamsBuilder.setOfferToken(offerToken)
        }

        val flowParams = BillingFlowParams.newBuilder()
            .setProductDetailsParamsList(listOf(productParamsBuilder.build()))
            .build()

        _uiState.update { it.copy(isBusy = true, statusNotice = null) }
        val result = billingClient.launchBillingFlow(activity, flowParams)
        if (result.responseCode != BillingClient.BillingResponseCode.OK) {
            _uiState.update {
                it.copy(
                    isBusy = false,
                    statusNotice = friendlyBillingMessage(result)
                )
            }
        }
    }

    fun restorePurchases(explicitUserAction: Boolean = true) {
        if (!billingClient.isReady) {
            startConnection()
            if (explicitUserAction) {
                _uiState.update {
                    it.copy(statusNotice = "يتطلب فحص المشتريات اتصالاً بمتجر Google Play على الجهاز.")
                }
            }
            return
        }

        scope.launch {
            if (explicitUserAction) {
                _uiState.update { it.copy(isBusy = true, statusNotice = null) }
            }
            val subsPurchases = billingClient.queryPurchasesAsync(
                QueryPurchasesParams.newBuilder()
                    .setProductType(BillingClient.ProductType.SUBS)
                    .build()
            )
            val inAppPurchases = billingClient.queryPurchasesAsync(
                QueryPurchasesParams.newBuilder()
                    .setProductType(BillingClient.ProductType.INAPP)
                    .build()
            )

            val combined = buildList {
                if (subsPurchases.billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                    addAll(subsPurchases.purchasesList)
                }
                if (inAppPurchases.billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                    addAll(inAppPurchases.purchasesList)
                }
            }

            if (combined.isEmpty()) {
                _uiState.update {
                    it.copy(
                        isBusy = false,
                        statusNotice = if (explicitUserAction) {
                            "لم يتم العثور على اشتراكات نشطة مرتبطة بحساب Google Play الحالي."
                        } else it.statusNotice
                    )
                }
            } else {
                processPurchases(combined, isRestore = explicitUserAction)
            }
        }
    }

    private suspend fun processPurchases(purchases: List<Purchase>, isRestore: Boolean) {
        var syncedAny = false
        var hasPending = false

        for (purchase in purchases) {
            when (purchase.purchaseState) {
                Purchase.PurchaseState.PURCHASED -> {
                    if (!purchase.isAcknowledged) {
                        val ackResult = billingClient.acknowledgePurchase(
                            AcknowledgePurchaseParams.newBuilder()
                                .setPurchaseToken(purchase.purchaseToken)
                                .build()
                        )
                        if (ackResult.responseCode != BillingClient.BillingResponseCode.OK) {
                            Log.w(TAG, "Acknowledge failed: ${ackResult.debugMessage}")
                            continue
                        }
                    }

                    val matchedPlan = resolvePlanId(purchase.products)
                    if (matchedPlan != null) {
                        onVerifiedPurchaseSynced(matchedPlan, purchase.purchaseToken)
                            .onSuccess {
                                syncedAny = true
                                _uiState.update {
                                    it.copy(
                                        isBusy = false,
                                        lastSyncedPlanId = matchedPlan,
                                        statusNotice = "تم تفعيل اشتراك محراب بريميوم بنجاح ✓"
                                    )
                                }
                            }
                            .onFailure { err ->
                                _uiState.update {
                                    it.copy(
                                        isBusy = false,
                                        statusNotice = err.localizedMessage ?: "تعذر حفظ حالة الاشتراك في السحابة."
                                    )
                                }
                            }
                    }
                }

                Purchase.PurchaseState.PENDING -> {
                    hasPending = true
                }

                else -> Unit
            }
        }

        if (!syncedAny) {
            _uiState.update {
                it.copy(
                    isBusy = false,
                    statusNotice = when {
                        hasPending -> "عملية الدفع قيد الانتظار لدى Google Play وسيتم التفعيل تلقائياً فور التأكيد."
                        isRestore -> "لا توجد مشتريات مؤكدة جاهزة للاستعادة حالياً."
                        else -> it.statusNotice
                    }
                )
            }
        }
    }

    private fun resolvePlanId(products: List<String>): String? {
        val lifetime = currentConfig.premiumLifetimeSku.trim()
        val yearly = currentConfig.premiumYearlySku.trim()
        val monthly = currentConfig.premiumMonthlySku.trim()
        return when {
            lifetime.isNotEmpty() && products.contains(lifetime) -> PremiumPlanKind.LIFETIME.planId
            yearly.isNotEmpty() && products.contains(yearly) -> PremiumPlanKind.YEARLY.planId
            monthly.isNotEmpty() && products.contains(monthly) -> PremiumPlanKind.MONTHLY.planId
            products.any { it.contains("lifetime", ignoreCase = true) } -> PremiumPlanKind.LIFETIME.planId
            products.any { it.contains("year", ignoreCase = true) } -> PremiumPlanKind.YEARLY.planId
            products.any { it.contains("month", ignoreCase = true) } -> PremiumPlanKind.MONTHLY.planId
            else -> null
        }
    }

    private fun friendlyBillingMessage(result: BillingResult): String {
        return when (result.responseCode) {
            BillingClient.BillingResponseCode.BILLING_UNAVAILABLE ->
                "متجر Google Play للفوترة غير متاح على هذا الجهاز."
            BillingClient.BillingResponseCode.ITEM_UNAVAILABLE ->
                "الباقة غير منشورة حالياً على Google Play."
            BillingClient.BillingResponseCode.SERVICE_DISCONNECTED,
            BillingClient.BillingResponseCode.SERVICE_UNAVAILABLE,
            BillingClient.BillingResponseCode.NETWORK_ERROR ->
                "تعذر الاتصال بمتجر Google Play. تحقق من الإنترنت وأعد المحاولة."
            BillingClient.BillingResponseCode.DEVELOPER_ERROR ->
                "معرّف الاشتراك في الإعدادات غير مطابق لمتجر Google Play."
            else -> result.debugMessage.takeIf { it.isNotBlank() }
                ?: "تعذر إتمام عملية الاشتراك حالياً."
        }
    }

    fun clearStatusNotice() {
        _uiState.update { it.copy(statusNotice = null) }
    }

    fun destroy() {
        isDestroyed = true
        runCatching { billingClient.endConnection() }
        scope.cancel()
    }

    private companion object {
        const val TAG = "PlayBillingManager"
    }
}
