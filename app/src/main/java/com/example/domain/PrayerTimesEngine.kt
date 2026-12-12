package com.example.domain

import com.example.core.i18n.AppLanguage
import java.util.Calendar
import java.util.TimeZone
import kotlin.math.abs
import kotlin.math.acos
import kotlin.math.asin
import kotlin.math.atan
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.tan

enum class AsrSchool(
    val id: String,
    val shadowFactor: Double,
    val aladhanSchool: Int,
    val labelAr: String,
    val labelEn: String,
    val labelUz: String
) {
    STANDARD(
        id = "STANDARD",
        shadowFactor = 1.0,
        aladhanSchool = 0,
        labelAr = "الجمهور (الشافعي والمالكي والحنبلي — ظلّ واحد)",
        labelEn = "Standard (Shafi'i, Maliki, Hanbali — 1x)",
        labelUz = "Standart (Shofeiy, Molikiy, Hanbaliy)"
    ),
    HANAFI(
        id = "HANAFI",
        shadowFactor = 2.0,
        aladhanSchool = 1,
        labelAr = "الحنفي (ظلّان)",
        labelEn = "Hanafi (2x shadow)",
        labelUz = "Hanafiy (2 baravar soya)"
    );

    fun labelFor(language: AppLanguage): String = language.pick(labelAr, labelEn, labelUz)

    companion object {
        fun fromId(id: String?): AsrSchool =
            entries.firstOrNull { it.id == id } ?: STANDARD
    }
}

enum class CalculationMethod(
    val id: String,
    val displayName: String,
    val displayNameAr: String,
    val displayNameUz: String,
    val fajrAngle: Double,
    val ishaAngle: Double,
    val ishaIntervalMin: Int? = null,
    val aladhanMethodId: Int = 3,
    val methodOffsetsMin: Map<String, Int> = emptyMap()
) {
    MWL(
        id = "MWL",
        displayName = "Muslim World League",
        displayNameAr = "رابطة العالم الإسلامي",
        displayNameUz = "Musulmonlar Jahon Ligasi",
        fajrAngle = 18.0,
        ishaAngle = 17.0,
        aladhanMethodId = 3
    ),
    UMM_AL_QURA(
        id = "UMM_AL_QURA",
        displayName = "Umm al-Qura (Makkah)",
        displayNameAr = "تقويم أم القرى (مكة والسعودية)",
        displayNameUz = "Umm al-Qura (Makka)",
        fajrAngle = 18.5,
        ishaAngle = 0.0,
        ishaIntervalMin = 90,
        aladhanMethodId = 4
    ),
    EGYPTIAN(
        id = "EGYPTIAN",
        displayName = "Egyptian General Authority (Syria / Egypt)",
        displayNameAr = "الهيئة المصرية العامة (مصر والشام والعراق)",
        displayNameUz = "Misr Bosh Boshqarmasi",
        fajrAngle = 19.5,
        ishaAngle = 17.5,
        aladhanMethodId = 5
    ),
    DIYANET(
        id = "DIYANET",
        displayName = "Diyanet (Türkiye & Central Asia)",
        displayNameAr = "رئاسة الشؤون الدينية (تركيا وآسيا الوسطى)",
        displayNameUz = "Diyanet (Turkiya va O'rta Osiyo)",
        fajrAngle = 18.0,
        ishaAngle = 17.0,
        aladhanMethodId = 13,
        methodOffsetsMin = mapOf("sunrise" to -7, "dhuhr" to 5, "asr" to 4, "maghrib" to 7)
    ),
    UAE(
        id = "UAE",
        displayName = "Dubai / UAE Official",
        displayNameAr = "دائرة الشؤون الإسلامية (الإمارات ودبي)",
        displayNameUz = "BAA / Dubay rasmiy usuli",
        fajrAngle = 18.2,
        ishaAngle = 18.2,
        aladhanMethodId = 16,
        methodOffsetsMin = mapOf("dhuhr" to 2, "maghrib" to 2)
    ),
    KUWAIT(
        id = "KUWAIT",
        displayName = "Kuwait Awqaf Ministry",
        displayNameAr = "وزارة الأوقاف الكويتية",
        displayNameUz = "Quvayt Vaqf vazirligi",
        fajrAngle = 18.0,
        ishaAngle = 17.5,
        aladhanMethodId = 9
    ),
    QATAR(
        id = "QATAR",
        displayName = "Qatar Calendar House",
        displayNameAr = "دار التقويم القطري",
        displayNameUz = "Qatar rasmiy taqvimi",
        fajrAngle = 18.0,
        ishaAngle = 0.0,
        ishaIntervalMin = 90,
        aladhanMethodId = 10
    ),
    GULF(
        id = "GULF",
        displayName = "Gulf Region",
        displayNameAr = "دول الخليج العربي",
        displayNameUz = "Ko'rfaz mintaqasi",
        fajrAngle = 19.5,
        ishaAngle = 0.0,
        ishaIntervalMin = 90,
        aladhanMethodId = 8
    ),
    KARACHI(
        id = "KARACHI",
        displayName = "Univ. of Islamic Sciences, Karachi",
        displayNameAr = "جامعة العلوم الإسلامية (كراتشي / آسيا)",
        displayNameUz = "Karachi Islom Universiteti",
        fajrAngle = 18.0,
        ishaAngle = 18.0,
        aladhanMethodId = 1
    ),
    ISNA(
        id = "ISNA",
        displayName = "ISNA (North America)",
        displayNameAr = "الجمعية الإسلامية بأمريكا الشمالية (ISNA)",
        displayNameUz = "ISNA (Shimoliy Amerika)",
        fajrAngle = 15.0,
        ishaAngle = 15.0,
        aladhanMethodId = 2
    ),
    SINGAPORE(
        id = "SINGAPORE",
        displayName = "MUIS (Singapore, Malaysia, Indonesia)",
        displayNameAr = "سنغافورة وماليزيا وإندونيسيا",
        displayNameUz = "Singapur, Malayziya, Indoneziya",
        fajrAngle = 20.0,
        ishaAngle = 18.0,
        aladhanMethodId = 11
    ),
    MOONSIGHTING(
        id = "MOONSIGHTING",
        displayName = "Moonsighting Committee Worldwide",
        displayNameAr = "لجنة تحري الهلال العالمية",
        displayNameUz = "Moonsighting qo'mitasi",
        fajrAngle = 18.0,
        ishaAngle = 18.0,
        aladhanMethodId = 15
    );

    fun localizedName(language: AppLanguage): String =
        language.pick(displayNameAr, displayName, displayNameUz)

    companion object {
        fun fromId(id: String?): CalculationMethod =
            entries.firstOrNull { it.id == id } ?: MWL
    }
}

data class CityPreset(
    val name: String,
    val country: String,
    val latitude: Double,
    val longitude: Double,
    val defaultMethod: CalculationMethod,
    val timeZoneId: String,
    val defaultAsrSchool: AsrSchool = AsrSchool.STANDARD,
    val nameAr: String = name
) {
    fun localizedName(language: AppLanguage): String =
        if (language.isArabicUi) nameAr else name
}

data class RegionPrayerDefaults(
    val method: CalculationMethod,
    val asrSchool: AsrSchool,
    val fallbackTimeZoneId: String? = null
)

data class VerifiedPrayerTimings(
    val dateKey: String,
    val imsakMin: Int,
    val fajrMin: Int,
    val sunriseMin: Int,
    val dhuhrMin: Int,
    val asrMin: Int,
    val maghribMin: Int,
    val ishaMin: Int,
    val timeZoneId: String
)

data class PrayerTimeEntry(
    val key: String,
    val nameEn: String,
    val nameAr: String,
    val nameUz: String,
    val timeMinutes: Int, // minutes from midnight [0..1439]
    val formattedTime: String,
    val sunnahInfo: String,
    val sunnahInfoAr: String,
    val sunnahInfoUz: String
) {
    fun nameFor(language: AppLanguage): String = language.pick(nameAr, nameEn, nameUz)
    fun sunnahInfoFor(language: AppLanguage): String = language.pick(sunnahInfoAr, sunnahInfo, sunnahInfoUz)
}

data class DailyPrayerSchedule(
    val imsak: PrayerTimeEntry,
    val fajr: PrayerTimeEntry,
    val sunrise: PrayerTimeEntry,
    val dhuhr: PrayerTimeEntry,
    val asr: PrayerTimeEntry,
    val maghrib: PrayerTimeEntry,
    val isha: PrayerTimeEntry,
    val nightMidnight: String,
    val lastThirdQiyam: String,
    val qiblaBearingDegrees: Double,
    val distanceToKaabaKm: Int,
    val nightMidnightMinutes: Int = 0,
    val lastThirdQiyamMinutes: Int = 0,
    val timeZoneId: String = TimeZone.getDefault().id,
    val isOnlineVerified: Boolean = false
)

data class MosquePlace(
    val name: String,
    val distanceLabel: String,
    val iqamahFajr: String,
    val iqamahDhuhr: String,
    val iqamahAsr: String,
    val iqamahMaghrib: String,
    val iqamahIsha: String,
    val jummahKhutbah: String,
    val facilities: List<String>,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val isRealOsmData: Boolean = false,
    val address: String = ""
)

object PrayerTimesEngine {

    private const val KAABA_LAT = 21.422487
    private const val KAABA_LNG = 39.826206

    val cityPresets: List<CityPreset> = listOf(
        CityPreset("Makkah", "Saudi Arabia", 21.4225, 39.8262, CalculationMethod.UMM_AL_QURA, "Asia/Riyadh", nameAr = "مكة المكرمة"),
        CityPreset("Madinah", "Saudi Arabia", 24.4672, 39.6112, CalculationMethod.UMM_AL_QURA, "Asia/Riyadh", nameAr = "المدينة المنورة"),
        CityPreset("Riyadh", "Saudi Arabia", 24.7136, 46.6753, CalculationMethod.UMM_AL_QURA, "Asia/Riyadh", nameAr = "الرياض"),
        CityPreset("Damascus", "Syria", 33.5138, 36.2765, CalculationMethod.EGYPTIAN, "Asia/Damascus", nameAr = "دمشق"),
        CityPreset("Aleppo", "Syria", 36.2021, 37.1343, CalculationMethod.EGYPTIAN, "Asia/Damascus", nameAr = "حلب"),
        CityPreset("Amman", "Jordan", 31.9539, 35.9106, CalculationMethod.MWL, "Asia/Amman", nameAr = "عمّان"),
        CityPreset("Baghdad", "Iraq", 33.3152, 44.3661, CalculationMethod.EGYPTIAN, "Asia/Baghdad", nameAr = "بغداد"),
        CityPreset("Cairo", "Egypt", 30.0444, 31.2357, CalculationMethod.EGYPTIAN, "Africa/Cairo", nameAr = "القاهرة"),
        CityPreset("Dubai", "UAE", 25.2048, 55.2708, CalculationMethod.UAE, "Asia/Dubai", nameAr = "دبي"),
        CityPreset("Doha", "Qatar", 25.2854, 51.5310, CalculationMethod.QATAR, "Asia/Qatar", nameAr = "الدوحة"),
        CityPreset("Kuwait City", "Kuwait", 29.3759, 47.9774, CalculationMethod.KUWAIT, "Asia/Kuwait", nameAr = "الكويت"),
        CityPreset("Tashkent", "Uzbekistan", 41.2995, 69.2401, CalculationMethod.KARACHI, "Asia/Tashkent", AsrSchool.HANAFI, nameAr = "طشقند"),
        CityPreset("Samarkand", "Uzbekistan", 39.6542, 66.9597, CalculationMethod.KARACHI, "Asia/Samarkand", AsrSchool.HANAFI, nameAr = "سمرقند"),
        CityPreset("Istanbul", "Türkiye", 41.0082, 28.9784, CalculationMethod.DIYANET, "Europe/Istanbul", nameAr = "إسطنبول"),
        CityPreset("Ankara", "Türkiye", 39.9334, 32.8597, CalculationMethod.DIYANET, "Europe/Istanbul", nameAr = "أنقرة"),
        CityPreset("Karachi", "Pakistan", 24.8607, 67.0011, CalculationMethod.KARACHI, "Asia/Karachi", AsrSchool.HANAFI, nameAr = "كراتشي"),
        CityPreset("Jakarta", "Indonesia", -6.2088, 106.8456, CalculationMethod.SINGAPORE, "Asia/Jakarta", nameAr = "جاكرتا"),
        CityPreset("Kuala Lumpur", "Malaysia", 3.1390, 101.6869, CalculationMethod.SINGAPORE, "Asia/Kuala_Lumpur", nameAr = "كوالالمبور"),
        CityPreset("London", "United Kingdom", 51.5074, -0.1278, CalculationMethod.MWL, "Europe/London", nameAr = "لندن"),
        CityPreset("Berlin", "Germany", 52.5200, 13.4050, CalculationMethod.MWL, "Europe/Berlin", nameAr = "برلين"),
        CityPreset("Paris", "France", 48.8566, 2.3522, CalculationMethod.MWL, "Europe/Paris", nameAr = "باريس"),
        CityPreset("New York", "United States", 40.7128, -74.0060, CalculationMethod.ISNA, "America/New_York", nameAr = "نيويورك"),
        CityPreset("Los Angeles", "United States", 34.0522, -118.2437, CalculationMethod.ISNA, "America/Los_Angeles", nameAr = "لوس أنجلوس"),
        CityPreset("Toronto", "Canada", 43.6532, -79.3832, CalculationMethod.ISNA, "America/Toronto", nameAr = "تورونتو")
    )

    fun localizeCityName(city: String, language: AppLanguage): String {
        val clean = city.trim()
        if (!language.isArabicUi) return clean
        val preset = cityPresets.firstOrNull { it.name.equals(clean, ignoreCase = true) }
        return preset?.nameAr ?: clean
    }

    fun suggestRegionDefaults(countryCode: String): RegionPrayerDefaults {
        return when (countryCode.trim().uppercase()) {
            "SA", "YE", "OM" -> RegionPrayerDefaults(CalculationMethod.UMM_AL_QURA, AsrSchool.STANDARD, "Asia/Riyadh")
            "BH" -> RegionPrayerDefaults(CalculationMethod.UMM_AL_QURA, AsrSchool.STANDARD, "Asia/Bahrain")
            "AE" -> RegionPrayerDefaults(CalculationMethod.UAE, AsrSchool.STANDARD, "Asia/Dubai")
            "KW" -> RegionPrayerDefaults(CalculationMethod.KUWAIT, AsrSchool.STANDARD, "Asia/Kuwait")
            "QA" -> RegionPrayerDefaults(CalculationMethod.QATAR, AsrSchool.STANDARD, "Asia/Qatar")
            "SY" -> RegionPrayerDefaults(CalculationMethod.EGYPTIAN, AsrSchool.STANDARD, "Asia/Damascus")
            "EG" -> RegionPrayerDefaults(CalculationMethod.EGYPTIAN, AsrSchool.STANDARD, "Africa/Cairo")
            "LB" -> RegionPrayerDefaults(CalculationMethod.EGYPTIAN, AsrSchool.STANDARD, "Asia/Beirut")
            "JO" -> RegionPrayerDefaults(CalculationMethod.MWL, AsrSchool.STANDARD, "Asia/Amman")
            "PS" -> RegionPrayerDefaults(CalculationMethod.EGYPTIAN, AsrSchool.STANDARD, "Asia/Hebron")
            "IQ" -> RegionPrayerDefaults(CalculationMethod.EGYPTIAN, AsrSchool.STANDARD, "Asia/Baghdad")
            "SD" -> RegionPrayerDefaults(CalculationMethod.EGYPTIAN, AsrSchool.STANDARD, "Africa/Khartoum")
            "LY" -> RegionPrayerDefaults(CalculationMethod.EGYPTIAN, AsrSchool.STANDARD, "Africa/Tripoli")
            "TR" -> RegionPrayerDefaults(CalculationMethod.DIYANET, AsrSchool.STANDARD, "Europe/Istanbul")
            "UZ" -> RegionPrayerDefaults(CalculationMethod.KARACHI, AsrSchool.HANAFI, "Asia/Tashkent")
            "KZ" -> RegionPrayerDefaults(CalculationMethod.KARACHI, AsrSchool.HANAFI, "Asia/Almaty")
            "KG" -> RegionPrayerDefaults(CalculationMethod.KARACHI, AsrSchool.HANAFI, "Asia/Bishkek")
            "TJ" -> RegionPrayerDefaults(CalculationMethod.KARACHI, AsrSchool.HANAFI, "Asia/Dushanbe")
            "TM" -> RegionPrayerDefaults(CalculationMethod.KARACHI, AsrSchool.HANAFI, "Asia/Ashgabat")
            "PK" -> RegionPrayerDefaults(CalculationMethod.KARACHI, AsrSchool.HANAFI, "Asia/Karachi")
            "IN" -> RegionPrayerDefaults(CalculationMethod.KARACHI, AsrSchool.HANAFI, "Asia/Kolkata")
            "BD" -> RegionPrayerDefaults(CalculationMethod.KARACHI, AsrSchool.HANAFI, "Asia/Dhaka")
            "AF" -> RegionPrayerDefaults(CalculationMethod.KARACHI, AsrSchool.HANAFI, "Asia/Kabul")
            "MY" -> RegionPrayerDefaults(CalculationMethod.SINGAPORE, AsrSchool.STANDARD, "Asia/Kuala_Lumpur")
            "SG" -> RegionPrayerDefaults(CalculationMethod.SINGAPORE, AsrSchool.STANDARD, "Asia/Singapore")
            "ID" -> RegionPrayerDefaults(CalculationMethod.SINGAPORE, AsrSchool.STANDARD, "Asia/Jakarta")
            "US", "CA" -> RegionPrayerDefaults(CalculationMethod.ISNA, AsrSchool.STANDARD, null)
            "GB" -> RegionPrayerDefaults(CalculationMethod.MWL, AsrSchool.STANDARD, "Europe/London")
            "DE" -> RegionPrayerDefaults(CalculationMethod.MWL, AsrSchool.STANDARD, "Europe/Berlin")
            "FR" -> RegionPrayerDefaults(CalculationMethod.MWL, AsrSchool.STANDARD, "Europe/Paris")
            else -> RegionPrayerDefaults(CalculationMethod.MWL, AsrSchool.STANDARD, null)
        }
    }

    fun resolveTimeZone(
        prayerTimeZoneId: String = "",
        city: String = "",
        latitude: Double = 21.4225,
        longitude: Double = 39.8262
    ): TimeZone {
        val cleanId = prayerTimeZoneId.trim()
        if (cleanId.isNotBlank()) {
            val candidate = TimeZone.getTimeZone(cleanId)
            val isSilentGmtFallback = candidate.id == "GMT" &&
                !cleanId.equals("GMT", ignoreCase = true) &&
                !cleanId.equals("UTC", ignoreCase = true) &&
                !cleanId.startsWith("GMT", ignoreCase = true)
            if (!isSilentGmtFallback) return candidate
        }

        val cleanCity = city.trim()
        val matchedPreset = cityPresets.firstOrNull { preset ->
            cleanCity.equals(preset.name, ignoreCase = true) ||
                cleanCity.startsWith("${preset.name},", ignoreCase = true) ||
                (abs(preset.latitude - latitude) <= 0.35 && abs(preset.longitude - longitude) <= 0.35)
        }
        if (matchedPreset != null) {
            return TimeZone.getTimeZone(matchedPreset.timeZoneId)
        }

        return TimeZone.getDefault()
    }

    fun formatTimeZoneOffsetBadge(
        tz: TimeZone,
        atMillis: Long = System.currentTimeMillis(),
        language: AppLanguage = AppLanguage.ENGLISH
    ): String {
        val offsetMin = tz.getOffset(atMillis) / 60_000
        val sign = if (offsetMin >= 0) "+" else "-"
        val absMin = abs(offsetMin)
        val h = absMin / 60
        val m = absMin % 60
        val rawOffset = if (m == 0) "$sign$h" else String.format("%s%d:%02d", sign, h, m)
        return if (language.isArabicUi) "توقيت $rawOffset" else "UTC$rawOffset"
    }

    fun computeQiblaBearing(latitude: Double, longitude: Double): Double {
        val lat1 = Math.toRadians(latitude)
        val lng1 = Math.toRadians(longitude)
        val lat2 = Math.toRadians(KAABA_LAT)
        val lng2 = Math.toRadians(KAABA_LNG)
        val dLng = lng2 - lng1
        val y = sin(dLng)
        val x = cos(lat1) * tan(lat2) - sin(lat1) * cos(dLng)
        val deg = Math.toDegrees(atan2(y, x))
        return (deg + 360.0) % 360.0
    }

    fun computeDistanceToKaabaKm(latitude: Double, longitude: Double): Int {
        val r = 6371.0
        val dLat = Math.toRadians(KAABA_LAT - latitude)
        val dLng = Math.toRadians(KAABA_LNG - longitude)
        val a = sin(dLat / 2).pow(2) +
            cos(Math.toRadians(latitude)) * cos(Math.toRadians(KAABA_LAT)) * sin(dLng / 2).pow(2)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return (r * c).roundToInt()
    }

    fun calculateForDate(
        calendar: Calendar,
        latitude: Double,
        longitude: Double,
        method: CalculationMethod,
        travelerMode: Boolean = false,
        manualOffsetsMin: Map<String, Int> = emptyMap(),
        asrSchool: AsrSchool = AsrSchool.STANDARD,
        prayerTimeZoneId: String = "",
        city: String = "",
        verifiedTimings: VerifiedPrayerTimings? = null
    ): DailyPrayerSchedule {
        val activeTz = resolveTimeZone(
            prayerTimeZoneId = verifiedTimings?.timeZoneId?.takeIf { it.isNotBlank() } ?: prayerTimeZoneId,
            city = city,
            latitude = latitude,
            longitude = longitude
        )

        val localCal = (calendar.clone() as Calendar).apply {
            timeZone = activeTz
        }
        val year = localCal.get(Calendar.YEAR)
        val month = localCal.get(Calendar.MONTH) + 1
        val day = localCal.get(Calendar.DAY_OF_MONTH)
        val tzOffsetHours = activeTz.getOffset(localCal.timeInMillis) / 3600000.0

        val baseFajrMin: Int
        val baseSunriseMin: Int
        val baseDhuhrMin: Int
        val baseAsrMin: Int
        val baseMaghribMin: Int
        val baseIshaMin: Int
        val baseImsakMin: Int
        val usedOnlineVerified: Boolean

        if (verifiedTimings != null) {
            baseImsakMin = verifiedTimings.imsakMin
            baseFajrMin = verifiedTimings.fajrMin
            baseSunriseMin = verifiedTimings.sunriseMin
            baseDhuhrMin = verifiedTimings.dhuhrMin
            baseAsrMin = verifiedTimings.asrMin
            baseMaghribMin = verifiedTimings.maghribMin
            baseIshaMin = verifiedTimings.ishaMin
            usedOnlineVerified = true
        } else {
            // 2-Pass Jean Meeus / PrayTimes Astronomical Calculation
            val jdZeroUtc = julianDate(year, month, day)
            val jdInitial = jdZeroUtc + 0.5 - longitude / 360.0
            val solar0 = solarPosition(jdInitial)
            val noon0 = fixHour(12.0 + tzOffsetHours - longitude / 15.0 - solar0.equationOfTimeHours)

            val sunriseDiff0 = sunAngleHourDiff(0.8333, latitude, solar0.declinationDeg) ?: 6.0
            val fajrDiff0 = sunAngleHourDiff(method.fajrAngle, latitude, solar0.declinationDeg) ?: (sunriseDiff0 + 1.5)
            val asrDiff0 = asrAngleHourDiff(asrSchool.shadowFactor, latitude, solar0.declinationDeg) ?: 3.5
            val ishaDiff0 = if (method.ishaIntervalMin != null) {
                sunriseDiff0 + method.ishaIntervalMin / 60.0
            } else {
                sunAngleHourDiff(method.ishaAngle, latitude, solar0.declinationDeg) ?: (sunriseDiff0 + 1.5)
            }

            // Pass 2: Evaluate Sun position at each prayer's specific time of day
            fun refinePrayerSolar(approxLocalHour: Double): Pair<Double, Double> {
                val jdExact = jdZeroUtc + (approxLocalHour - tzOffsetHours) / 24.0
                val solar = solarPosition(jdExact)
                val refinedNoon = fixHour(12.0 + tzOffsetHours - longitude / 15.0 - solar.equationOfTimeHours)
                return refinedNoon to solar.declinationDeg
            }

            val (noonSunrise, declSunrise) = refinePrayerSolar(noon0 - sunriseDiff0)
            val sunriseHours = noonSunrise - (sunAngleHourDiff(0.8333, latitude, declSunrise) ?: sunriseDiff0)

            val (noonMaghrib, declMaghrib) = refinePrayerSolar(noon0 + sunriseDiff0)
            val maghribHours = noonMaghrib + (sunAngleHourDiff(0.8333, latitude, declMaghrib) ?: sunriseDiff0)

            val (noonDhuhr, _) = refinePrayerSolar(noon0)
            val dhuhrMarginHours = if (method.methodOffsetsMin.containsKey("dhuhr")) 0.0 else (1.0 / 60.0)
            val dhuhrHours = noonDhuhr + dhuhrMarginHours

            val (noonAsr, declAsr) = refinePrayerSolar(noon0 + asrDiff0)
            val asrDiffRefined = asrAngleHourDiff(asrSchool.shadowFactor, latitude, declAsr) ?: asrDiff0
            val asrHours = noonAsr + asrDiffRefined

            // Night duration from sunset to sunrise (used for high-latitude adjustment if needed)
            val nightHours = ((sunriseHours - maghribHours) + 24.0) % 24.0

            val (noonFajr, declFajr) = refinePrayerSolar(noon0 - fajrDiff0)
            val fajrDiffRefined = sunAngleHourDiff(method.fajrAngle, latitude, declFajr)
            val fajrHours = if (fajrDiffRefined != null) {
                noonFajr - fajrDiffRefined
            } else {
                // High-latitude Angle-Based Rule
                sunriseHours - (method.fajrAngle / 60.0) * nightHours
            }

            val ishaInterval = if (method == CalculationMethod.UMM_AL_QURA) {
                val hijri = runCatching { HijriCalendarEngine.gregorianToHijri(localCal, 0) }.getOrNull()
                if (hijri?.month == 9) 120 else 90
            } else {
                method.ishaIntervalMin
            }

            val ishaHours = if (ishaInterval != null) {
                maghribHours + ishaInterval / 60.0
            } else {
                val (noonIsha, declIsha) = refinePrayerSolar(noon0 + ishaDiff0)
                val ishaDiffRefined = sunAngleHourDiff(method.ishaAngle, latitude, declIsha)
                if (ishaDiffRefined != null) {
                    noonIsha + ishaDiffRefined
                } else {
                    maghribHours + (method.ishaAngle / 60.0) * nightHours
                }
            }

            baseFajrMin = applyOffset(hoursToMinutes(fajrHours), method.methodOffsetsMin["fajr"] ?: 0)
            baseImsakMin = (baseFajrMin - 10 + 1440) % 1440
            baseSunriseMin = applyOffset(hoursToMinutes(sunriseHours), method.methodOffsetsMin["sunrise"] ?: 0)
            baseDhuhrMin = applyOffset(hoursToMinutes(dhuhrHours), method.methodOffsetsMin["dhuhr"] ?: 0)
            baseAsrMin = applyOffset(hoursToMinutes(asrHours), method.methodOffsetsMin["asr"] ?: 0)
            baseMaghribMin = applyOffset(hoursToMinutes(maghribHours), method.methodOffsetsMin["maghrib"] ?: 0)
            baseIshaMin = applyOffset(hoursToMinutes(ishaHours), method.methodOffsetsMin["isha"] ?: 0)
            usedOnlineVerified = false
        }

        val fajrMin = applyOffset(baseFajrMin, manualOffsetsMin["fajr"] ?: 0)
        val imsakMin = if (verifiedTimings != null) {
            applyOffset(baseImsakMin, manualOffsetsMin["fajr"] ?: 0)
        } else {
            (fajrMin - 10 + 1440) % 1440
        }
        val sunriseMin = baseSunriseMin
        val dhuhrMin = applyOffset(baseDhuhrMin, manualOffsetsMin["dhuhr"] ?: 0)
        val asrMin = applyOffset(baseAsrMin, manualOffsetsMin["asr"] ?: 0)
        val maghribMin = applyOffset(baseMaghribMin, manualOffsetsMin["maghrib"] ?: 0)
        val ishaMin = applyOffset(baseIshaMin, manualOffsetsMin["isha"] ?: 0)

        val nightDuration = ((fajrMin - maghribMin) + 1440) % 1440
        val midnightMin = (maghribMin + nightDuration / 2) % 1440
        val lastThirdMin = (fajrMin - nightDuration / 3 + 1440) % 1440

        return DailyPrayerSchedule(
            imsak = PrayerTimeEntry(
                key = "imsak",
                nameEn = "Imsak",
                nameAr = "الإمساك",
                nameUz = "Imsok",
                timeMinutes = imsakMin,
                formattedTime = formatMinutes(imsakMin),
                sunnahInfo = "Pause eating ~10 min before Fajr",
                sunnahInfoAr = "يُستحب الإمساك قبل الفجر بنحو ١٠ دقائق",
                sunnahInfoUz = "Bomdoddan ~10 daqiqa oldin saharlikni yakunlash"
            ),
            fajr = PrayerTimeEntry(
                key = "fajr",
                nameEn = "Fajr",
                nameAr = "الفجر",
                nameUz = "Bomdod",
                timeMinutes = fajrMin,
                formattedTime = formatMinutes(fajrMin),
                sunnahInfo = "2 Sunnah before + 2 Fard",
                sunnahInfoAr = "ركعتان سنة قبلية + ركعتان فرض",
                sunnahInfoUz = "2 rakat sunnat + 2 rakat farz"
            ),
            sunrise = PrayerTimeEntry(
                key = "sunrise",
                nameEn = "Sunrise",
                nameAr = "الشروق",
                nameUz = "Quyosh",
                timeMinutes = sunriseMin,
                formattedTime = formatMinutes(sunriseMin),
                sunnahInfo = "Duha begins ~15 min after",
                sunnahInfoAr = "تبدأ صلاة الضحى بعده بنحو ١٥ دقيقة",
                sunnahInfoUz = "Quyosh chiqqandan 15 daqiqa o'tgach Zuho vaqti kiradi"
            ),
            dhuhr = PrayerTimeEntry(
                key = "dhuhr",
                nameEn = if (travelerMode) "Dhuhr (Qasr: 2)" else "Dhuhr",
                nameAr = if (travelerMode) "الظهر (قصر: ٢)" else "الظهر",
                nameUz = if (travelerMode) "Peshin (Qasr: 2)" else "Peshin",
                timeMinutes = dhuhrMin,
                formattedTime = formatMinutes(dhuhrMin),
                sunnahInfo = if (travelerMode) "2 Fard (May combine w/ Asr)" else "4 Sunnah before + 4 Fard + 2 after",
                sunnahInfoAr = if (travelerMode) "ركعتان قصراً (يجوز الجمع مع العصر)" else "٤ سنة قبلية + ٤ فرض + ٢ بعدية",
                sunnahInfoUz = if (travelerMode) "2 rakat qasr (Asr bilan jamlash mumkin)" else "4 sunnat + 4 farz + 2 sunnat"
            ),
            asr = PrayerTimeEntry(
                key = "asr",
                nameEn = if (travelerMode) "Asr (Qasr: 2)" else "Asr",
                nameAr = if (travelerMode) "العصر (قصر: ٢)" else "العصر",
                nameUz = if (travelerMode) "Asr (Qasr: 2)" else "Asr",
                timeMinutes = asrMin,
                formattedTime = formatMinutes(asrMin),
                sunnahInfo = if (travelerMode) "2 Fard (Shortened)" else "4 Fard (4 Sunnah before recommended)",
                sunnahInfoAr = if (travelerMode) "ركعتان قصراً" else "٤ فرض (ويُستحب ٤ سنة قبلها)",
                sunnahInfoUz = if (travelerMode) "2 rakat qasr" else "4 rakat farz (oldin 4 sunnat mustahab)"
            ),
            maghrib = PrayerTimeEntry(
                key = "maghrib",
                nameEn = "Maghrib",
                nameAr = "المغرب",
                nameUz = "Shom",
                timeMinutes = maghribMin,
                formattedTime = formatMinutes(maghribMin),
                sunnahInfo = "3 Fard + 2 Sunnah after",
                sunnahInfoAr = "٣ فرض + ٢ سنة بعدية",
                sunnahInfoUz = "3 rakat farz + 2 rakat sunnat"
            ),
            isha = PrayerTimeEntry(
                key = "isha",
                nameEn = if (travelerMode) "Isha (Qasr: 2)" else "Isha",
                nameAr = if (travelerMode) "العشاء (قصر: ٢)" else "العشاء",
                nameUz = if (travelerMode) "Xufton (Qasr: 2)" else "Xufton",
                timeMinutes = ishaMin,
                formattedTime = formatMinutes(ishaMin),
                sunnahInfo = if (travelerMode) "2 Fard + Witr" else "4 Fard + 2 Sunnah + Witr",
                sunnahInfoAr = if (travelerMode) "ركعتان قصراً + الوتر" else "٤ فرض + ٢ سنة + الوتر",
                sunnahInfoUz = if (travelerMode) "2 rakat qasr + Vitr" else "4 farz + 2 sunnat + Vitr"
            ),
            nightMidnight = formatMinutes(midnightMin),
            lastThirdQiyam = formatMinutes(lastThirdMin),
            qiblaBearingDegrees = computeQiblaBearing(latitude, longitude),
            distanceToKaabaKm = computeDistanceToKaabaKm(latitude, longitude),
            nightMidnightMinutes = midnightMin,
            lastThirdQiyamMinutes = lastThirdMin,
            timeZoneId = activeTz.id,
            isOnlineVerified = usedOnlineVerified
        )
    }

    fun getMosquesForCity(
        city: String,
        schedule: DailyPrayerSchedule,
        language: AppLanguage = AppLanguage.ARABIC
    ): List<MosquePlace> {
        fun addMin(min: Int, delta: Int) = formatMinutes((min + delta) % 1440)
        return listOf(
            MosquePlace(
                name = language.pick(
                    "مسجد النور ($city)",
                    "Masjid Al-Noor ($city Central)",
                    "An-Nur masjidi ($city markazi)"
                ),
                distanceLabel = language.pick("٠.٦ كم (تقديري)", "0.6 km (est.)", "0.6 km (taxminiy)"),
                iqamahFajr = addMin(schedule.fajr.timeMinutes, 20),
                iqamahDhuhr = addMin(schedule.dhuhr.timeMinutes, 15),
                iqamahAsr = addMin(schedule.asr.timeMinutes, 15),
                iqamahMaghrib = addMin(schedule.maghrib.timeMinutes, 7),
                iqamahIsha = addMin(schedule.isha.timeMinutes, 15),
                jummahKhutbah = "1:15 PM",
                facilities = listOf(
                    language.pick("مواضئ", "Wudu Area", "Tahoratxona"),
                    language.pick("مصلى نساء", "Women's Section", "Ayollar xonasi"),
                    language.pick("موقف سيارات", "Parking", "Avtoturargoh")
                )
            ),
            MosquePlace(
                name = language.pick(
                    "المركز الإسلامي الجامع ($city)",
                    "Islamic Heritage Center ($city)",
                    "Markaziy Jome Masjidi ($city)"
                ),
                distanceLabel = language.pick("١.٤ كم (تقديري)", "1.4 km (est.)", "1.4 km (taxminiy)"),
                iqamahFajr = addMin(schedule.fajr.timeMinutes, 25),
                iqamahDhuhr = addMin(schedule.dhuhr.timeMinutes, 20),
                iqamahAsr = addMin(schedule.asr.timeMinutes, 20),
                iqamahMaghrib = addMin(schedule.maghrib.timeMinutes, 5),
                iqamahIsha = addMin(schedule.isha.timeMinutes, 20),
                jummahKhutbah = "1:30 PM",
                facilities = listOf(
                    language.pick("مواضئ", "Wudu Area", "Tahoratxona"),
                    language.pick("حلقات تحفيظ", "Quran Halaqah", "Qur'on darslari")
                )
            )
        )
    }

    private data class SolarCoordinates(
        val declinationDeg: Double,
        val equationOfTimeHours: Double
    )

    private fun solarPosition(jd: Double): SolarCoordinates {
        val d = jd - 2451545.0
        val g = fixAngle(357.529 + 0.98560028 * d)
        val q = fixAngle(280.459 + 0.98564736 * d)
        val l = fixAngle(q + 1.915 * dsin(g) + 0.020 * dsin(2.0 * g))
        val e = 23.439 - 0.00000036 * d
        val raHours = darctan2(dcos(e) * dsin(l), dcos(l)) / 15.0
        val rawEqt = q / 15.0 - fixHour(raHours)
        val eqt = ((rawEqt + 12.0) % 24.0 + 24.0) % 24.0 - 12.0
        val decl = darcsin(dsin(e) * dsin(l))
        return SolarCoordinates(declinationDeg = decl, equationOfTimeHours = eqt)
    }

    private fun applyOffset(minutes: Int, offset: Int): Int = ((minutes + offset) % 1440 + 1440) % 1440

    private fun hoursToMinutes(hours: Double): Int {
        val h = fixHour(hours)
        return (h * 60.0).roundToInt() % 1440
    }

    fun formatMinutes(totalMin: Int): String {
        val norm = ((totalMin % 1440) + 1440) % 1440
        val h24 = norm / 60
        val m = norm % 60
        val amPm = if (h24 < 12) "AM" else "PM"
        val h12 = when {
            h24 == 0 -> 12
            h24 > 12 -> h24 - 12
            else -> h24
        }
        return String.format("%d:%02d %s", h12, m, amPm)
    }

    private fun julianDate(year: Int, month: Int, day: Int): Double {
        var y = year
        var m = month
        if (m <= 2) {
            y -= 1
            m += 12
        }
        val a = floor(y / 100.0)
        val b = 2 - a + floor(a / 4.0)
        return floor(365.25 * (y + 4716)) + floor(30.6001 * (m + 1)) + day + b - 1524.5
    }

    // Depression angle below the horizon (positive degrees)
    private fun sunAngleHourDiff(depressionDeg: Double, lat: Double, decl: Double): Double? {
        val denom = dcos(lat) * dcos(decl)
        if (abs(denom) < 1e-9) return null
        val cosH = (-dsin(depressionDeg) - dsin(lat) * dsin(decl)) / denom
        if (cosH < -1.0 || cosH > 1.0) return null
        return darccos(cosH) / 15.0
    }

    // Sun altitude angle above the horizon for Asr shadow factor (1x Standard, 2x Hanafi)
    private fun asrAngleHourDiff(factor: Double, lat: Double, decl: Double): Double? {
        val denom = dcos(lat) * dcos(decl)
        if (abs(denom) < 1e-9) return null
        val altitudeAboveHorizon = darccot(factor + dtan(abs(lat - decl)))
        val cosH = (dsin(altitudeAboveHorizon) - dsin(lat) * dsin(decl)) / denom
        if (cosH < -1.0 || cosH > 1.0) return null
        return darccos(cosH) / 15.0
    }

    private fun dsin(d: Double) = sin(Math.toRadians(d))
    private fun dcos(d: Double) = cos(Math.toRadians(d))
    private fun dtan(d: Double) = tan(Math.toRadians(d))
    private fun darcsin(x: Double) = Math.toDegrees(asin(x.coerceIn(-1.0, 1.0)))
    private fun darccos(x: Double) = Math.toDegrees(acos(x.coerceIn(-1.0, 1.0)))
    private fun darctan2(y: Double, x: Double) = Math.toDegrees(atan2(y, x))
    private fun darccot(x: Double) = Math.toDegrees(atan(1.0 / x))
    private fun fixAngle(a: Double): Double = (a % 360.0 + 360.0) % 360.0
    private fun fixHour(h: Double): Double = (h % 24.0 + 24.0) % 24.0
}
