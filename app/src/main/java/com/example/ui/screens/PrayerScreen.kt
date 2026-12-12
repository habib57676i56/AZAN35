package com.example.ui.screens

import android.Manifest
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AirplanemodeActive
import androidx.compose.material.icons.rounded.AudioFile
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Directions
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Mosque
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.core.hardware.AdhanAudioPlayer
import com.example.core.hardware.AdhanRuntimeController
import com.example.core.hardware.AladhanPrayerTimesClient
import com.example.core.hardware.LauncherShortcutHelper
import com.example.core.hardware.LauncherShortcutTarget
import com.example.core.hardware.LocationAndMosqueLocator
import com.example.core.hardware.MihrabReminderManager
import com.example.core.hardware.MihrabReminderSettings
import com.example.core.hardware.PrayerStatusNotificationManager
import com.example.core.hardware.RemoteBannerImage
import com.example.core.hardware.shareDesignedVerseTextOrCard
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.LocalizedStrings
import com.example.core.i18n.formatNumerals
import com.example.core.i18n.formatPrayerTimeForUi
import com.example.core.preferences.FeatureUsageTracker
import com.example.core.preferences.SmartFeatureId
import com.example.data.firebase.AdhanAlertMode
import com.example.data.firebase.AppOperationsConfig
import com.example.data.firebase.UserSettingsDoc
import com.example.domain.AsrSchool
import com.example.domain.CalculationMethod
import com.example.domain.HijriCalendarEngine
import com.example.domain.IslamicLibraryData
import com.example.domain.LiveVersesAndHadithsCatalog
import com.example.domain.PrayerTimeEntry
import com.example.domain.PrayerTimesEngine
import com.example.domain.QuranContentData
import com.example.ui.icons.MihrabIcons
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.AmiriQuranFontFamily
import com.example.ui.theme.BurnishedGold
import com.example.ui.theme.IconMedallion
import com.example.ui.theme.IslamicGeometricPatternCanvas
import com.example.ui.theme.LiquidGlassCard
import com.example.ui.theme.LiquidGlassPill
import com.example.ui.theme.LocalLiquidGlassPalette
import com.example.ui.theme.LuminousMintEmerald
import com.example.ui.theme.MihrabCartoucheShape
import com.example.ui.theme.MihrabChamferShape
import com.example.ui.theme.SkyMoodPeriod
import com.example.ui.theme.rememberMihrabArchShape
import com.example.ui.theme.skyMoodGradient
import com.example.ui.theme.withTabularNums
import com.example.ui.viewmodel.MihrabViewModel
import com.example.ui.viewmodel.UiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.TimeZone

private val DAILY_AYAH_PAIRS by lazy {
    QuranContentData.surahs.flatMap { s -> s.ayahs.map { s to it } }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PrayerScreen(
    viewModel: MihrabViewModel,
    adhanAudioPlayer: AdhanAudioPlayer,
    appLanguage: AppLanguage,
    strings: LocalizedStrings,
    useIndic: Boolean,
    appOperations: AppOperationsConfig = AppOperationsConfig(),
    isEffectivePremium: Boolean = false,
    onOpenKhutbahAi: () -> Unit,
    onOpenMushaf: () -> Unit = {},
    onOpenKhatmah: () -> Unit = {},
    onOpenAdhkar: () -> Unit = {},
    onOpenTasbih: () -> Unit = {},
    onOpenAi: (String?) -> Unit = {},
    onOpenHijri: () -> Unit = {},
    onOpenZakat: () -> Unit = {},
    onOpenVideos: () -> Unit = {}
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val glass = LocalLiquidGlassPalette.current
    val isArabicUi = appLanguage.isArabicUi
    val useArabicDigits = useIndic && isArabicUi
    val listState = rememberLazyListState()

    val settingsState by viewModel.settingsState.collectAsStateWithLifecycle()
    val localPrefs by viewModel.localPrefsState.collectAsStateWithLifecycle()
    val logsState by viewModel.prayerLogsState.collectAsStateWithLifecycle()
    val manualOffsets by viewModel.manualOffsets.collectAsStateWithLifecycle()
    val adhanVoices by viewModel.adhanVoicesState.collectAsStateWithLifecycle()
    val adhkarCatalog by viewModel.adhkarCatalogState.collectAsStateWithLifecycle()
    val todayAdhkarLogs by viewModel.todayAdhkarLogsState.collectAsStateWithLifecycle()
    val adhanState by adhanAudioPlayer.state.collectAsStateWithLifecycle()
    val nearbyMosques by viewModel.nearbyMosques.collectAsStateWithLifecycle()
    val nearbyMosquesLoading by viewModel.nearbyMosquesLoading.collectAsStateWithLifecycle()
    val isLocatingGps by viewModel.isLocatingGps.collectAsStateWithLifecycle()
    val isSyncingPrayerTimes by viewModel.isSyncingPrayerTimes.collectAsStateWithLifecycle()
    val prayerPrecisionVersion by viewModel.prayerPrecisionVersion.collectAsStateWithLifecycle()
    val locationNotice by viewModel.locationNotice.collectAsStateWithLifecycle()
    val usageVersion by FeatureUsageTracker.countsVersion.collectAsStateWithLifecycle()

    val settings = (settingsState as? UiState.Success)?.data ?: UserSettingsDoc()
    val logs = (logsState as? UiState.Success)?.data ?: emptyList()
    val todayKey = viewModel.todayDateKey()
    val todayLog = logs.firstOrNull { it.dateKey == todayKey }

    val schedule = remember(settings, manualOffsets, prayerPrecisionVersion) {
        viewModel.computeSchedule(settings, manualOffsets)
    }
    val hijriToday = remember(settings) { viewModel.computeHijriToday(settings) }
    val mosques = remember(nearbyMosques, settings.city, schedule, appLanguage) {
        nearbyMosques.ifEmpty { PrayerTimesEngine.getMosquesForCity(settings.city, schedule, appLanguage) }
    }

    LaunchedEffect(settings.city, settings.latitude, settings.longitude, appLanguage) {
        if (appOperations.nearbyMosquesEnabled) {
            viewModel.refreshNearbyMosques(settings, manualOffsets, appLanguage)
        }
    }

    var persistentBarEnabled by remember(context) {
        mutableStateOf(PrayerStatusNotificationManager.isEnabled(context))
    }

    val gpsPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { grants ->
        val ok = grants[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            grants[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (ok) {
            viewModel.detectGpsAndMosques(context, appLanguage, manualOffsets, settings)
        } else {
            viewModel.showMessage(
                appLanguage.pick(
                    "تم رفض إذن الموقع؛ يمكنك اختيار المدينة يدوياً.",
                    "Location permission denied; you can choose a city manually.",
                    "Joylashuv ruxsati berilmadi; shaharni qo'lda tanlashingiz mumkin."
                )
            )
        }
    }

    val notifPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            persistentBarEnabled = true
            PrayerStatusNotificationManager.setEnabled(
                context, true, settings, manualOffsets, appLanguage, useIndic, appOperations
            )
        } else {
            viewModel.showMessage(
                appLanguage.pick(
                    "اسمح بالإشعارات لتثبيت مواقيت الصلاة في لوحة الهاتف.",
                    "Allow notifications to pin permanent prayer times in the shade.",
                    "Bildirishnomada doimiy namoz vaqtlarini ko'rsatish uchun ruxsat bering."
                )
            )
        }
    }

    fun requestGpsDetection() {
        val fineOk = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
        val coarseOk = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
        if (fineOk || coarseOk) {
            viewModel.detectGpsAndMosques(context, appLanguage, manualOffsets, settings)
        } else {
            gpsPermissionLauncher.launch(
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)
            )
        }
    }

    fun togglePersistentBar() {
        if (persistentBarEnabled) {
            persistentBarEnabled = false
            PrayerStatusNotificationManager.setEnabled(
                context, false, settings, manualOffsets, appLanguage, useIndic, appOperations
            )
        } else {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
            ) {
                notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            } else {
                persistentBarEnabled = true
                PrayerStatusNotificationManager.setEnabled(
                    context, true, settings, manualOffsets, appLanguage, useIndic, appOperations
                )
            }
        }
    }

    var nowMinutes by remember(schedule.timeZoneId) {
        mutableIntStateOf(
            Calendar.getInstance(TimeZone.getTimeZone(schedule.timeZoneId)).let {
                it.get(Calendar.HOUR_OF_DAY) * 60 + it.get(Calendar.MINUTE)
            }
        )
    }
    LaunchedEffect(schedule.timeZoneId) {
        val activeTz = TimeZone.getTimeZone(schedule.timeZoneId)
        while (true) {
            val cal = Calendar.getInstance(activeTz)
            val minuteOfDay = cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE)
            if (nowMinutes != minuteOfDay) {
                nowMinutes = minuteOfDay
            }
            delay(15_000L)
        }
    }

    val corePrayers = remember(schedule) {
        listOf(schedule.fajr, schedule.dhuhr, schedule.asr, schedule.maghrib, schedule.isha)
    }
    val nextIndex = remember(corePrayers, nowMinutes) {
        corePrayers.indexOfFirst { it.timeMinutes > nowMinutes }.let { if (it >= 0) it else 0 }
    }
    val nextPrayerEntry = corePrayers[nextIndex]
    val prevPrayerEntry = corePrayers[(nextIndex - 1 + corePrayers.size) % corePrayers.size]

    val skyMood = remember(nowMinutes, schedule) {
        when {
            nowMinutes in schedule.fajr.timeMinutes until schedule.sunrise.timeMinutes -> SkyMoodPeriod.FAJR_DAWN
            nowMinutes in schedule.sunrise.timeMinutes until schedule.asr.timeMinutes -> SkyMoodPeriod.DHUHR_DAYLIGHT
            nowMinutes in schedule.asr.timeMinutes until schedule.maghrib.timeMinutes -> SkyMoodPeriod.ASR_GOLDEN
            nowMinutes in schedule.maghrib.timeMinutes until schedule.isha.timeMinutes -> SkyMoodPeriod.MAGHRIB_TWILIGHT
            else -> SkyMoodPeriod.ISHA_NIGHT
        }
    }

    var showQiblaSheet by remember { mutableStateOf(false) }
    var showAdhanSheet by remember { mutableStateOf(false) }
    var showMethodSheet by remember { mutableStateOf(false) }
    var showGuidesSheet by remember { mutableStateOf(false) }
    var showRakahCounterSheet by remember { mutableStateOf(false) }
    var khushuPrePrayerMode by remember { mutableStateOf(false) }

    val isFriday = remember { Calendar.getInstance().get(Calendar.DAY_OF_WEEK) == Calendar.FRIDAY }
    val dailyAyahPair = remember {
        val day = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        DAILY_AYAH_PAIRS[day % DAILY_AYAH_PAIRS.size]
    }

    val audioPickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                adhanAudioPlayer.importCustomAudioFromUri(uri)
                    .onSuccess { (localPath, displayName) ->
                        viewModel.saveCustomAdhanFile(localPath, displayName)
                    }
                    .onFailure { err ->
                        viewModel.showMessage(
                            err.localizedMessage ?: appLanguage.pick(
                                "تعذر استيراد ملف الأذان",
                                "Unable to import Adhan audio",
                                "Azon faylini yuklab bo'lmadi"
                            )
                        )
                    }
            }
        }
    }

    val tahajjudAudioPickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                MihrabReminderManager.importCustomTahajjudAudioFromUri(context, uri)
                    .onSuccess { (localPath, displayName) ->
                        MihrabReminderManager.updateSettings(context) {
                            it.copy(
                                tahajjudSoundId = "custom",
                                tahajjudCustomAudioPath = localPath,
                                tahajjudCustomAudioName = displayName
                            )
                        }
                        MihrabReminderManager.syncAndScheduleAll(
                            context = context,
                            settings = settings,
                            offsets = manualOffsets,
                            language = appLanguage,
                            useIndic = useIndic,
                            customAdhanPath = localPrefs?.customAdhanLocalPath.orEmpty()
                        )
                        viewModel.showMessage(
                            appLanguage.pick(
                                "تم تعيين صوت التهجد المخصص: $displayName",
                                "Custom Tahajjud sound set: $displayName",
                                "Tahajjud maxsus ovozi saqlandi: $displayName"
                            )
                        )
                    }
                    .onFailure { err ->
                        viewModel.showMessage(
                            err.localizedMessage ?: appLanguage.pick(
                                "تعذر استيراد ملف صوت التهجد",
                                "Unable to import Tahajjud audio",
                                "Tahajjud audio faylini yuklab bo'lmadi"
                            )
                        )
                    }
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Sacred Dynamic Sky-Mood Prayer Hero Card with Mihrab Arch Silhouette
            item {
                val skyColors = skyMoodGradient(skyMood)
                val goldCol = glass.accentGold
                val heroArchShape = rememberMihrabArchShape(archRise = 18.dp, bottomCut = 18.dp)
                LiquidGlassCard(
                    shape = heroArchShape,
                    contentPadding = 0.dp,
                    borderColor = goldCol.copy(alpha = 0.45f),
                    elevation = 10.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_prayer_banner),
                            contentDescription = "Sanctuary Mihrab Horizon",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .matchParentSize()
                                .alpha(0.24f)
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(Brush.linearGradient(colors = skyColors.map { it.copy(alpha = 0.90f) }))
                        )
                        IslamicGeometricPatternCanvas(
                            modifier = Modifier.matchParentSize(),
                            tint = goldCol,
                            alpha = 0.055f
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable { showMethodSheet = true }
                                        .testTag("hero_method_precision_header")
                                ) {
                                    val activeMethod = CalculationMethod.fromId(settings.calculationMethod)
                                    val activeSchool = AsrSchool.fromId(settings.asrSchool)
                                    val localizedCity = remember(settings.city, appLanguage) {
                                        PrayerTimesEngine.localizeCityName(settings.city, appLanguage)
                                    }
                                    val tzBadge = remember(schedule.timeZoneId, appLanguage, useArabicDigits) {
                                        formatNumerals(
                                            PrayerTimesEngine.formatTimeZoneOffsetBadge(
                                                TimeZone.getTimeZone(schedule.timeZoneId),
                                                language = appLanguage
                                            ),
                                            useArabicDigits
                                        )
                                    }
                                    Text(
                                        text = formatNumerals(hijriToday.formattedFor(appLanguage), useArabicDigits),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = Color(0xFFF6D98E),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = "$localizedCity • ${activeMethod.localizedName(appLanguage)}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Color.White.copy(alpha = 0.90f),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = "$tzBadge • ${if (activeSchool == AsrSchool.HANAFI) appLanguage.pick("العصر: حنفي", "Asr: Hanafi", "Asr: Hanafiy") else appLanguage.pick("العصر: جمهور", "Asr: Standard", "Asr: Standart")}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White.copy(alpha = 0.72f),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        if (schedule.isOnlineVerified) {
                                            Icon(
                                                imageVector = Icons.Rounded.CheckCircle,
                                                contentDescription = appLanguage.pick("مواقيت موثقة فلكياً", "Astronomically verified", "Astronomik tasdiqlangan"),
                                                tint = LuminousMintEmerald,
                                                modifier = Modifier.size(13.dp)
                                            )
                                        }
                                    }
                                }
                                Spacer(Modifier.width(8.dp))
                                Surface(
                                    onClick = { requestGpsDetection() },
                                    color = Color.White.copy(alpha = 0.16f),
                                    border = BorderStroke(1.dp, goldCol.copy(alpha = 0.42f)),
                                    shape = MihrabCartoucheShape(9.dp),
                                    modifier = Modifier.testTag("hero_gps_locate_button")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        if (isLocatingGps) {
                                            CircularProgressIndicator(
                                                modifier = Modifier.size(14.dp),
                                                strokeWidth = 2.dp,
                                                color = Color(0xFFF6D98E)
                                            )
                                        } else {
                                            Icon(MihrabIcons.PinLocation, null, tint = Color(0xFFF6D98E), modifier = Modifier.size(15.dp))
                                        }
                                        Spacer(Modifier.width(4.dp))
                                        Text(
                                            text = if (isLocatingGps) strings.locatingGps else appLanguage.pick("موقعي", "GPS", "GPS"),
                                            color = Color.White,
                                            style = MaterialTheme.typography.labelMedium,
                                            maxLines = 1
                                        )
                                    }
                                }
                                Spacer(Modifier.width(6.dp))
                                Surface(
                                    onClick = {
                                        FeatureUsageTracker.recordUsage(context, SmartFeatureId.QIBLA)
                                        showQiblaSheet = true
                                    },
                                    color = Color.White.copy(alpha = 0.16f),
                                    border = BorderStroke(1.dp, goldCol.copy(alpha = 0.42f)),
                                    shape = MihrabCartoucheShape(9.dp),
                                    modifier = Modifier.testTag("open_qibla_chip")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(MihrabIcons.KaabaCube, null, tint = Color(0xFFF6D98E), modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text(
                                            text = "${formatNumerals("${schedule.qiblaBearingDegrees.toInt()}°", useArabicDigits)} ${appLanguage.pick("القبلة", "Qibla", "Qibla")}",
                                            color = Color.White,
                                            style = MaterialTheme.typography.labelLarge.withTabularNums(),
                                            maxLines = 1
                                        )
                                    }
                                }
                            }

                            if (!locationNotice.isNullOrBlank()) {
                                Surface(
                                    color = Color.Black.copy(alpha = 0.28f),
                                    border = BorderStroke(1.dp, Color(0xFFF6D98E).copy(alpha = 0.45f)),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = locationNotice!!,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color.White,
                                            modifier = Modifier.weight(1f)
                                        )
                                        if (!LocationAndMosqueLocator.isLocationEnabled(context)) {
                                            TextButton(
                                                onClick = {
                                                    runCatching {
                                                        context.startActivity(
                                                            Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                                        )
                                                    }
                                                }
                                            ) {
                                                Text(
                                                    appLanguage.pick("تفعيل GPS", "Enable GPS", "GPS yoqish"),
                                                    color = Color(0xFFF6D98E),
                                                    style = MaterialTheme.typography.labelMedium
                                                )
                                            }
                                        }
                                        IconButton(
                                            onClick = { viewModel.clearLocationNotice() },
                                            modifier = Modifier.size(24.dp)
                                        ) {
                                            Icon(Icons.Rounded.Close, null, tint = Color.White, modifier = Modifier.size(16.dp))
                                        }
                                    }
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Surface(
                                        color = Color.White.copy(alpha = 0.14f),
                                        shape = MihrabCartoucheShape(8.dp),
                                        border = BorderStroke(0.8.dp, Color(0xFFF6D98E).copy(alpha = 0.35f))
                                    ) {
                                        Text(
                                            text = strings.nextPrayer,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color(0xFFF6D98E),
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                    Text(
                                        text = if (isArabicUi) nextPrayerEntry.nameAr else "${nextPrayerEntry.nameFor(appLanguage)} • ${nextPrayerEntry.nameAr}",
                                        style = MaterialTheme.typography.displayMedium,
                                        color = Color.White,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = appLanguage.pick(
                                            "الأذان الساعة ${formatPrayerTimeForUi(nextPrayerEntry.formattedTime, appLanguage, useArabicDigits)}",
                                            "Adhan at ${formatPrayerTimeForUi(nextPrayerEntry.formattedTime, appLanguage, false)}",
                                            "Azon vaqti: ${nextPrayerEntry.formattedTime}"
                                        ),
                                        style = MaterialTheme.typography.bodyLarge.withTabularNums(),
                                        color = Color.White.copy(alpha = 0.90f)
                                    )
                                }

                                LiveHeroCountdownRing(
                                    nextPrayerTimeMinutes = nextPrayerEntry.timeMinutes,
                                    prevPrayerTimeMinutes = prevPrayerEntry.timeMinutes,
                                    timeZoneId = schedule.timeZoneId,
                                    appLanguage = appLanguage,
                                    useArabicDigits = useArabicDigits
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                HeroTimePill(
                                    label = schedule.imsak.nameFor(appLanguage),
                                    value = formatPrayerTimeForUi(schedule.imsak.formattedTime, appLanguage, useArabicDigits),
                                    icon = MihrabIcons.PrayerDawn,
                                    modifier = Modifier.weight(1f)
                                )
                                HeroTimePill(
                                    label = schedule.sunrise.nameFor(appLanguage),
                                    value = formatPrayerTimeForUi(schedule.sunrise.formattedTime, appLanguage, useArabicDigits),
                                    icon = MihrabIcons.PrayerZenith,
                                    modifier = Modifier.weight(1f)
                                )
                                HeroTimePill(
                                    label = appLanguage.pick("القيام ⅓", "Qiyam ⅓", "Tahajjud ⅓"),
                                    value = formatPrayerTimeForUi(schedule.lastThirdQiyam, appLanguage, useArabicDigits),
                                    icon = MihrabIcons.WhiteDaysMoon,
                                    highlight = true,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            // 1b. White Days (الأيام البيض) Countdown Strip Card
            item {
                val whiteDays = remember(hijriToday, settings.hijriOffset, appLanguage) {
                    HijriCalendarEngine.computeWhiteDaysCountdown(
                        todayGregorian = Calendar.getInstance(),
                        offsetDays = settings.hijriOffset.toInt(),
                        language = appLanguage
                    )
                }
                val whiteStatusBadge = if (whiteDays.isTodayWhiteDay) {
                    appLanguage.pick(
                        "اليوم ${whiteDays.currentWhiteDayNumber ?: 13} من الأيام البيض",
                        "White Day ${whiteDays.currentWhiteDayNumber ?: 13} Today",
                        "Bugun Oq kun (${whiteDays.currentWhiteDayNumber ?: 13})"
                    )
                } else {
                    appLanguage.pick(
                        "متبقي ${whiteDays.daysRemaining} أيام",
                        "In ${whiteDays.daysRemaining} days",
                        "${whiteDays.daysRemaining} kun qoldi"
                    )
                }
                LiquidGlassCard(
                    onClick = { onOpenHijri() },
                    shape = MihrabChamferShape(14.dp),
                    containerColor = if (whiteDays.isTodayWhiteDay) {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f)
                    } else {
                        glass.glassFillStrong
                    },
                    borderColor = glass.accentGold.copy(alpha = 0.48f),
                    contentPadding = 14.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("hero_white_days_card")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            IconMedallion(
                                icon = MihrabIcons.WhiteDaysMoon,
                                tint = glass.accentGold,
                                size = 38.dp,
                                iconSize = 20.dp
                            )
                            Column {
                                Text(
                                    text = appLanguage.pick(
                                        "الأيام البيض • ${whiteDays.monthNameFor(appLanguage)} (١٣-١٥)",
                                        "White Days • ${whiteDays.monthNameFor(appLanguage)} (13–15)",
                                        "Oq kunlar • ${whiteDays.monthNameFor(appLanguage)} (13–15)"
                                    ),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = formatNumerals(whiteDays.gregorianRange, useArabicDigits),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Surface(
                            color = glass.accentGold.copy(alpha = 0.16f),
                            border = BorderStroke(1.dp, glass.accentGold.copy(alpha = 0.48f)),
                            shape = MihrabCartoucheShape(9.dp)
                        ) {
                            Text(
                                text = formatNumerals(whiteStatusBadge, useArabicDigits),
                                style = MaterialTheme.typography.labelMedium.withTabularNums(),
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }

            // 1c. Featured Admin Ad Banner Card in Home Interface (Image + Title + Body + Link)
            item {
                val bannerTitle = appLanguage.pick(
                    appOperations.bannerTitleAr.ifBlank { appOperations.bannerTitleEn },
                    appOperations.bannerTitleEn.ifBlank { appOperations.bannerTitleAr },
                    appOperations.bannerTitleUz.ifBlank {
                        appOperations.bannerTitleEn.ifBlank { appOperations.bannerTitleAr }
                    }
                )
                val bannerBody = appLanguage.pick(
                    appOperations.bannerBodyAr.ifBlank { appOperations.bannerBodyEn },
                    appOperations.bannerBodyEn.ifBlank { appOperations.bannerBodyAr },
                    appOperations.bannerBodyUz.ifBlank {
                        appOperations.bannerBodyEn.ifBlank { appOperations.bannerBodyAr }
                    }
                )
                val bannerCta = appLanguage.pick(
                    appOperations.bannerCtaAr.ifBlank { "افتح الرابط" },
                    appOperations.bannerCtaEn.ifBlank { "Open Link" },
                    appOperations.bannerCtaUz.ifBlank { "Havolani ochish" }
                )
                val bannerLink = appOperations.bannerLinkUrl.trim()
                val hasImage = appOperations.bannerImageUrl.isNotBlank()
                val hasContent = bannerTitle.isNotBlank() || bannerBody.isNotBlank() || hasImage || bannerLink.isNotBlank()
                val hidePromoForPremium = appOperations.premiumPaywallEnabled &&
                    appOperations.premiumHideBroadcastAds &&
                    isEffectivePremium &&
                    appOperations.bannerTone !in listOf("ALERT", "URGENT")

                if (appOperations.bannerEnabled && hasContent && !hidePromoForPremium) {
                    val toneBorder = when (appOperations.bannerTone) {
                        "URGENT", "ALERT" -> MaterialTheme.colorScheme.error.copy(alpha = 0.58f)
                        "SUCCESS" -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.58f)
                        else -> BurnishedGold.copy(alpha = 0.58f)
                    }
                    val toneAccent = when (appOperations.bannerTone) {
                        "URGENT", "ALERT" -> MaterialTheme.colorScheme.error
                        else -> MaterialTheme.colorScheme.primary
                    }
                    val openBannerLink = {
                        if (bannerLink.isNotBlank()) {
                            val normalized = if (bannerLink.startsWith("http://") || bannerLink.startsWith("https://")) {
                                bannerLink
                            } else {
                                "https://$bannerLink"
                            }
                            runCatching {
                                context.startActivity(
                                    Intent(Intent.ACTION_VIEW, Uri.parse(normalized)).apply {
                                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                    }
                                )
                            }
                        }
                    }

                    LiquidGlassCard(
                        shape = RoundedCornerShape(24.dp),
                        containerColor = glass.glassFillStrong,
                        borderColor = toneBorder,
                        contentPadding = 14.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .then(if (bannerLink.isNotBlank()) Modifier.clickable { openBannerLink() } else Modifier)
                            .testTag("home_ad_banner_card")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = toneAccent.copy(alpha = 0.14f),
                                shape = CircleShape
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Icon(
                                        imageVector = MihrabIcons.BroadcastBanner,
                                        contentDescription = null,
                                        tint = toneAccent,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Text(
                                        text = appLanguage.pick("إعلان / تنبيه مميز", "Featured Notice", "E'lon"),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = toneAccent
                                    )
                                }
                            }
                        }
                        if (hasImage) {
                            RemoteBannerImage(
                                imageUrl = appOperations.bannerImageUrl,
                                contentDescription = bannerTitle.ifBlank { null },
                                maxHeight = 210.dp,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        if (bannerTitle.isNotBlank()) {
                            Text(
                                text = bannerTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = toneAccent
                            )
                        }
                        if (bannerBody.isNotBlank()) {
                            Text(
                                text = bannerBody,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        if (bannerLink.isNotBlank()) {
                            Button(
                                onClick = openBannerLink,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(bannerCta)
                            }
                        }
                    }
                }
            }

            // 2. Quick-Action Cartouche Plaques with Distinct Semantic Color Badges
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    item {
                        LiquidGlassPill(
                            selected = true,
                            onClick = {
                                FeatureUsageTracker.recordUsage(context, SmartFeatureId.MUSHAF)
                                onOpenMushaf()
                            },
                            icon = MihrabIcons.NavQuranFilled,
                            label = appLanguage.pick(
                                "متابعة المصحف (${formatNumerals(settings.lastReadPage.toString(), useArabicDigits)})",
                                "Mushaf p.${settings.lastReadPage}",
                                "Mushaf ${settings.lastReadPage}-bet"
                            ),
                            activeColor = MaterialTheme.colorScheme.primary
                        )
                    }
                    item {
                        LiquidGlassPill(
                            selected = false,
                            onClick = { requestGpsDetection() },
                            icon = MihrabIcons.PinLocation,
                            label = strings.detectMyLocation,
                            activeColor = Color(0xFF1565C0)
                        )
                    }
                    if (appOperations.persistentPrayerNotificationAllowed) {
                        item {
                            LiquidGlassPill(
                                selected = persistentBarEnabled,
                                onClick = { togglePersistentBar() },
                                icon = MihrabIcons.PrayerBell,
                                label = appLanguage.pick(
                                    if (persistentBarEnabled) "شريط الصلاة: مفعّل" else "تثبيت الصلاة بالإشعارات",
                                    if (persistentBarEnabled) "Shade Bar: ON" else "Pin Prayer Bar",
                                    if (persistentBarEnabled) "Bildirishnoma: Yoqilgan" else "Namoz panelini yoqish"
                                ),
                                activeColor = Color(0xFFB58634),
                                modifier = Modifier.testTag("toggle_persistent_bar_pill")
                            )
                        }
                    }
                    item {
                        LiquidGlassPill(
                            selected = false,
                            onClick = {
                                FeatureUsageTracker.recordUsage(context, SmartFeatureId.QIBLA)
                                showQiblaSheet = true
                            },
                            icon = MihrabIcons.KaabaCube,
                            label = strings.qiblaCompass,
                            activeColor = Color(0xFFC9982E)
                        )
                    }
                    item {
                        LiquidGlassPill(
                            selected = false,
                            onClick = {
                                FeatureUsageTracker.recordUsage(context, SmartFeatureId.TASBIH)
                                onOpenTasbih()
                            },
                            icon = MihrabIcons.TasbihBeads,
                            label = strings.digitalTasbih,
                            activeColor = Color(0xFF0E7C66)
                        )
                    }
                    if (appOperations.videosEnabled) {
                        item {
                            LiquidGlassPill(
                                selected = false,
                                onClick = onOpenVideos,
                                icon = MihrabIcons.IslamicVideos,
                                label = appLanguage.pick("فيديوهات إسلامية وكرتون", "Islamic Videos", "Islomiy videolar"),
                                activeColor = Color(0xFFB8432E),
                                modifier = Modifier.testTag("open_videos_pill")
                            )
                        }
                    }
                    if (appOperations.aiAssistantEnabled) {
                        item {
                            LiquidGlassPill(
                                selected = false,
                                onClick = {
                                    FeatureUsageTracker.recordUsage(context, SmartFeatureId.AI_COMPANION)
                                    onOpenAi(null)
                                },
                                icon = MihrabIcons.AiSpark,
                                label = appLanguage.pick("اسأل عن دينك", "Islamic Scholar", "Islomiy ilm"),
                                activeColor = Color(0xFF6B4BA8)
                            )
                        }
                    }
                    item {
                        LiquidGlassPill(
                            selected = false,
                            onClick = { showAdhanSheet = true },
                            icon = MihrabIcons.AdhanVoice,
                            label = strings.adhanSettingsTitle,
                            activeColor = Color(0xFF0D6E5C),
                            modifier = Modifier.testTag("open_adhan_settings_chip")
                        )
                    }
                    item {
                        LiquidGlassPill(
                            selected = false,
                            onClick = { showMethodSheet = true },
                            icon = MihrabIcons.MethodTune,
                            label = appLanguage.pick("الحساب والتعديل", "Method & Offsets", "Hisob va tuzatish"),
                            activeColor = Color(0xFF8C6514)
                        )
                    }
                    item {
                        LiquidGlassPill(
                            selected = false,
                            onClick = { showGuidesSheet = true },
                            icon = MihrabIcons.ScholarBook,
                            label = appLanguage.pick("أحكام الصلوات", "Prayer Guides", "Namoz qo'llanmasi"),
                            activeColor = Color(0xFF1D628B)
                        )
                    }
                    item {
                        LiquidGlassPill(
                            selected = false,
                            onClick = {
                                FeatureUsageTracker.recordUsage(context, SmartFeatureId.RAKAH)
                                showRakahCounterSheet = true
                            },
                            icon = MihrabIcons.RakahClock,
                            label = appLanguage.pick("عدّاد الركعات", "Rak'ah & Focus", "Rakat sanagich"),
                            activeColor = Color(0xFF2E6E52)
                        )
                    }
                    item {
                        LiquidGlassPill(
                            selected = khushuPrePrayerMode,
                            onClick = { khushuPrePrayerMode = !khushuPrePrayerMode },
                            icon = MihrabIcons.KhushuStar,
                            label = appLanguage.pick("تأمل الخشوع", "Khushu'", "Xushu' tafakkuri"),
                            activeColor = Color(0xFFA07020)
                        )
                    }
                }
            }

            // 3. Daily Worship Bento Grid + Ayah of the Day + Live Rotating Ayahs & Hadiths
            item {
                val pagesRead = settings.khatmahPagesRead.toInt().coerceIn(0, 604)
                val khatmahRatio = (pagesRead / 604f).coerceIn(0.02f, 1f)
                val totalAdhkarTarget = adhkarCatalog.size.coerceAtLeast(1)
                val totalAdhkarDone = todayAdhkarLogs.sumOf { it.completedCount.toInt() }.coerceAtMost(totalAdhkarTarget)
                val adhkarRatio = (totalAdhkarDone.toFloat() / totalAdhkarTarget.toFloat()).coerceIn(0f, 1f)

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        LiquidGlassCard(
                            onClick = {
                                FeatureUsageTracker.recordUsage(context, SmartFeatureId.MUSHAF)
                                onOpenMushaf()
                            },
                            contentPadding = 14.dp,
                            modifier = Modifier.weight(1f)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                MiniCircularRing(
                                    progress = khatmahRatio,
                                    ringColor = MaterialTheme.colorScheme.primary,
                                    centerLabel = formatNumerals("${(khatmahRatio * 100).toInt()}%", useArabicDigits)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = appLanguage.pick("الورد والختمة", "Daily Wird", "Kunlik vird"),
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = formatNumerals("$pagesRead / 604", useArabicDigits),
                                        style = MaterialTheme.typography.labelLarge.withTabularNums(),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = appLanguage.pick(
                                            "صفحة ${formatNumerals(settings.lastReadPage.toString(), useArabicDigits)}",
                                            "Last p.${settings.lastReadPage}",
                                            "Oxirgi ${settings.lastReadPage}-bet"
                                        ),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1
                                    )
                                }
                            }
                        }

                        LiquidGlassCard(
                            onClick = {
                                FeatureUsageTracker.recordUsage(context, SmartFeatureId.TASBIH)
                                onOpenTasbih()
                            },
                            contentPadding = 14.dp,
                            modifier = Modifier.weight(1f)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                MiniCircularRing(
                                    progress = adhkarRatio,
                                    ringColor = glass.accentGold,
                                    centerLabel = formatNumerals("$totalAdhkarDone", useArabicDigits)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = appLanguage.pick("الأذكار والتسبيح", "Daily Adhkar", "Kunlik zikrlar"),
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = formatNumerals("$totalAdhkarDone / $totalAdhkarTarget", useArabicDigits),
                                        style = MaterialTheme.typography.labelLarge.withTabularNums(),
                                        color = glass.accentGold
                                    )
                                    Text(
                                        text = appLanguage.pick("اضغط للسبحة", "Open Tasbih", "Tasbehni ochish"),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }

                    if (appOperations.liveVersesCardEnabled) {
                        val quotes = LiveVersesAndHadithsCatalog.entries
                        var quoteIndex by remember { mutableIntStateOf(0) }
                        var quotePaused by remember { mutableStateOf(false) }

                        LaunchedEffect(quoteIndex, quotePaused) {
                            if (!quotePaused && quotes.isNotEmpty()) {
                                delay(9000L)
                                quoteIndex = (quoteIndex + 1) % quotes.size
                            }
                        }

                        val currentQuote = quotes[quoteIndex % quotes.size]
                        LiquidGlassCard(
                            contentPadding = 14.dp,
                            borderColor = glass.accentGold.copy(alpha = 0.42f),
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("live_verses_hadith_card")
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(MihrabIcons.AiSpark, null, tint = glass.accentGold, modifier = Modifier.size(18.dp))
                                    Text(
                                        text = "${strings.liveVersesTitle} • ${if (currentQuote.isQuran) appLanguage.pick("آية", "Quran", "Oyat") else appLanguage.pick("حديث", "Hadith", "Hadis")}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(
                                        onClick = { quoteIndex = (quoteIndex - 1 + quotes.size) % quotes.size },
                                        modifier = Modifier.size(30.dp)
                                    ) {
                                        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowLeft, contentDescription = "Previous", modifier = Modifier.size(18.dp))
                                    }
                                    IconButton(
                                        onClick = { quotePaused = !quotePaused },
                                        modifier = Modifier.size(30.dp)
                                    ) {
                                        Icon(
                                            if (quotePaused) Icons.Rounded.PlayArrow else Icons.Rounded.Pause,
                                            contentDescription = if (quotePaused) "Resume" else "Pause",
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                    IconButton(
                                        onClick = { quoteIndex = (quoteIndex + 1) % quotes.size },
                                        modifier = Modifier.size(30.dp)
                                    ) {
                                        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = "Next", modifier = Modifier.size(18.dp))
                                    }
                                }
                            }

                            AnimatedContent(targetState = currentQuote, label = "liveSpiritualQuote") { item ->
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(
                                        text = if (item.isQuran) "﴿${item.arabicText}﴾" else "«${item.arabicText}»",
                                        fontFamily = AmiriQuranFontFamily,
                                        fontSize = 19.sp,
                                        lineHeight = 32.sp,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    Text(
                                        text = item.meaningFor(appLanguage),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    Text(
                                        text = item.sourceFor(appLanguage),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = glass.accentGold,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                        val txt = "${currentQuote.arabicText}\n${currentQuote.meaningFor(appLanguage)}\n(${currentQuote.sourceFor(appLanguage)})"
                                        cm.setPrimaryClip(ClipData.newPlainText("Mihrab Quote", txt))
                                        viewModel.showMessage(strings.copiedToast)
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Rounded.ContentCopy, null, modifier = Modifier.size(15.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(strings.copyAyah, maxLines = 1)
                                }
                                if (appOperations.aiAssistantEnabled) {
                                    OutlinedButton(
                                        onClick = {
                                            val q = appLanguage.pick(
                                                "اشرح لي معنى وفضل: ${currentQuote.arabicText} (${currentQuote.sourceAr})",
                                                "Explain the tafsir/meaning and lessons of: ${currentQuote.arabicText} (${currentQuote.sourceEn})",
                                                "Ushbu oyat/hadisning ma'nosi va foydalarini tushuntirib bering: ${currentQuote.arabicText} (${currentQuote.sourceUz})"
                                            )
                                            onOpenAi(q)
                                        },
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(MihrabIcons.AiSpark, null, modifier = Modifier.size(15.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text(appLanguage.pick("شرح وتفسير", "Tafsir & Guide", "Tafsir va izoh"), maxLines = 1)
                                    }
                                }
                            }
                        }
                    }

                    // Ayah of the Day Glass Feature Card
                    val (dailySurah, dailyAyah) = dailyAyahPair
                    LiquidGlassCard(
                        contentPadding = 0.dp,
                        borderColor = glass.accentGold.copy(alpha = 0.35f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(modifier = Modifier.fillMaxWidth()) {
                            IslamicGeometricPatternCanvas(
                                modifier = Modifier.matchParentSize(),
                                tint = glass.accentGold,
                                alpha = 0.04f
                            )
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Icon(MihrabIcons.MihrabArch, null, tint = glass.accentGold, modifier = Modifier.size(18.dp))
                                        Text(
                                            text = appLanguage.pick(
                                                "آية اليوم • ${dailySurah.nameAr}",
                                                "Ayah of the Day • ${dailySurah.nameEn}",
                                                "Kun oyati • ${dailySurah.nameEn}"
                                            ),
                                            style = MaterialTheme.typography.labelLarge,
                                            color = MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Surface(
                                        onClick = {
                                            shareDesignedVerseTextOrCard(
                                                context = context,
                                                surahLabel = "${dailySurah.nameAr} (${dailySurah.number}:${dailyAyah.number})",
                                                arabicText = dailyAyah.arabic,
                                                translation = if (isArabicUi) dailyAyah.tafsirMuyassar else dailyAyah.translationEn
                                            )
                                        },
                                        shape = CircleShape,
                                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(Icons.Rounded.Share, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(14.dp))
                                            Text(
                                                text = strings.shareAyah,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    }
                                }
                                Text(
                                    text = "﴿${dailyAyah.arabic}﴾",
                                    fontFamily = AmiriQuranFontFamily,
                                    fontSize = 21.sp,
                                    lineHeight = 36.sp,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                if (!isArabicUi) {
                                    Text(
                                        text = dailyAyah.translationEn,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (khushuPrePrayerMode) {
                item {
                    LiquidGlassCard(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                        borderColor = glass.accentGold.copy(alpha = 0.45f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            appLanguage.pick(
                                "استحضار الخشوع قبل الصلاة",
                                "Khushu' Reflection Before Prayer",
                                "Namozdan oldingi xushu' va tafakkur"
                            ),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            appLanguage.pick(
                                "توقف ١٠ ثوانٍ وتذكّر أنك تقف بين يدي ملك الملوك؛ صلِّ صلاة مودِّع.",
                                "Pause for 10 seconds. Imagine standing before the King of Kings as if this were your farewell prayer.",
                                "10 soniya to'xtab, olamlar Robbisi huzurida turganingizni his qiling; xayrlashuv namozi kabi o'qing."
                            ),
                            style = MaterialTheme.typography.bodyMedium
                        )
                        val rating = (todayLog?.khushuRating ?: 3L).toInt()
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                appLanguage.pick("حضور القلب اليوم: ", "Today's presence: ", "Bugungi qalb huzuri: "),
                                style = MaterialTheme.typography.labelLarge
                            )
                            (1..5).forEach { star ->
                                IconButton(
                                    onClick = { viewModel.setKhushuRating(star, todayLog) },
                                    modifier = Modifier.size(36.dp)
                                ) {
                                    Icon(
                                        Icons.Rounded.Star,
                                        contentDescription = "Khushu $star",
                                        tint = if (star <= rating) glass.accentGold else MaterialTheme.colorScheme.outline
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (isFriday) {
                item {
                    LiquidGlassCard(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.68f),
                        borderColor = glass.accentGold.copy(alpha = 0.45f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            appLanguage.pick(
                                "جمعة مباركة • سنن يوم الجمعة",
                                "Jumu'ah Mubarak • Friday Sunnahs",
                                "Juma muborak • Juma sunnatlari"
                            ),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            appLanguage.pick(
                                "• الغسل والتطيب • قراءة سورة الكهف • الإكثار من الصلاة على النبي ﷺ • تحري ساعة الإجابة قبل المغرب.",
                                "• Ghusl & fragrance • Surah Al-Kahf • Abundant Salawat ﷺ • Seek the final hour before Maghrib.",
                                "• G'usl va xushbo'ylik • Kahf surasi • Ko'p salavot ﷺ • Shomdan oldingi ijobat soatini kuting."
                            ),
                            style = MaterialTheme.typography.bodyMedium
                        )
                        if (appOperations.aiAssistantEnabled) {
                            OutlinedButton(onClick = onOpenKhutbahAi) {
                                Text(
                                    appLanguage.pick(
                                        "تلخيص خطبة الجمعة",
                                        "Summarize Today's Khutbah",
                                        "Juma xutbasini xulosa qilish"
                                    )
                                )
                            }
                        }
                    }
                }
            }

            // 4. Today's Prayer Timetable & Tracker
            item {
                val completedCount = listOf(
                    todayLog?.fajr == true,
                    todayLog?.dhuhr == true,
                    todayLog?.asr == true,
                    todayLog?.maghrib == true,
                    todayLog?.isha == true
                ).count { it }

                val activeVoice = adhanVoices.firstOrNull { it.id == settings.adhanVoiceId } ?: adhanVoices.firstOrNull()
                val activeVoiceLabel = when {
                    !settings.adhanEnabled -> if (isArabicUi) "الأذان متوقف" else "Adhan Muted"
                    settings.adhanVoiceId == "custom" && settings.customAdhanName.isNotBlank() -> settings.customAdhanName
                    activeVoice != null -> if (isArabicUi) activeVoice.nameAr else activeVoice.nameEn
                    else -> ""
                }

                LiquidGlassCard(
                    shape = RoundedCornerShape(28.dp),
                    contentPadding = 18.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(strings.prayerTracker, style = MaterialTheme.typography.titleLarge)
                            Text(
                                text = appLanguage.pick(
                                    "${formatNumerals("$completedCount / 5", useArabicDigits)} فرائض • $activeVoiceLabel",
                                    "${formatNumerals("$completedCount / 5", false)} Completed • $activeVoiceLabel",
                                    "$completedCount / 5 farz • $activeVoiceLabel"
                                ),
                                style = MaterialTheme.typography.bodyMedium.withTabularNums(),
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.AirplanemodeActive, null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(Modifier.width(4.dp))
                            Text(appLanguage.pick("قصر", "Qasr", "Qasr"), style = MaterialTheme.typography.labelLarge)
                            Spacer(Modifier.width(6.dp))
                            Switch(
                                checked = settings.travelerMode,
                                onCheckedChange = { viewModel.updateSettings(mapOf("travelerMode" to it)) }
                            )
                        }
                    }

                    LinearProgressIndicator(
                        progress = { completedCount / 5f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(CircleShape),
                        color = MaterialTheme.colorScheme.primary
                    )

                    val prayerRows = listOf(
                        Triple(schedule.fajr, todayLog?.fajr == true, "fajr"),
                        Triple(schedule.dhuhr, todayLog?.dhuhr == true, "dhuhr"),
                        Triple(schedule.asr, todayLog?.asr == true, "asr"),
                        Triple(schedule.maghrib, todayLog?.maghrib == true, "maghrib"),
                        Triple(schedule.isha, todayLog?.isha == true, "isha")
                    )
                    val enteredCount = prayerRows.count { nowMinutes >= it.first.timeMinutes }
                    val pendingCount = (prayerRows.size - enteredCount).coerceAtLeast(0)

                    Text(
                        text = appLanguage.pick(
                            "دخل وقتها: ${formatNumerals(enteredCount.toString(), useArabicDigits)} • لم يدخل بعد: ${formatNumerals(pendingCount.toString(), useArabicDigits)}",
                            "Entered: $enteredCount • Upcoming: $pendingCount",
                            "Vaqti kirgan: $enteredCount • Hali kirmagan: $pendingCount"
                        ),
                        style = MaterialTheme.typography.labelMedium.withTabularNums(),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    prayerRows.forEach { (entry, checked, key) ->
                        val mode = AdhanAlertMode.fromId(settings.perPrayerAdhanModes[key])
                        val isEntered = nowMinutes >= entry.timeMinutes
                        val minutesUntil = (entry.timeMinutes - nowMinutes).coerceAtLeast(0)
                        PrayerRowItem(
                            entry = entry,
                            isCompleted = checked,
                            isNext = nextPrayerEntry.key == entry.key,
                            isEntered = isEntered,
                            minutesUntil = minutesUntil,
                            alertMode = mode,
                            appLanguage = appLanguage,
                            useArabicDigits = useArabicDigits,
                            onToggle = {
                                if (isEntered || checked) {
                                    viewModel.togglePrayerToday(key, todayLog)
                                } else {
                                    val formattedEntryTime = formatPrayerTimeForUi(entry.formattedTime, appLanguage, useArabicDigits)
                                    viewModel.showMessage(
                                        appLanguage.pick(
                                            "لم يدخل وقت صلاة ${entry.nameFor(appLanguage)} بعد — يدخل الساعة $formattedEntryTime",
                                            "${entry.nameFor(appLanguage)} time has not entered yet (at $formattedEntryTime)",
                                            "${entry.nameFor(appLanguage)} vaqti hali kirmadi ($formattedEntryTime da kiradi)"
                                        )
                                    )
                                }
                            },
                            onOpenAdhan = { showAdhanSheet = true }
                        )
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp), color = glass.glassBorder)
                    Text(
                        appLanguage.pick("السنن الرواتب والنوافل", "Sunnah & Nawafil Schedule", "Sunnat va nafl namozlar"),
                        style = MaterialTheme.typography.titleMedium
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        LiquidGlassPill(
                            selected = todayLog?.sunnahRawatib == true,
                            onClick = { viewModel.togglePrayerToday("sunnahRawatib", todayLog) },
                            label = appLanguage.pick("السنن الرواتب (١٢)", "12 Rawatib", "12 Rakat Sunnat")
                        )
                        LiquidGlassPill(
                            selected = todayLog?.duha == true,
                            onClick = { viewModel.togglePrayerToday("duha", todayLog) },
                            label = appLanguage.pick("الضحى", "Duha", "Zuho")
                        )
                        LiquidGlassPill(
                            selected = todayLog?.witr == true,
                            onClick = { viewModel.togglePrayerToday("witr", todayLog) },
                            label = appLanguage.pick("الوتر", "Witr", "Vitr")
                        )
                        LiquidGlassPill(
                            selected = todayLog?.qiyam == true,
                            onClick = { viewModel.togglePrayerToday("qiyam", todayLog) },
                            label = appLanguage.pick("قيام الليل", "Qiyam / Tahajjud", "Tahajjud")
                        )
                    }
                }
            }

            // 4b. Prayer Entry Alerts, Volume-Key Adhan Mute, Morning/Evening Adhkar & Tahajjud Reminders
            item {
                val reminderFlowState by MihrabReminderManager.settingsFlow.collectAsStateWithLifecycle()
                val reminderState = reminderFlowState ?: remember(context) {
                    MihrabReminderManager.getSettings(context)
                }

                fun updateReminders(updater: (MihrabReminderSettings) -> MihrabReminderSettings) {
                    MihrabReminderManager.updateSettings(context, updater)
                    MihrabReminderManager.syncAndScheduleAll(
                        context = context,
                        settings = settings,
                        offsets = manualOffsets,
                        language = appLanguage,
                        useIndic = useIndic,
                        customAdhanPath = localPrefs?.customAdhanLocalPath.orEmpty()
                    )
                }

                LiquidGlassCard(
                    shape = RoundedCornerShape(26.dp),
                    containerColor = glass.glassFillStrong,
                    borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.32f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("spiritual_reminders_card")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        IconMedallion(icon = MihrabIcons.PrayerBell, tint = MaterialTheme.colorScheme.primary)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = appLanguage.pick(
                                    "التنبيهات والأذان والتهجد والأذكار",
                                    "Prayer, Adhan, Adhkar & Tahajjud Alerts",
                                    "Namoz, Azon, Zikr va Tahajjud eslatmalari"
                                ),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = appLanguage.pick(
                                    "تنبيه دخول الصلاة على شاشة القفل مع إطفاء الأذان بزر الصوت.",
                                    "Lock-screen Adhan controls (press Volume key to silence) & daily reminders.",
                                    "Qulf ekranida azon boshqaruvi (ovoz tugmasi bilan o'chirish) va kundalik eslatmalar."
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    HorizontalDivider(color = glass.glassBorder)

                    // 1. Prayer Entry & Lock-Screen Adhan Toggle
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                appLanguage.pick(
                                    "إشعار دخول وقت الصلاة والأذان",
                                    "Prayer Entry Notification & Adhan",
                                    "Namoz vaqti kirishi va azon bildirishnomasi"
                                ),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                appLanguage.pick(
                                    "يظهر في شاشة القفل وشريط التحكم وتطفئه بزر الصوت",
                                    "Appears on Lock Screen & Shade; press Volume keys to mute",
                                    "Qulf ekrani va boshqaruv panelida ko'rinadi"
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = reminderState.prayerEntryAlertsEnabled,
                            onCheckedChange = { enabled ->
                                updateReminders { it.copy(prayerEntryAlertsEnabled = enabled) }
                            }
                        )
                    }

                    OutlinedButton(
                        onClick = {
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                            ) {
                                notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                            } else {
                                val nextMode = AdhanAlertMode.fromId(settings.perPrayerAdhanModes[nextPrayerEntry.key])
                                AdhanRuntimeController.triggerAdhan(
                                    context = context,
                                    prayerKey = nextPrayerEntry.key,
                                    prayerLabel = nextPrayerEntry.nameFor(appLanguage),
                                    prayerTime = formatNumerals(nextPrayerEntry.formattedTime, useArabicDigits),
                                    voiceId = settings.adhanVoiceId,
                                    mode = if (nextMode == AdhanAlertMode.SILENT) AdhanAlertMode.TAKBIR_ONLY else nextMode,
                                    customLocalPath = localPrefs?.customAdhanLocalPath.orEmpty(),
                                    language = appLanguage
                                )
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("test_lockscreen_adhan_button")
                    ) {
                        Icon(Icons.Rounded.PlayArrow, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            appLanguage.pick(
                                "تجربة إشعار الأذان (شاشة القفل + شريط التحكم + زر الصوت)",
                                "Test Lock-Screen Adhan Alert (Volume Key Mutes)",
                                "Qulf ekrani azonini sinash (Ovoz tugmasi o'chiradi)"
                            )
                        )
                    }

                    HorizontalDivider(color = glass.glassBorder)

                    // 2. Morning Adhkar Reminder
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(MihrabIcons.PrayerDawn, null, tint = glass.accentGold, modifier = Modifier.size(20.dp))
                            Column {
                                Text(
                                    appLanguage.pick("تذكير أذكار الصباح", "Morning Adhkar Reminder", "Tonggi zikrlar eslatmasi"),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    formatNumerals(
                                        String.format("%02d:%02d", reminderState.adhkarMorningHour, reminderState.adhkarMorningMinute),
                                        useArabicDigits
                                    ),
                                    style = MaterialTheme.typography.labelSmall.withTabularNums(),
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            TextButton(
                                onClick = { MihrabReminderManager.sendAdhkarReminderNow(context, isMorning = true, language = appLanguage) }
                            ) {
                                Text(appLanguage.pick("تجربة", "Test", "Sinash"))
                            }
                            Switch(
                                checked = reminderState.adhkarMorningEnabled,
                                onCheckedChange = { enabled ->
                                    updateReminders { it.copy(adhkarMorningEnabled = enabled) }
                                }
                            )
                        }
                    }
                    if (reminderState.adhkarMorningEnabled) {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf(5 to 30, 6 to 0, 6 to 30, 7 to 0).forEach { (h, m) ->
                                val selected = reminderState.adhkarMorningHour == h && reminderState.adhkarMorningMinute == m
                                val lbl = formatNumerals(String.format("%02d:%02d", h, m), useArabicDigits)
                                LiquidGlassPill(
                                    selected = selected,
                                    onClick = {
                                        updateReminders { it.copy(adhkarMorningHour = h, adhkarMorningMinute = m) }
                                    },
                                    label = lbl
                                )
                            }
                        }
                    }

                    // 3. Evening Adhkar Reminder
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(MihrabIcons.PrayerMaghrib, null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(20.dp))
                            Column {
                                Text(
                                    appLanguage.pick("تذكير أذكار المساء", "Evening Adhkar Reminder", "Kechki zikrlar eslatmasi"),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    formatNumerals(
                                        String.format("%02d:%02d", reminderState.adhkarEveningHour, reminderState.adhkarEveningMinute),
                                        useArabicDigits
                                    ),
                                    style = MaterialTheme.typography.labelSmall.withTabularNums(),
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            TextButton(
                                onClick = { MihrabReminderManager.sendAdhkarReminderNow(context, isMorning = false, language = appLanguage) }
                            ) {
                                Text(appLanguage.pick("تجربة", "Test", "Sinash"))
                            }
                            Switch(
                                checked = reminderState.adhkarEveningEnabled,
                                onCheckedChange = { enabled ->
                                    updateReminders { it.copy(adhkarEveningEnabled = enabled) }
                                }
                            )
                        }
                    }
                    if (reminderState.adhkarEveningEnabled) {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf(16 to 30, 17 to 0, 17 to 30, 18 to 0).forEach { (h, m) ->
                                val selected = reminderState.adhkarEveningHour == h && reminderState.adhkarEveningMinute == m
                                val lbl = formatNumerals(String.format("%02d:%02d", h, m), useArabicDigits)
                                LiquidGlassPill(
                                    selected = selected,
                                    onClick = {
                                        updateReminders { it.copy(adhkarEveningHour = h, adhkarEveningMinute = m) }
                                    },
                                    label = lbl
                                )
                            }
                        }
                    }

                    HorizontalDivider(color = glass.glassBorder)

                    // 4. Tahajjud & Qiyam al-Layl Reminder (Custom Time + Custom Sound + Volume)
                    val resolvedTahajjudTime = MihrabReminderManager.formatTahajjudTargetTime(
                        cfg = reminderState,
                        lastThirdTimeStr = schedule.lastThirdQiyam,
                        fajrMinutes = schedule.fajr.timeMinutes,
                        useArabicDigits = useArabicDigits
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(MihrabIcons.KhushuStar, null, tint = glass.accentGold, modifier = Modifier.size(20.dp))
                            Column {
                                Text(
                                    appLanguage.pick("تذكير صلاة التهجد وقيام الليل", "Tahajjud & Qiyam Reminder", "Tahajjud va tungi namoz eslatmasi"),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    appLanguage.pick(
                                        "موعد التنبيه المحدد: $resolvedTahajjudTime • الثلث الأخير ${formatNumerals(schedule.lastThirdQiyam, useArabicDigits)}",
                                        "Alert set: $resolvedTahajjudTime • Last Third ${schedule.lastThirdQiyam}",
                                        "Ogohlantirish: $resolvedTahajjudTime • Oxirgi uchdan bir ${schedule.lastThirdQiyam}"
                                    ),
                                    style = MaterialTheme.typography.labelSmall.withTabularNums(),
                                    color = glass.accentGold
                                )
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            TextButton(
                                onClick = {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                                    ) {
                                        notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                    } else {
                                        MihrabReminderManager.testTahajjudAlertNow(context, appLanguage, resolvedTahajjudTime)
                                    }
                                }
                            ) {
                                Text(appLanguage.pick("تجربة", "Test", "Sinash"))
                            }
                            Switch(
                                checked = reminderState.tahajjudReminderEnabled,
                                onCheckedChange = { enabled ->
                                    updateReminders { it.copy(tahajjudReminderEnabled = enabled) }
                                }
                            )
                        }
                    }
                    if (reminderState.tahajjudReminderEnabled) {
                        Text(
                            text = appLanguage.pick("توقيت تنبيه التهجد:", "Tahajjud Alarm Time:", "Tahajjud vaqti:"),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf(
                                0 to appLanguage.pick("بداية الثلث الأخير", "Last Third Start", "Oxirgi uchdan bir"),
                                45 to appLanguage.pick("قبل الفجر بـ ٤٥ د", "45m Before Fajr", "Bomdoddan 45m oldin"),
                                60 to appLanguage.pick("قبل الفجر بـ ٦٠ د", "60m Before Fajr", "Bomdoddan 60m oldin")
                            ).forEach { (offsetMin, label) ->
                                LiquidGlassPill(
                                    selected = !reminderState.tahajjudUseCustomClock && reminderState.tahajjudOffsetBeforeFajrMin == offsetMin,
                                    onClick = {
                                        updateReminders {
                                            it.copy(
                                                tahajjudUseCustomClock = false,
                                                tahajjudOffsetBeforeFajrMin = offsetMin
                                            )
                                        }
                                    },
                                    label = label
                                )
                            }
                            LiquidGlassPill(
                                selected = reminderState.tahajjudUseCustomClock,
                                onClick = {
                                    updateReminders { it.copy(tahajjudUseCustomClock = true) }
                                },
                                label = appLanguage.pick("وقت محدد بالضبط", "Exact Custom Time", "Aniq vaqt tanlash")
                            )
                        }

                        if (reminderState.tahajjudUseCustomClock) {
                            Surface(
                                color = glass.glassSubtleFill,
                                border = BorderStroke(1.dp, glass.accentGold.copy(alpha = 0.45f)),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("tahajjud_exact_clock_picker")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                    horizontalArrangement = Arrangement.SpaceEvenly,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            appLanguage.pick("الساعة", "Hour", "Soat"),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            IconButton(
                                                onClick = {
                                                    updateReminders {
                                                        it.copy(tahajjudCustomHour = (it.tahajjudCustomHour + 23) % 24)
                                                    }
                                                }
                                            ) {
                                                Icon(Icons.Rounded.Remove, contentDescription = "Decrease hour")
                                            }
                                            Text(
                                                text = formatNumerals(String.format("%02d", reminderState.tahajjudCustomHour), useArabicDigits),
                                                style = MaterialTheme.typography.headlineSmall.withTabularNums(),
                                                fontWeight = FontWeight.Bold,
                                                color = glass.accentGold
                                            )
                                            IconButton(
                                                onClick = {
                                                    updateReminders {
                                                        it.copy(tahajjudCustomHour = (it.tahajjudCustomHour + 1) % 24)
                                                    }
                                                }
                                            ) {
                                                Icon(Icons.Rounded.Add, contentDescription = "Increase hour")
                                            }
                                        }
                                    }
                                    Text(":", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            appLanguage.pick("الدقيقة", "Minute", "Daqiqa"),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            IconButton(
                                                onClick = {
                                                    updateReminders {
                                                        it.copy(tahajjudCustomMinute = (it.tahajjudCustomMinute + 59) % 60)
                                                    }
                                                }
                                            ) {
                                                Icon(Icons.Rounded.Remove, contentDescription = "Decrease minute")
                                            }
                                            Text(
                                                text = formatNumerals(String.format("%02d", reminderState.tahajjudCustomMinute), useArabicDigits),
                                                style = MaterialTheme.typography.headlineSmall.withTabularNums(),
                                                fontWeight = FontWeight.Bold,
                                                color = glass.accentGold
                                            )
                                            IconButton(
                                                onClick = {
                                                    updateReminders {
                                                        it.copy(tahajjudCustomMinute = (it.tahajjudCustomMinute + 1) % 60)
                                                    }
                                                }
                                            ) {
                                                Icon(Icons.Rounded.Add, contentDescription = "Increase minute")
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Text(
                            text = appLanguage.pick("تخصيص صوت تنبيه التهجد:", "Customize Tahajjud Sound:", "Tahajjud ovozini tanlash:"),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            val soundChoices = buildList {
                                add("takbir_calm" to appLanguage.pick("تكبير هادئ", "Calm Takbir", "Sokin takbir"))
                                add("fajr_chime" to appLanguage.pick("نغمة فجرية", "Fajr Chime", "Tonggi ohang"))
                                add("haram_call" to appLanguage.pick("نداء الحرم", "Haram Call", "Haram azoni"))
                                add("alafasy" to appLanguage.pick("العفاسي", "Alafasy", "Alafasy"))
                                add("silent_notif" to appLanguage.pick("إشعار صامت", "Silent Alert", "Ovozsiz"))
                                if (reminderState.tahajjudCustomAudioPath.isNotBlank()) {
                                    add(
                                        "custom" to (reminderState.tahajjudCustomAudioName.take(18)
                                            .ifBlank { appLanguage.pick("صوت مخصص", "Custom Audio", "Maxsus ovoz") })
                                    )
                                }
                            }
                            soundChoices.forEach { (sId, sLabel) ->
                                LiquidGlassPill(
                                    selected = reminderState.tahajjudSoundId == sId,
                                    onClick = {
                                        updateReminders { it.copy(tahajjudSoundId = sId) }
                                    },
                                    label = sLabel
                                )
                            }
                        }

                        OutlinedButton(
                            onClick = { tahajjudAudioPickerLauncher.launch(arrayOf("audio/*")) },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("pick_custom_tahajjud_audio_button")
                        ) {
                            Icon(Icons.Rounded.AudioFile, null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(
                                appLanguage.pick(
                                    "تخصيص صوت من الجهاز (MP3 / M4A)",
                                    "Pick Custom Tahajjud Audio from Device",
                                    "Qurilmadan maxsus Tahajjud ovozini tanlash"
                                )
                            )
                        }

                        if (reminderState.tahajjudSoundId != "silent_notif") {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Icon(Icons.Rounded.VolumeUp, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                                        Text(
                                            appLanguage.pick("مستوى صوت التهجد", "Tahajjud Volume", "Tahajjud ovoz balandligi"),
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                    }
                                    Text(
                                        text = formatNumerals("${reminderState.tahajjudVolumePercent}%", useArabicDigits),
                                        style = MaterialTheme.typography.labelLarge.withTabularNums(),
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Slider(
                                    value = reminderState.tahajjudVolumePercent.toFloat(),
                                    onValueChange = { vol ->
                                        updateReminders { it.copy(tahajjudVolumePercent = vol.toInt().coerceIn(20, 100)) }
                                    },
                                    valueRange = 20f..100f
                                )
                            }
                        }

                        OutlinedButton(
                            onClick = {
                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                    ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                                ) {
                                    notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                } else {
                                    MihrabReminderManager.testTahajjudAlertNow(context, appLanguage, resolvedTahajjudTime)
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("test_tahajjud_sound_button")
                        ) {
                            Icon(Icons.Rounded.PlayArrow, null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(
                                appLanguage.pick(
                                    "تجربة رنين التهجد بالصوت والمستوى المختار",
                                    "Test Tahajjud Alert with Selected Sound",
                                    "Tanlangan ovoz bilan Tahajjudni sinash"
                                )
                            )
                        }
                    }
                }
            }

            // 5. Qada Missed Prayers Counter
            item {
                LiquidGlassCard(
                    shape = RoundedCornerShape(26.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(strings.qadaCounter, style = MaterialTheme.typography.titleLarge)
                    Text(
                        appLanguage.pick(
                            "تابع قضاء الصلوات الفائتة وأتمها بالتدريج.",
                            "Track and gradually fulfill missed obligatory prayers with ease.",
                            "Qazo namozlaringizni tartib bilan hisoblab, ado etib boring."
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    val qadaItems = listOf(
                        Triple(schedule.fajr.nameFor(appLanguage), "qadaFajr", settings.qadaFajr),
                        Triple(schedule.dhuhr.nameFor(appLanguage), "qadaDhuhr", settings.qadaDhuhr),
                        Triple(schedule.asr.nameFor(appLanguage), "qadaAsr", settings.qadaAsr),
                        Triple(schedule.maghrib.nameFor(appLanguage), "qadaMaghrib", settings.qadaMaghrib),
                        Triple(schedule.isha.nameFor(appLanguage), "qadaIsha", settings.qadaIsha)
                    )
                    qadaItems.forEach { (label, field, value) ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(label, style = MaterialTheme.typography.titleMedium)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(onClick = { viewModel.adjustQada(field, value, -1L) }) {
                                    Icon(Icons.Rounded.Remove, contentDescription = "Decrease $label Qada")
                                }
                                Text(
                                    text = formatNumerals(value.toString(), useArabicDigits),
                                    style = MaterialTheme.typography.titleMedium.withTabularNums(),
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp)
                                )
                                IconButton(onClick = { viewModel.adjustQada(field, value, 1L) }) {
                                    Icon(Icons.Rounded.Add, contentDescription = "Increase $label Qada")
                                }
                            }
                        }
                    }
                }
            }

            // 6. Real GPS Nearby Mosques & Iqamah Times
            if (appOperations.nearbyMosquesEnabled) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "${strings.nearbyMosquesTitle} (${settings.city})",
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(
                                appLanguage.pick(
                                    "تحديث مباشر عبر الخريطة المفتوحة (OpenStreetMap) مع المسار",
                                    "Live OpenStreetMap GPS search with turn-by-turn directions",
                                    "OpenStreetMap orqali real GPS masjidlar qidiruvi va yo'nalish"
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(
                            onClick = { viewModel.refreshNearbyMosques(settings, manualOffsets, appLanguage) }
                        ) {
                            if (nearbyMosquesLoading) {
                                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                            } else {
                                Icon(Icons.Rounded.Refresh, contentDescription = "Refresh mosques")
                            }
                        }
                    }
                }
                items(mosques) { mosque ->
                    LiquidGlassCard(
                        onClick = {
                            FeatureUsageTracker.recordUsage(context, SmartFeatureId.MOSQUES)
                            LocationAndMosqueLocator.openMosqueDirections(context, mosque)
                        },
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                Icon(Icons.Rounded.Mosque, null, tint = MaterialTheme.colorScheme.primary)
                                Spacer(Modifier.width(8.dp))
                                Column {
                                    Text(mosque.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    if (mosque.address.isNotBlank()) {
                                        Text(
                                            mosque.address,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                            Surface(
                                color = if (mosque.isRealOsmData) MaterialTheme.colorScheme.primary.copy(alpha = 0.14f) else glass.glassSubtleFill,
                                shape = CircleShape
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(Icons.Rounded.Directions, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(14.dp))
                                    Text(
                                        formatNumerals(mosque.distanceLabel, useArabicDigits),
                                        style = MaterialTheme.typography.labelLarge.withTabularNums(),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                        val iqFajr = formatPrayerTimeForUi(mosque.iqamahFajr, appLanguage, useArabicDigits)
                        val iqDhuhr = formatPrayerTimeForUi(mosque.iqamahDhuhr, appLanguage, useArabicDigits)
                        val iqAsr = formatPrayerTimeForUi(mosque.iqamahAsr, appLanguage, useArabicDigits)
                        val iqMaghrib = formatPrayerTimeForUi(mosque.iqamahMaghrib, appLanguage, useArabicDigits)
                        val iqIsha = formatPrayerTimeForUi(mosque.iqamahIsha, appLanguage, useArabicDigits)
                        val khutbahFormatted = formatPrayerTimeForUi(mosque.jummahKhutbah, appLanguage, useArabicDigits)
                        Text(
                            appLanguage.pick(
                                "الإقامة: الفجر $iqFajr • الظهر $iqDhuhr • العصر $iqAsr • المغرب $iqMaghrib • العشاء $iqIsha",
                                "Iqamah: Fajr $iqFajr • Dhuhr $iqDhuhr • Asr $iqAsr • Maghrib $iqMaghrib • Isha $iqIsha",
                                "Iqoma: Bomdod $iqFajr • Peshin $iqDhuhr • Asr $iqAsr • Shom $iqMaghrib • Xufton $iqIsha"
                            ),
                            style = MaterialTheme.typography.bodyMedium.withTabularNums()
                        )
                        Text(
                            appLanguage.pick(
                                "خطبة الجمعة: $khutbahFormatted",
                                "Jumu'ah Khutbah: $khutbahFormatted",
                                "Juma xutbasi: $khutbahFormatted"
                            ),
                            style = MaterialTheme.typography.labelLarge,
                            color = glass.accentGold
                        )
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            mosque.facilities.forEach { facility ->
                                Surface(
                                    color = glass.glassSubtleFill,
                                    border = BorderStroke(1.dp, glass.glassBorder),
                                    shape = CircleShape
                                ) {
                                    Text(
                                        text = facility,
                                        style = MaterialTheme.typography.labelSmall,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 7. Bottom Smart Frequently-Used Shortcuts & Home Screen Pinning
            if (appOperations.smartShortcutsEnabled) {
                item {
                    val topFeatures = remember(usageVersion, context) {
                        FeatureUsageTracker.getTopFeatures(context, 5)
                    }

                    fun launchSmartFeature(fid: SmartFeatureId) {
                        FeatureUsageTracker.recordUsage(context, fid)
                        when (fid) {
                            SmartFeatureId.MUSHAF -> onOpenMushaf()
                            SmartFeatureId.TASBIH -> onOpenTasbih()
                            SmartFeatureId.ADHKAR -> onOpenAdhkar()
                            SmartFeatureId.AI_COMPANION -> onOpenAi(null)
                            SmartFeatureId.QIBLA -> showQiblaSheet = true
                            SmartFeatureId.MOSQUES -> scope.launch {
                                val targetIndex = (listState.layoutInfo.totalItemsCount - 2).coerceAtLeast(0)
                                listState.animateScrollToItem(targetIndex)
                            }
                            SmartFeatureId.KHATMAH -> onOpenKhatmah()
                            SmartFeatureId.ZAKAT -> onOpenZakat()
                            SmartFeatureId.HIJRI -> onOpenHijri()
                            SmartFeatureId.RAKAH -> showRakahCounterSheet = true
                        }
                    }

                    fun pinTargetForFeature(fid: SmartFeatureId): LauncherShortcutTarget? = when (fid) {
                        SmartFeatureId.MUSHAF, SmartFeatureId.KHATMAH -> LauncherShortcutTarget.QURAN
                        SmartFeatureId.TASBIH, SmartFeatureId.ADHKAR -> LauncherShortcutTarget.TASBIH
                        SmartFeatureId.AI_COMPANION -> LauncherShortcutTarget.AI
                        SmartFeatureId.QIBLA, SmartFeatureId.MOSQUES -> LauncherShortcutTarget.PRAYER
                        else -> null
                    }

                    LiquidGlassCard(
                        shape = RoundedCornerShape(26.dp),
                        borderColor = glass.accentGold.copy(alpha = 0.4f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("bottom_smart_shortcuts_card")
                    ) {
                        Text(strings.smartShortcutsTitle, style = MaterialTheme.typography.titleLarge)
                        Text(
                            appLanguage.pick(
                                "أكثر المزايا التي تستخدمها للوصول السريع وتثبيتها على شاشة الهاتف.",
                                "Your most frequently used tools, ranked automatically with 1-tap home screen pinning.",
                                "Eng ko'p foydalanilgan bo'limlaringiz va telefon ekraniga yorliq sifatida qo'shish."
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        topFeatures.forEach { ranked ->
                            val icon = when (ranked.feature) {
                                SmartFeatureId.MUSHAF -> MihrabIcons.NavQuranOutlined
                                SmartFeatureId.TASBIH -> MihrabIcons.TasbihBeads
                                SmartFeatureId.ADHKAR -> MihrabIcons.DuaHands
                                SmartFeatureId.AI_COMPANION -> MihrabIcons.AiSpark
                                SmartFeatureId.QIBLA -> MihrabIcons.KaabaCube
                                SmartFeatureId.MOSQUES -> MihrabIcons.NavPrayerOutlined
                                SmartFeatureId.KHATMAH -> MihrabIcons.KhatmahSeal
                                SmartFeatureId.ZAKAT -> MihrabIcons.ZakatBalance
                                SmartFeatureId.HIJRI -> MihrabIcons.HijriCalendar
                                SmartFeatureId.RAKAH -> MihrabIcons.RakahClock
                            }
                            val pinTarget = pinTargetForFeature(ranked.feature)
                            Surface(
                                onClick = { launchSmartFeature(ranked.feature) },
                                color = glass.glassSubtleFill,
                                border = BorderStroke(1.dp, glass.glassBorder),
                                shape = MihrabChamferShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        IconMedallion(
                                            icon = icon,
                                            tint = MaterialTheme.colorScheme.primary,
                                            size = 36.dp,
                                            iconSize = 18.dp
                                        )
                                        Column {
                                            Text(
                                                ranked.feature.labelFor(appLanguage),
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold
                                            )
                                            if (ranked.count > 0) {
                                                Text(
                                                    appLanguage.pick(
                                                        "استُخدم ${formatNumerals(ranked.count.toString(), useArabicDigits)} مرة",
                                                        "Opened ${ranked.count}×",
                                                        "${ranked.count} marta ochilgan"
                                                    ),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                    }
                                    if (pinTarget != null && LauncherShortcutHelper.isPinSupported(context)) {
                                        IconButton(
                                            onClick = {
                                                val ok = LauncherShortcutHelper.requestPinShortcut(context, pinTarget, appLanguage)
                                                viewModel.showMessage(
                                                    if (ok) appLanguage.pick(
                                                        "أُرسل طلب إضافة الاختصار للشاشة الرئيسية",
                                                        "Home screen shortcut pin requested",
                                                        "Bosh ekranga yorliq qo'shish so'raldi"
                                                    ) else appLanguage.pick(
                                                        "مشغّل النظام لا يدعم التثبيت التلقائي",
                                                        "Launcher does not support pinned shortcuts",
                                                        "Qurilma yorliq qo'shishni qo'llab-quvvatlamaydi"
                                                    )
                                                )
                                            }
                                        ) {
                                            Icon(Icons.Rounded.PushPin, contentDescription = strings.pinShortcutsTitle, tint = glass.accentGold)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // --- CUSTOM ADHAN & PER-PRAYER ALERT SHEET ---
    if (showAdhanSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val fallbackVoice = adhanVoices.first()
        val selectedVoice = adhanVoices.firstOrNull { it.id == settings.adhanVoiceId } ?: fallbackVoice
        val customPath = localPrefs?.customAdhanLocalPath?.takeIf { it.isNotBlank() }

        ModalBottomSheet(
            onDismissRequest = {
                adhanAudioPlayer.stop()
                showAdhanSheet = false
            },
            sheetState = sheetState,
            containerColor = glass.glassFillStrong
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        IconMedallion(icon = MihrabIcons.PrayerBell, tint = MaterialTheme.colorScheme.primary)
                        Text(strings.adhanSettingsTitle, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    }
                    Switch(
                        checked = settings.adhanEnabled,
                        onCheckedChange = { viewModel.updateSettings(mapOf("adhanEnabled" to it)) }
                    )
                }

                if (adhanState.isPlaying || adhanState.isBuffering || !adhanState.errorMessage.isNullOrBlank()) {
                    LiquidGlassCard(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                        contentPadding = 12.dp
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                if (adhanState.isBuffering) {
                                    CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                                } else {
                                    AdhanWaveformIndicator(color = MaterialTheme.colorScheme.primary)
                                }
                                Column {
                                    Text(adhanState.activeLabel, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                    if (!adhanState.errorMessage.isNullOrBlank()) {
                                        Text(adhanState.errorMessage!!, style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            }
                            if (adhanState.isPlaying || adhanState.isBuffering) {
                                OutlinedButton(onClick = { adhanAudioPlayer.stop() }) {
                                    Icon(Icons.Rounded.Stop, null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(strings.stopAdhan)
                                }
                            }
                        }
                    }
                }

                Text(strings.chooseAdhanVoice, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

                adhanVoices.forEach { voice ->
                    val isSelected = settings.adhanVoiceId == voice.id
                    val isPlayingThis = adhanState.isPlaying && adhanState.activeLabel == voice.nameAr
                    LiquidGlassCard(
                        onClick = { viewModel.updateSettings(mapOf("adhanVoiceId" to voice.id)) },
                        containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f) else glass.glassFill,
                        borderColor = if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.6f) else glass.glassBorder,
                        contentPadding = 12.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("adhan_voice_${voice.id}")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(if (isArabicUi) voice.nameAr else voice.nameEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text(voice.muezzin, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                if (isPlayingThis) {
                                    AdhanWaveformIndicator(color = MaterialTheme.colorScheme.primary)
                                }
                                OutlinedButton(
                                    onClick = {
                                        if (isPlayingThis) {
                                            adhanAudioPlayer.stop()
                                        } else {
                                            adhanAudioPlayer.playPreview(voice, AdhanAlertMode.FULL_ADHAN)
                                        }
                                    }
                                ) {
                                    Icon(
                                        if (isPlayingThis) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                                        null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Text(if (isPlayingThis) strings.stopAdhan else strings.previewAdhan)
                                }
                                if (isSelected) {
                                    Icon(Icons.Rounded.CheckCircle, null, tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }

                if (appOperations.customAdhanUploadEnabled) {
                    LiquidGlassCard(
                        containerColor = if (settings.adhanVoiceId == "custom") MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f) else glass.glassFill,
                        contentPadding = 12.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Rounded.AudioFile, null, tint = MaterialTheme.colorScheme.primary)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(strings.uploadCustomAdhan, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                if (settings.customAdhanName.isNotBlank()) {
                                    Text(
                                        text = "${appLanguage.pick("الملف المختار", "Selected", "Tanlangan fayl")}: ${settings.customAdhanName}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { audioPickerLauncher.launch(arrayOf("audio/*")) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("pick_custom_adhan_button")
                            ) {
                                Text(strings.uploadCustomAdhan)
                            }
                            if (!customPath.isNullOrBlank()) {
                                OutlinedButton(
                                    onClick = {
                                        viewModel.updateSettings(mapOf("adhanVoiceId" to "custom"))
                                        adhanAudioPlayer.playPreview(
                                            voice = selectedVoice,
                                            mode = AdhanAlertMode.FULL_ADHAN,
                                            customLocalPath = customPath,
                                            customDisplayName = settings.customAdhanName
                                        )
                                    }
                                ) {
                                    Icon(Icons.Rounded.PlayArrow, null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(strings.previewAdhan)
                                }
                            }
                        }
                    }
                }

                HorizontalDivider(color = glass.glassBorder)
                Text(
                    appLanguage.pick("تخصيص تنبيه كل صلاة", "Per-Prayer Notification Mode", "Har bir namoz uchun bildirishnoma turi"),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                val fivePrayers = listOf(
                    "fajr" to schedule.fajr.nameFor(appLanguage),
                    "dhuhr" to schedule.dhuhr.nameFor(appLanguage),
                    "asr" to schedule.asr.nameFor(appLanguage),
                    "maghrib" to schedule.maghrib.nameFor(appLanguage),
                    "isha" to schedule.isha.nameFor(appLanguage)
                )

                fivePrayers.forEach { (pKey, pLabel) ->
                    val currentMode = AdhanAlertMode.fromId(settings.perPrayerAdhanModes[pKey])
                    LiquidGlassCard(contentPadding = 12.dp) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(MihrabIcons.iconForPrayer(pKey), null, tint = MaterialTheme.colorScheme.primary)
                                Text(pLabel, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            }
                            IconButton(
                                onClick = {
                                    adhanAudioPlayer.playPreview(
                                        voice = selectedVoice,
                                        mode = currentMode,
                                        customLocalPath = if (settings.adhanVoiceId == "custom") customPath else null,
                                        customDisplayName = settings.customAdhanName
                                    )
                                }
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = strings.previewAdhan)
                            }
                        }
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            AdhanAlertMode.entries.forEach { mode ->
                                LiquidGlassPill(
                                    selected = currentMode == mode,
                                    onClick = { viewModel.savePerPrayerAdhanMode(settings.perPrayerAdhanModes, pKey, mode) },
                                    icon = MihrabIcons.iconForAdhanMode(mode),
                                    label = mode.labelFor(appLanguage)
                                )
                            }
                        }
                    }
                }

                Button(
                    onClick = {
                        adhanAudioPlayer.stop()
                        showAdhanSheet = false
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(appLanguage.pick("تم", "Done", "Tayyor"))
                }
                Spacer(Modifier.height(12.dp))
            }
        }
    }

    if (showQiblaSheet) {
        ModalBottomSheet(
            onDismissRequest = { showQiblaSheet = false },
            containerColor = glass.glassFillStrong
        ) {
            QiblaAndLocationDialogContent(
                currentCity = settings.city,
                qiblaBearing = schedule.qiblaBearingDegrees,
                distanceKm = schedule.distanceToKaabaKm,
                isArabicUi = isArabicUi,
                useIndic = useIndic,
                arQiblaEnabled = appOperations.arQiblaEnabled,
                appLanguage = appLanguage,
                onSelectCity = { preset -> viewModel.selectCityPreset(preset) },
                onGpsLocation = { label, lat, lng -> viewModel.updateLocationCoordinates(label, lat, lng) },
                onClose = { showQiblaSheet = false }
            )
        }
    }

    if (showMethodSheet) {
        var autoSyncAladhan by remember(prayerPrecisionVersion) {
            mutableStateOf(AladhanPrayerTimesClient.isAutoSyncEnabled(context))
        }
        val activeTz = remember(schedule.timeZoneId) { TimeZone.getTimeZone(schedule.timeZoneId) }
        val activeTzBadge = remember(activeTz, appLanguage, useArabicDigits) {
            formatNumerals(
                PrayerTimesEngine.formatTimeZoneOffsetBadge(activeTz, language = appLanguage),
                useArabicDigits
            )
        }
        val activeCityLabel = remember(settings.city, appLanguage) {
            PrayerTimesEngine.localizeCityName(settings.city, appLanguage)
        }
        val activeSchool = AsrSchool.fromId(settings.asrSchool)
        val hasAnyManualOffset = manualOffsets.values.any { it != 0 }

        ModalBottomSheet(
            onDismissRequest = { showMethodSheet = false },
            containerColor = glass.glassFillStrong
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    appLanguage.pick(
                        "دقة المواقيت وطريقة الحساب",
                        "Prayer Precision & Calculation Method",
                        "Namoz vaqtlari aniqligi va hisoblash usuli"
                    ),
                    style = MaterialTheme.typography.headlineMedium
                )

                LiquidGlassCard(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                    contentPadding = 12.dp
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = if (isArabicUi) {
                                    "$activeCityLabel • $activeTzBadge"
                                } else {
                                    "$activeCityLabel • ${activeTz.id} ($activeTzBadge)"
                                },
                                style = MaterialTheme.typography.titleSmall.withTabularNums(),
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (schedule.isOnlineVerified) {
                                    appLanguage.pick(
                                        "موثّقة فلكياً عبر الخادم (دقة ثانية)",
                                        "Astronomically verified online",
                                        "Server orqali astronomik tasdiqlangan"
                                    )
                                } else {
                                    appLanguage.pick(
                                        "محسوبة فلكياً محلياً بدقة عالية (ثنائية المراحل)",
                                        "High-precision local 2-pass astronomical engine",
                                        "Yuqori aniqlikdagi mahalliy astronomik hisob"
                                    )
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = if (schedule.isOnlineVerified) LuminousMintEmerald else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        OutlinedButton(
                            onClick = { viewModel.syncOnlinePrayerTimes(settings, force = true) },
                            enabled = !isSyncingPrayerTimes,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("method_sheet_sync_online_button")
                        ) {
                            if (isSyncingPrayerTimes) {
                                CircularProgressIndicator(modifier = Modifier.size(14.dp), strokeWidth = 2.dp)
                            } else {
                                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                            }
                            Spacer(Modifier.width(4.dp))
                            Text(appLanguage.pick("مزامنة", "Sync", "Yangilash"))
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = appLanguage.pick(
                                "المطابقة التلقائية مع التقويم الرسمي عبر الإنترنت",
                                "Auto-verify with official online timetables",
                                "Rasmiy jadval bilan avtomatik solishtirish"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.weight(1f)
                        )
                        Switch(
                            checked = autoSyncAladhan,
                            onCheckedChange = { enabled ->
                                autoSyncAladhan = enabled
                                AladhanPrayerTimesClient.setAutoSyncEnabled(context, enabled)
                                if (enabled) {
                                    viewModel.syncOnlinePrayerTimes(settings, force = true)
                                }
                            },
                            modifier = Modifier.testTag("method_sheet_auto_verify_switch")
                        )
                    }
                }

                Text(
                    appLanguage.pick("مذهب وقت صلاة العصر", "Asr Jurisprudence School", "Asr vaqti mazhabi"),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                AsrSchool.entries.forEach { school ->
                    val selected = activeSchool == school
                    LiquidGlassCard(
                        onClick = {
                            viewModel.updateSettings(mapOf("asrSchool" to school.id))
                            viewModel.syncOnlinePrayerTimes(settings.copy(asrSchool = school.id), force = true)
                        },
                        containerColor = if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f) else glass.glassFill,
                        contentPadding = 12.dp,
                        modifier = Modifier.testTag("asr_school_${school.id.lowercase()}")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = school.labelFor(appLanguage),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                                modifier = Modifier.weight(1f)
                            )
                            Checkbox(
                                checked = selected,
                                onCheckedChange = {
                                    viewModel.updateSettings(mapOf("asrSchool" to school.id))
                                    viewModel.syncOnlinePrayerTimes(settings.copy(asrSchool = school.id), force = true)
                                }
                            )
                        }
                    }
                }

                HorizontalDivider(color = glass.glassBorder)
                Text(
                    appLanguage.pick("جهة وهيئة الحساب", "Calculation Authority", "Hisoblash tashkiloti"),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                CalculationMethod.entries.forEach { method ->
                    val selected = settings.calculationMethod == method.id
                    LiquidGlassCard(
                        onClick = {
                            viewModel.updateSettings(mapOf("calculationMethod" to method.id))
                            viewModel.syncOnlinePrayerTimes(settings.copy(calculationMethod = method.id), force = true)
                        },
                        containerColor = if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f) else glass.glassFill,
                        contentPadding = 12.dp,
                        modifier = Modifier.testTag("calc_method_${method.id.lowercase()}")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(method.localizedName(appLanguage), style = MaterialTheme.typography.titleMedium)
                                val anglesLine = appLanguage.pick(
                                    "الفجر ${method.fajrAngle}° • العشاء ${method.ishaIntervalMin?.let { "$it د" } ?: "${method.ishaAngle}°"}",
                                    "Fajr ${method.fajrAngle}° • Isha ${method.ishaIntervalMin?.let { "$it min" } ?: "${method.ishaAngle}°"}",
                                    "Bomdod ${method.fajrAngle}° • Xufton ${method.ishaIntervalMin?.let { "$it daq" } ?: "${method.ishaAngle}°"}"
                                )
                                Text(
                                    formatNumerals(anglesLine, useArabicDigits),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Checkbox(
                                checked = selected,
                                onCheckedChange = {
                                    viewModel.updateSettings(mapOf("calculationMethod" to method.id))
                                    viewModel.syncOnlinePrayerTimes(settings.copy(calculationMethod = method.id), force = true)
                                }
                            )
                        }
                    }
                }
                HorizontalDivider(color = glass.glassBorder)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        appLanguage.pick("تعديل الدقائق يدوياً (اختياري)", "Manual Minute Adjustments", "Daqiqalarni qo'lda moslash"),
                        style = MaterialTheme.typography.titleMedium
                    )
                    if (hasAnyManualOffset) {
                        TextButton(
                            onClick = { viewModel.resetPrayerOffsets() },
                            modifier = Modifier.testTag("reset_manual_offsets_button")
                        ) {
                            Text(appLanguage.pick("إعادة ضبط (٠)", "Reset (0)", "Tiklash (0)"))
                        }
                    }
                }
                listOf(
                    "fajr" to schedule.fajr.nameFor(appLanguage),
                    "dhuhr" to schedule.dhuhr.nameFor(appLanguage),
                    "asr" to schedule.asr.nameFor(appLanguage),
                    "maghrib" to schedule.maghrib.nameFor(appLanguage),
                    "isha" to schedule.isha.nameFor(appLanguage)
                ).forEach { (key, label) ->
                    val offset = manualOffsets[key] ?: 0
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(label, style = MaterialTheme.typography.bodyLarge)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = { viewModel.adjustPrayerOffset(key, -1) }) {
                                Icon(Icons.Rounded.Remove, appLanguage.pick("إنقاص دقيقة", "Minus 1 min", "1 daqiqa ayirish"))
                            }
                            val unitLabel = appLanguage.pick("د", "min", "daq")
                            Text(
                                formatNumerals("${if (offset > 0) "+" else ""}$offset $unitLabel", useArabicDigits),
                                style = MaterialTheme.typography.titleMedium.withTabularNums()
                            )
                            IconButton(onClick = { viewModel.adjustPrayerOffset(key, 1) }) {
                                Icon(Icons.Rounded.Add, appLanguage.pick("زيادة دقيقة", "Plus 1 min", "1 daqiqa qo'shish"))
                            }
                        }
                    }
                }
                Button(onClick = { showMethodSheet = false }, modifier = Modifier.fillMaxWidth()) {
                    Text(appLanguage.pick("تم", "Done", "Tayyor"))
                }
            }
        }
    }

    if (showGuidesSheet) {
        ModalBottomSheet(
            onDismissRequest = { showGuidesSheet = false },
            containerColor = glass.glassFillStrong
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    appLanguage.pick("أدلة الصلوات والسنن", "Salah & Special Prayer Guides", "Namoz va sunnatlar qo'llanmasi"),
                    style = MaterialTheme.typography.headlineMedium
                )
                IslamicLibraryData.prayerGuides.forEach { guide ->
                    LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
                        Text(guide.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(guide.subtitle, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                        guide.steps.forEach { step ->
                            Text(step, style = MaterialTheme.typography.bodyMedium)
                        }
                        Text(
                            appLanguage.pick("المصدر: ${guide.reference}", "Source: ${guide.reference}", "Manba: ${guide.reference}"),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }

    if (showRakahCounterSheet) {
        var rakahCount by remember { mutableIntStateOf(0) }
        var sujudCount by remember { mutableIntStateOf(0) }
        var focusRunning by remember { mutableStateOf(false) }
        var focusSeconds by remember { mutableIntStateOf(600) }
        LaunchedEffect(focusRunning) {
            while (focusRunning && focusSeconds > 0) {
                delay(1000L)
                focusSeconds--
            }
            if (focusSeconds == 0) focusRunning = false
        }
        ModalBottomSheet(
            onDismissRequest = { showRakahCounterSheet = false },
            containerColor = glass.glassFillStrong
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    appLanguage.pick("عدّاد الركعات ومؤقت الخشوع", "Rak'ah Counter & Worship Focus", "Rakat sanagich va xushu' taymeri"),
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    appLanguage.pick(
                        "اضغط بعد كل سجدة أو ركعة لتفادي السهو في الصلاة.",
                        "Tap each Sujud or Rak'ah to prevent forgetfulness while praying.",
                        "Namozda adashmaslik uchun har sajda yoki rakatdan so'ng bosing."
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(horizontalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.fillMaxWidth()) {
                    LiquidGlassCard(modifier = Modifier.weight(1f), contentPadding = 14.dp) {
                        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(appLanguage.pick("الركعات", "Rak'ah", "Rakat"), style = MaterialTheme.typography.labelLarge)
                            Text(formatNumerals("$rakahCount / 4", useArabicDigits), style = MaterialTheme.typography.displayMedium.withTabularNums())
                            Button(onClick = { rakahCount = (rakahCount + 1) % 5 }) {
                                Text(appLanguage.pick("+١ ركعة", "+1 Rak'ah", "+1 Rakat"))
                            }
                        }
                    }
                    LiquidGlassCard(modifier = Modifier.weight(1f), contentPadding = 14.dp) {
                        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(appLanguage.pick("السجود", "Sujud", "Sajda"), style = MaterialTheme.typography.labelLarge)
                            Text(formatNumerals("$sujudCount / 2", useArabicDigits), style = MaterialTheme.typography.displayMedium.withTabularNums())
                            Button(onClick = {
                                if (sujudCount == 1) {
                                    sujudCount = 0
                                    rakahCount = (rakahCount + 1) % 5
                                } else {
                                    sujudCount = 1
                                }
                            }) {
                                Text(appLanguage.pick("تسجيل سجدة", "Log Sujud", "Sajdani belgilash"))
                            }
                        }
                    }
                }
                HorizontalDivider(color = glass.glassBorder)
                Text(
                    "${appLanguage.pick("مؤقت الخشوع", "Quiet Focus", "Xushu' taymeri")}: ${formatNumerals("${focusSeconds / 60}:${String.format("%02d", focusSeconds % 60)}", useArabicDigits)}",
                    style = MaterialTheme.typography.titleMedium.withTabularNums()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(onClick = { focusRunning = !focusRunning }) {
                        Text(
                            if (focusRunning) appLanguage.pick("إيقاف", "Pause Timer", "To'xtatish")
                            else appLanguage.pick("بدء ١٠ دقائق", "Start 10-Min Focus", "10 daqiqa boshlash")
                        )
                    }
                    OutlinedButton(onClick = { focusRunning = false; focusSeconds = 600; rakahCount = 0; sujudCount = 0 }) {
                        Text(appLanguage.pick("إعادة", "Reset", "Qayta boshlash"))
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroTimePill(
    label: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null,
    highlight: Boolean = false,
    modifier: Modifier = Modifier
) {
    Surface(
        color = Color.White.copy(alpha = if (highlight) 0.18f else 0.11f),
        border = BorderStroke(1.dp, Color(0xFFF6D98E).copy(alpha = if (highlight) 0.55f else 0.22f)),
        shape = MihrabCartoucheShape(10.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 7.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                if (icon != null) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = if (highlight) Color(0xFFF6D98E) else Color.White.copy(alpha = 0.85f),
                        modifier = Modifier.size(13.dp)
                    )
                }
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (highlight) Color(0xFFF6D98E) else Color.White.copy(alpha = 0.78f),
                    maxLines = 1
                )
            }
            Text(
                text = value,
                style = MaterialTheme.typography.labelLarge.withTabularNums(),
                fontWeight = FontWeight.Bold,
                color = if (highlight) Color(0xFFF6D98E) else Color.White,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun MiniCircularRing(
    progress: Float,
    ringColor: Color,
    centerLabel: String
) {
    val trackCol = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
    Box(modifier = Modifier.size(48.dp), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = 5.dp.toPx()
            drawArc(color = trackCol, startAngle = 0f, sweepAngle = 360f, useCenter = false, style = Stroke(width = w))
            drawArc(
                color = ringColor,
                startAngle = -90f,
                sweepAngle = 360f * progress.coerceIn(0f, 1f),
                useCenter = false,
                style = Stroke(width = w, cap = StrokeCap.Round)
            )
        }
        Text(
            text = centerLabel,
            style = MaterialTheme.typography.labelSmall.withTabularNums(),
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun AdhanWaveformIndicator(color: Color) {
    val transition = rememberInfiniteTransition(label = "adhanWave")
    val barHeights = listOf(0, 150, 300, 100).map { delayMs ->
        transition.animateFloat(
            initialValue = 0.35f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(460, delayMillis = delayMs, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "bar$delayMs"
        ).value
    }
    Row(
        horizontalArrangement = Arrangement.spacedBy(2.5.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.height(18.dp)
    ) {
        barHeights.forEach { frac ->
            Box(
                modifier = Modifier
                    .width(3.dp)
                    .height((16 * frac).dp)
                    .clip(CircleShape)
                    .background(color)
            )
        }
    }
}

@Composable
private fun PrayerRowItem(
    entry: PrayerTimeEntry,
    isCompleted: Boolean,
    isNext: Boolean,
    isEntered: Boolean,
    minutesUntil: Int,
    alertMode: AdhanAlertMode,
    appLanguage: AppLanguage,
    useArabicDigits: Boolean,
    onToggle: () -> Unit,
    onOpenAdhan: () -> Unit
) {
    val glass = LocalLiquidGlassPalette.current
    val isArabicUi = appLanguage.isArabicUi
    val canCheck = isEntered || isCompleted
    val remainingFormatted = remember(minutesUntil, appLanguage, useArabicDigits) {
        val h = minutesUntil / 60
        val m = minutesUntil % 60
        val text = if (h > 0) {
            appLanguage.pick("متبقي $h س $m د", "in ${h}h ${m}m", "${h}s ${m}d qoldi")
        } else {
            appLanguage.pick("متبقي $m د", "in ${m}m", "${m}d qoldi")
        }
        formatNumerals(text, useArabicDigits)
    }
    val prayerSkyTint = when (entry.key.lowercase()) {
        "fajr" -> Color(0xFF5C6BC0)
        "dhuhr" -> Color(0xFFD99B26)
        "asr" -> Color(0xFFB57C2E)
        "maghrib" -> Color(0xFFD15B3E)
        else -> Color(0xFF168A73)
    }
    Surface(
        onClick = onToggle,
        color = when {
            isNext -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.58f)
            !canCheck -> glass.glassSubtleFill.copy(alpha = 0.55f)
            else -> glass.glassSubtleFill
        },
        border = BorderStroke(
            width = if (isNext) 1.5.dp else 1.dp,
            color = if (isNext) MaterialTheme.colorScheme.primary.copy(alpha = 0.65f) else glass.glassBorder.copy(alpha = 0.65f)
        ),
        shape = MihrabChamferShape(13.dp),
        modifier = Modifier
            .fillMaxWidth()
            .alpha(if (canCheck) 1f else 0.72f)
            .testTag("prayer_row_${entry.key}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 11.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Icon(
                    imageVector = when {
                        isCompleted -> MihrabIcons.DhikrCheckSeal
                        !isEntered -> MihrabIcons.RakahClock
                        else -> Icons.Rounded.RadioButtonUnchecked
                    },
                    contentDescription = when {
                        isCompleted -> "${entry.nameEn} completed"
                        !isEntered -> "${entry.nameEn} not yet entered"
                        else -> "Mark ${entry.nameEn}"
                    },
                    tint = when {
                        isCompleted -> MaterialTheme.colorScheme.primary
                        !isEntered -> glass.accentGold
                        else -> MaterialTheme.colorScheme.outline
                    },
                    modifier = Modifier.size(21.dp)
                )
                Spacer(Modifier.width(9.dp))
                IconMedallion(
                    icon = MihrabIcons.iconForPrayer(entry.key),
                    tint = if (isNext) MaterialTheme.colorScheme.primary else prayerSkyTint,
                    size = 34.dp,
                    iconSize = 18.dp
                )
                Spacer(Modifier.width(9.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = entry.nameFor(appLanguage),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = if (isNext) FontWeight.Bold else FontWeight.SemiBold
                        )
                        if (!isArabicUi) {
                            Spacer(Modifier.width(8.dp))
                            Text(entry.nameAr, fontFamily = AmiriFontFamily, fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                    if (!isEntered && !isCompleted) {
                        Text(
                            text = appLanguage.pick(
                                "لم يدخل وقتها بعد • $remainingFormatted",
                                "Not entered yet • $remainingFormatted",
                                "Vaqti hali kirmadi • $remainingFormatted"
                            ),
                            style = MaterialTheme.typography.labelSmall.withTabularNums(),
                            color = glass.accentGold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    } else {
                        Text(
                            entry.sunnahInfoFor(appLanguage),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                IconButton(onClick = onOpenAdhan, modifier = Modifier.size(32.dp)) {
                    Icon(
                        imageVector = MihrabIcons.iconForAdhanMode(alertMode),
                        contentDescription = alertMode.labelFor(appLanguage),
                        tint = if (alertMode == AdhanAlertMode.SILENT) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Text(
                    text = formatPrayerTimeForUi(entry.formattedTime, appLanguage, useArabicDigits),
                    style = MaterialTheme.typography.titleMedium.withTabularNums(),
                    fontWeight = FontWeight.Bold,
                    color = if (isNext) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
private fun LiveHeroCountdownRing(
    nextPrayerTimeMinutes: Int,
    prevPrayerTimeMinutes: Int,
    timeZoneId: String,
    appLanguage: AppLanguage,
    useArabicDigits: Boolean
) {
    var nowSeconds by remember(timeZoneId) {
        mutableIntStateOf(
            Calendar.getInstance(TimeZone.getTimeZone(timeZoneId)).let {
                it.get(Calendar.HOUR_OF_DAY) * 3600 +
                    it.get(Calendar.MINUTE) * 60 +
                    it.get(Calendar.SECOND)
            }
        )
    }
    LaunchedEffect(timeZoneId) {
        val activeTz = TimeZone.getTimeZone(timeZoneId)
        while (true) {
            delay(1000L)
            val cal = Calendar.getInstance(activeTz)
            nowSeconds = cal.get(Calendar.HOUR_OF_DAY) * 3600 +
                cal.get(Calendar.MINUTE) * 60 +
                cal.get(Calendar.SECOND)
        }
    }

    val secondsRemaining = if (nextPrayerTimeMinutes * 60 > nowSeconds) {
        nextPrayerTimeMinutes * 60 - nowSeconds
    } else {
        (24 * 3600 - nowSeconds) + nextPrayerTimeMinutes * 60
    }
    val totalWindowSeconds = remember(nextPrayerTimeMinutes, prevPrayerTimeMinutes) {
        val diff = nextPrayerTimeMinutes * 60 - prevPrayerTimeMinutes * 60
        if (diff > 0) diff else (24 * 3600 + diff)
    }.coerceAtLeast(60)
    val countdownProgress = (1f - (secondsRemaining.toFloat() / totalWindowSeconds.toFloat())).coerceIn(0.05f, 1f)
    val countdownStr = String.format(
        "%02d:%02d:%02d",
        secondsRemaining / 3600,
        (secondsRemaining % 3600) / 60,
        secondsRemaining % 60
    )

    Box(
        modifier = Modifier.size(110.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(4.dp)) {
            val strokeW = 7.dp.toPx()
            drawArc(
                color = Color.White.copy(alpha = 0.16f),
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = strokeW)
            )
            drawArc(
                brush = Brush.sweepGradient(
                    colors = listOf(Color(0xFFF6D98E), LuminousMintEmerald, Color(0xFFF6D98E))
                ),
                startAngle = -90f,
                sweepAngle = 360f * countdownProgress,
                useCenter = false,
                style = Stroke(width = strokeW, cap = StrokeCap.Round)
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = formatNumerals(countdownStr, useArabicDigits),
                style = MaterialTheme.typography.titleMedium.withTabularNums(),
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = appLanguage.pick("المتبقي", "Remaining", "Qoldi"),
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFF6D98E)
            )
        }
    }
}

