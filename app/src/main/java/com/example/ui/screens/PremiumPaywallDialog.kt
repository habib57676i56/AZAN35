package com.example.ui.screens

import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.billing.BillingUiState
import com.example.core.billing.PlayBillingManager
import com.example.core.billing.PremiumPlanKind
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.formatNumerals
import com.example.core.i18n.premiumStringsFor
import com.example.data.firebase.AppOperationsConfig
import com.example.data.firebase.UserSettingsDoc
import com.example.ui.icons.MihrabIcons
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.BurnishedGold
import com.example.ui.theme.IconMedallion
import com.example.ui.theme.IslamicGeometricPatternCanvas
import com.example.ui.theme.LiquidGlassCard
import com.example.ui.theme.LocalLiquidGlassPalette
import com.example.ui.theme.LuminousMintEmerald
import com.example.ui.theme.MihrabChamferShape
import com.example.ui.theme.rememberMihrabArchShape

@Composable
fun PremiumPaywallDialog(
    appLanguage: AppLanguage,
    useIndic: Boolean,
    settings: UserSettingsDoc,
    isAdmin: Boolean,
    isEffectivePremium: Boolean,
    appOperations: AppOperationsConfig,
    billingManager: PlayBillingManager,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val activity = context as? Activity
    val glass = LocalLiquidGlassPalette.current
    val ps = remember(appLanguage) { premiumStringsFor(appLanguage) }
    val useArabicDigits = useIndic && appLanguage.isArabicUi
    val billingState by billingManager.uiState.collectAsStateWithLifecycle()

    var selectedPlan by remember { mutableStateOf(PremiumPlanKind.YEARLY) }

    val openPlaySubscriptions: () -> Unit = {
        runCatching {
            context.startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/account/subscriptions")
                ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = RoundedCornerShape(30.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.2.dp, BurnishedGold.copy(alpha = 0.55f)),
            tonalElevation = 10.dp,
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .padding(vertical = 16.dp)
                .testTag("premium_paywall_dialog")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                // Architectural Mihrab Arch Header
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    BurnishedGold.copy(alpha = 0.22f),
                                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                                    Color.Transparent
                                )
                            )
                        )
                        .padding(horizontal = 18.dp, vertical = 16.dp)
                ) {
                    IslamicGeometricPatternCanvas(
                        modifier = Modifier
                            .matchParentSize()
                            .alpha(0.08f),
                        tint = BurnishedGold
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            IconMedallion(
                                icon = MihrabIcons.PremiumCrown,
                                contentDescription = ps.brandTitle,
                                containerColor = BurnishedGold.copy(alpha = 0.24f),
                                tint = BurnishedGold,
                                size = 50.dp,
                                iconSize = 26.dp
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = ps.brandTitle,
                                        style = MaterialTheme.typography.titleLarge.copy(
                                            fontFamily = AmiriFontFamily,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Surface(
                                        shape = CircleShape,
                                        color = BurnishedGold.copy(alpha = 0.2f),
                                        border = BorderStroke(0.8.dp, BurnishedGold.copy(alpha = 0.5f))
                                    ) {
                                        Text(
                                            text = if (isEffectivePremium) ps.badgeActiveVip else ps.badgePro,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = BurnishedGold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                                Text(
                                    text = if (isEffectivePremium) ps.cardSubtitleActive else ps.heroSubtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.testTag("billing_close_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = appLanguage.pick("إغلاق", "Close", "Yopish")
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (isEffectivePremium) {
                        ActiveMemberPassCard(
                            ps = ps,
                            settings = settings,
                            isAdmin = isAdmin,
                            appLanguage = appLanguage
                        )
                    }

                    // Core Perks Checklist
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        val perks = listOf(
                            Triple(Icons.Rounded.AutoAwesome, ps.perkAiTitle, ps.perkAiDesc),
                            Triple(MihrabIcons.OfflineCloud, ps.perkAudioTitle, ps.perkAudioDesc),
                            Triple(Icons.Rounded.Palette, ps.perkThemesTitle, ps.perkThemesDesc),
                            Triple(Icons.Rounded.Groups, ps.perkKhatmahTitle, ps.perkKhatmahDesc),
                            Triple(Icons.Rounded.Block, ps.perkAdFreeTitle, ps.perkAdFreeDesc)
                        )
                        perks.forEach { (icon, title, desc) ->
                            PremiumPerkRow(
                                icon = icon,
                                title = title,
                                description = desc,
                                unlocked = isEffectivePremium
                            )
                        }
                    }

                    // Ethics note: core worship always free
                    Surface(
                        shape = MihrabChamferShape(12.dp),
                        color = LuminousMintEmerald.copy(alpha = 0.1f),
                        border = BorderStroke(0.8.dp, LuminousMintEmerald.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Verified,
                                contentDescription = null,
                                tint = LuminousMintEmerald,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = ps.worshipAlwaysFreeNote,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    if (!isEffectivePremium) {
                        HorizontalDivider(color = glass.glassBorder.copy(alpha = 0.6f))

                        // 3 Subscription Plan Cards (Yearly highlighted as Best Value)
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            PlanSelectionCard(
                                kind = PremiumPlanKind.YEARLY,
                                title = ps.planYearlyTitle,
                                period = ps.planYearlyPeriod,
                                badge = ps.planBestValueTag,
                                price = formatNumerals(
                                    billingState.productPrices[PremiumPlanKind.YEARLY]
                                        ?: appOperations.premiumYearlyPriceLabel,
                                    useArabicDigits
                                ),
                                fromPlayStore = PremiumPlanKind.YEARLY in billingState.loadedPlans,
                                storeSourceHint = ps.storeSyncedLabel,
                                fallbackHint = ps.storeCatalogFallbackLabel,
                                selected = selectedPlan == PremiumPlanKind.YEARLY,
                                onSelect = { selectedPlan = PremiumPlanKind.YEARLY },
                                modifier = Modifier.testTag("plan_card_yearly")
                            )
                            PlanSelectionCard(
                                kind = PremiumPlanKind.MONTHLY,
                                title = ps.planMonthlyTitle,
                                period = ps.planMonthlyPeriod,
                                badge = null,
                                price = formatNumerals(
                                    billingState.productPrices[PremiumPlanKind.MONTHLY]
                                        ?: appOperations.premiumMonthlyPriceLabel,
                                    useArabicDigits
                                ),
                                fromPlayStore = PremiumPlanKind.MONTHLY in billingState.loadedPlans,
                                storeSourceHint = ps.storeSyncedLabel,
                                fallbackHint = ps.storeCatalogFallbackLabel,
                                selected = selectedPlan == PremiumPlanKind.MONTHLY,
                                onSelect = { selectedPlan = PremiumPlanKind.MONTHLY },
                                modifier = Modifier.testTag("plan_card_monthly")
                            )
                            PlanSelectionCard(
                                kind = PremiumPlanKind.LIFETIME,
                                title = ps.planLifetimeTitle,
                                period = ps.planLifetimePeriod,
                                badge = ps.planLifetimeTag,
                                price = formatNumerals(
                                    billingState.productPrices[PremiumPlanKind.LIFETIME]
                                        ?: appOperations.premiumLifetimePriceLabel,
                                    useArabicDigits
                                ),
                                fromPlayStore = PremiumPlanKind.LIFETIME in billingState.loadedPlans,
                                storeSourceHint = ps.storeSyncedLabel,
                                fallbackHint = ps.storeCatalogFallbackLabel,
                                selected = selectedPlan == PremiumPlanKind.LIFETIME,
                                onSelect = { selectedPlan = PremiumPlanKind.LIFETIME },
                                modifier = Modifier.testTag("plan_card_lifetime")
                            )
                        }

                        billingState.statusNotice?.let { notice ->
                            BillingNoticeBanner(notice = notice)
                        }

                        Button(
                            onClick = {
                                billingManager.clearStatusNotice()
                                billingManager.launchPurchase(activity, selectedPlan)
                            },
                            enabled = !billingState.isBusy,
                            shape = rememberMihrabArchShape(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BurnishedGold,
                                contentColor = Color(0xFF1E1605)
                            ),
                            contentPadding = PaddingValues(vertical = 14.dp, horizontal = 16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("billing_subscribe_button")
                        ) {
                            if (billingState.isBusy) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp,
                                    color = Color(0xFF1E1605)
                                )
                                Spacer(Modifier.width(8.dp))
                            } else {
                                Icon(
                                    imageVector = MihrabIcons.PremiumCrown,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                            }
                            Text(
                                text = ps.subscribeNowCta,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    } else {
                        billingState.statusNotice?.let { notice ->
                            BillingNoticeBanner(notice = notice)
                        }
                    }

                    // Bottom Store Actions Row (Restore + Manage in Google Play)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { billingManager.restorePurchases(explicitUserAction = true) },
                            enabled = !billingState.isBusy,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("billing_restore_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = ps.restorePurchasesCta,
                                style = MaterialTheme.typography.labelMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        TextButton(
                            onClick = openPlaySubscriptions,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("billing_manage_play_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(5.dp))
                            Text(
                                text = ps.managePlayCta,
                                style = MaterialTheme.typography.labelMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                }
            }
        }
    }
}

@Composable
private fun ActiveMemberPassCard(
    ps: com.example.core.i18n.PremiumStrings,
    settings: UserSettingsDoc,
    isAdmin: Boolean,
    appLanguage: AppLanguage
) {
    val sourceLabel = when {
        isAdmin && settings.premiumSource == "NONE" -> ps.activeSourceAdminAccess
        settings.premiumSource == "ADMIN_GRANT" -> ps.activeSourceAdminGrant
        settings.premiumSource == "GOOGLE_PLAY" -> ps.activeSourcePlay
        else -> ps.badgeActiveVip
    }
    val planLabel = when (settings.premiumPlanId) {
        "YEARLY" -> ps.planYearlyTitle
        "MONTHLY" -> ps.planMonthlyTitle
        "LIFETIME" -> ps.planLifetimeTitle
        "ADMIN_GRANT" -> "VIP"
        else -> ps.badgePro
    }
    LiquidGlassCard(
        shape = RoundedCornerShape(18.dp),
        containerColor = BurnishedGold.copy(alpha = 0.14f),
        borderColor = BurnishedGold.copy(alpha = 0.55f),
        contentPadding = 14.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = ps.cardHeadlineActive,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = BurnishedGold
                )
                Text(
                    text = "$sourceLabel • $planLabel",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = appLanguage.pick("مفعّل", "Active", "Faol"),
                tint = LuminousMintEmerald,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
private fun PremiumPerkRow(
    icon: ImageVector,
    title: String,
    description: String,
    unlocked: Boolean
) {
    val glass = LocalLiquidGlassPalette.current
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = glass.glassFill,
        border = BorderStroke(0.8.dp, glass.glassBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(BurnishedGold.copy(alpha = 0.16f))
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = BurnishedGold,
                    modifier = Modifier.size(19.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (unlocked) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    tint = LuminousMintEmerald,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun PlanSelectionCard(
    kind: PremiumPlanKind,
    title: String,
    period: String,
    badge: String?,
    price: String,
    fromPlayStore: Boolean,
    storeSourceHint: String,
    fallbackHint: String,
    selected: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier
) {
    val glass = LocalLiquidGlassPalette.current
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = if (selected) BurnishedGold.copy(alpha = 0.16f) else glass.glassFill,
        border = BorderStroke(
            width = if (selected) 1.8.dp else 0.9.dp,
            color = if (selected) BurnishedGold else glass.glassBorder
        ),
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable { onSelect() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (!badge.isNullOrBlank()) {
                        Surface(
                            shape = CircleShape,
                            color = if (kind == PremiumPlanKind.YEARLY) {
                                BurnishedGold
                            } else {
                                MaterialTheme.colorScheme.primaryContainer
                            }
                        ) {
                            Text(
                                text = badge,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (kind == PremiumPlanKind.YEARLY) {
                                    Color(0xFF1D1504)
                                } else {
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                },
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Text(
                    text = period,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = if (fromPlayStore) storeSourceHint else fallbackHint,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (fromPlayStore) LuminousMintEmerald else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                )
            }

            Text(
                text = price,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = if (selected) BurnishedGold else MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.End
            )
        }
    }
}

@Composable
private fun BillingNoticeBanner(notice: String) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
        border = BorderStroke(0.8.dp, BurnishedGold.copy(alpha = 0.4f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("billing_status_banner")
    ) {
        Text(
            text = notice,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
        )
    }
}
