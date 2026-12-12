package com.example.core.hardware

import android.content.Context
import com.example.domain.AsrSchool
import com.example.domain.CalculationMethod
import com.example.domain.VerifiedPrayerTimings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.concurrent.TimeUnit
import kotlin.math.roundToInt

/**
 * Fetches and caches official astronomical prayer timings from Aladhan API
 * (https://api.aladhan.com/v1/timings) and persists manual prayer offsets
 * so UI, notifications, and background alarms all share identical high-precision timings.
 */
object AladhanPrayerTimesClient {

    private const val PREFS_NAME = "mihrab_prayer_precision_prefs"
    private const val KEY_OFFSETS_JSON = "manual_offsets_json"
    private const val KEY_AUTO_SYNC = "auto_sync_aladhan"
    private const val CACHE_PREFIX = "timings_v2_"

    private val _cacheVersion = MutableStateFlow(0)
    val cacheVersion: StateFlow<Int> = _cacheVersion.asStateFlow()

    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(6, TimeUnit.SECONDS)
        .readTimeout(8, TimeUnit.SECONDS)
        .build()

    fun isAutoSyncEnabled(context: Context): Boolean {
        val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_AUTO_SYNC, true)
    }

    fun setAutoSyncEnabled(context: Context, enabled: Boolean) {
        val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_AUTO_SYNC, enabled).apply()
        _cacheVersion.value += 1
    }

    fun loadManualOffsets(context: Context): Map<String, Int> {
        val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val raw = prefs.getString(KEY_OFFSETS_JSON, null) ?: return emptyMap()
        return runCatching {
            val obj = JSONObject(raw)
            buildMap {
                obj.keys().forEach { key ->
                    put(key, obj.optInt(key, 0).coerceIn(-180, 180))
                }
            }
        }.getOrDefault(emptyMap())
    }

    fun saveManualOffsets(context: Context, offsets: Map<String, Int>) {
        val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val obj = JSONObject()
        offsets.forEach { (k, v) ->
            if (v != 0) obj.put(k, v.coerceIn(-180, 180))
        }
        prefs.edit().putString(KEY_OFFSETS_JSON, obj.toString()).apply()
    }

    fun getCachedTimings(
        context: Context,
        calendar: Calendar,
        latitude: Double,
        longitude: Double,
        method: CalculationMethod,
        asrSchool: AsrSchool
    ): VerifiedPrayerTimings? {
        if (!isAutoSyncEnabled(context)) return null
        val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val dateKey = formatApiDate(calendar)
        val cacheKey = buildCacheKey(dateKey, latitude, longitude, method.id, asrSchool.id)
        val raw = prefs.getString(cacheKey, null) ?: return null
        return decodeVerifiedTimings(raw, dateKey)
    }

    suspend fun fetchAndCacheForDate(
        context: Context,
        calendar: Calendar,
        latitude: Double,
        longitude: Double,
        method: CalculationMethod,
        asrSchool: AsrSchool,
        forceRefresh: Boolean = false
    ): VerifiedPrayerTimings? = withContext(Dispatchers.IO) {
        val appCtx = context.applicationContext
        if (!isAutoSyncEnabled(appCtx)) return@withContext null

        val dateKey = formatApiDate(calendar)
        val cacheKey = buildCacheKey(dateKey, latitude, longitude, method.id, asrSchool.id)
        val prefs = appCtx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        if (!forceRefresh) {
            val existing = prefs.getString(cacheKey, null)?.let { decodeVerifiedTimings(it, dateKey) }
            if (existing != null) return@withContext existing
        }

        val url = "https://api.aladhan.com/v1/timings/$dateKey" +
            "?latitude=${String.format(Locale.US, "%.5f", latitude)}" +
            "&longitude=${String.format(Locale.US, "%.5f", longitude)}" +
            "&method=${method.aladhanMethodId}" +
            "&school=${asrSchool.aladhanSchool}"

        val parsed = runCatching {
            val req = Request.Builder()
                .url(url)
                .header("Accept", "application/json")
                .header("User-Agent", "MihrabAndroidApp/1.0")
                .build()
            httpClient.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) return@use null
                val body = resp.body?.string() ?: return@use null
                parseAladhanResponse(body, dateKey)
            }
        }.getOrNull() ?: return@withContext null

        prefs.edit().putString(cacheKey, encodeVerifiedTimings(parsed)).apply()
        _cacheVersion.value += 1
        parsed
    }

    private fun parseAladhanResponse(rawJson: String, dateKey: String): VerifiedPrayerTimings? {
        val root = JSONObject(rawJson)
        if (root.optInt("code", 0) != 200) return null
        val data = root.optJSONObject("data") ?: return null
        val timings = data.optJSONObject("timings") ?: return null
        val meta = data.optJSONObject("meta")
        val tzId = meta?.optString("timezone")?.trim().orEmpty()

        val fajr = parseHmToMinutes(timings.optString("Fajr")) ?: return null
        val sunrise = parseHmToMinutes(timings.optString("Sunrise")) ?: return null
        val dhuhr = parseHmToMinutes(timings.optString("Dhuhr")) ?: return null
        val asr = parseHmToMinutes(timings.optString("Asr")) ?: return null
        val maghrib = parseHmToMinutes(timings.optString("Maghrib")) ?: return null
        val isha = parseHmToMinutes(timings.optString("Isha")) ?: return null
        val imsak = parseHmToMinutes(timings.optString("Imsak")) ?: ((fajr - 10 + 1440) % 1440)

        return VerifiedPrayerTimings(
            dateKey = dateKey,
            imsakMin = imsak,
            fajrMin = fajr,
            sunriseMin = sunrise,
            dhuhrMin = dhuhr,
            asrMin = asr,
            maghribMin = maghrib,
            ishaMin = isha,
            timeZoneId = tzId
        )
    }

    private fun parseHmToMinutes(raw: String): Int? {
        val clean = raw.trim().substringBefore(" ")
        val parts = clean.split(":")
        if (parts.size < 2) return null
        val h = parts[0].filter { it.isDigit() }.toIntOrNull() ?: return null
        val m = parts[1].filter { it.isDigit() }.toIntOrNull() ?: return null
        if (h !in 0..23 || m !in 0..59) return null
        return h * 60 + m
    }

    private fun encodeVerifiedTimings(t: VerifiedPrayerTimings): String {
        return JSONObject().apply {
            put("dateKey", t.dateKey)
            put("imsak", t.imsakMin)
            put("fajr", t.fajrMin)
            put("sunrise", t.sunriseMin)
            put("dhuhr", t.dhuhrMin)
            put("asr", t.asrMin)
            put("maghrib", t.maghribMin)
            put("isha", t.ishaMin)
            put("tz", t.timeZoneId)
        }.toString()
    }

    private fun decodeVerifiedTimings(raw: String, expectedDateKey: String): VerifiedPrayerTimings? {
        return runCatching {
            val obj = JSONObject(raw)
            if (obj.optString("dateKey") != expectedDateKey) return null
            VerifiedPrayerTimings(
                dateKey = expectedDateKey,
                imsakMin = obj.getInt("imsak"),
                fajrMin = obj.getInt("fajr"),
                sunriseMin = obj.getInt("sunrise"),
                dhuhrMin = obj.getInt("dhuhr"),
                asrMin = obj.getInt("asr"),
                maghribMin = obj.getInt("maghrib"),
                ishaMin = obj.getInt("isha"),
                timeZoneId = obj.optString("tz", "")
            )
        }.getOrNull()
    }

    private fun formatApiDate(calendar: Calendar): String {
        val fmt = SimpleDateFormat("dd-MM-yyyy", Locale.US).apply {
            timeZone = calendar.timeZone
        }
        return fmt.format(calendar.time)
    }

    private fun buildCacheKey(
        dateKey: String,
        latitude: Double,
        longitude: Double,
        methodId: String,
        schoolId: String
    ): String {
        val lat3 = (latitude * 1000.0).roundToInt()
        val lng3 = (longitude * 1000.0).roundToInt()
        return "$CACHE_PREFIX${dateKey}_${lat3}_${lng3}_${methodId}_${schoolId}"
    }
}
