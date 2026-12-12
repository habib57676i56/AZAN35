package com.example.ui.icons

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.List
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Alarm
import androidx.compose.material.icons.rounded.Backup
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Flight
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import com.example.data.firebase.AdhanAlertMode
import com.example.domain.AdhkarCategoryMeta

/**
 * Bespoke architectural Islamic vector iconography for Mihrab.
 * Every primary navigation tab, prayer period, and sacred feature uses custom-drawn
 * geometric vectors (Mosque dome, Rehal Mushaf stand, Tasbih beads, Qandil lantern,
 * 8-pointed Rub el Hizb Astrolabe) rather than generic Material placeholders.
 */
object MihrabIcons {

    // -------------------------------------------------------------------------
    // 1. Custom Architectural Navigation Bar Icons (Filled Active + Outlined Idle)
    // -------------------------------------------------------------------------

    // Tab 0 — Prayer: Pointed Mosque Dome, Crescent Finial & Mihrab Portal
    val NavPrayerFilled: ImageVector by lazy {
        ImageVector.Builder("NavPrayerFilled", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd
            ) {
                // Crescent tip & dome silhouette with hollowed mihrab door
                moveTo(12f, 2f)
                lineTo(12f, 4.1f)
                moveTo(12f, 4.1f)
                curveTo(8.3f, 5.8f, 6.2f, 8.7f, 6.2f, 11.6f)
                lineTo(6.2f, 12.6f)
                lineTo(17.8f, 12.6f)
                lineTo(17.8f, 11.6f)
                curveTo(17.8f, 8.7f, 15.7f, 5.8f, 12f, 4.1f)
                close()
                // Sanctuary base with arched doorway cut-out
                moveTo(4f, 13.8f)
                lineTo(20f, 13.8f)
                lineTo(20f, 21f)
                lineTo(14.5f, 21f)
                lineTo(14.5f, 17.5f)
                curveTo(14.5f, 15.9f, 13.4f, 14.9f, 12f, 14.3f)
                curveTo(10.6f, 14.9f, 9.5f, 15.9f, 9.5f, 17.5f)
                lineTo(9.5f, 21f)
                lineTo(4f, 21f)
                close()
            }
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round
            ) {
                moveTo(12f, 2f)
                lineTo(12f, 4.2f)
                moveTo(10.8f, 2.7f)
                curveTo(11.3f, 2.1f, 12.7f, 2.1f, 13.2f, 2.7f)
            }
        }.build()
    }

    val NavPrayerOutlined: ImageVector by lazy {
        ImageVector.Builder("NavPrayerOutlined", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 2.1f)
                lineTo(12f, 4.2f)
                moveTo(12f, 4.2f)
                curveTo(8.3f, 6f, 6.2f, 8.8f, 6.2f, 11.8f)
                lineTo(6.2f, 13.2f)
                lineTo(17.8f, 13.2f)
                lineTo(17.8f, 11.8f)
                curveTo(17.8f, 8.8f, 15.7f, 6f, 12f, 4.2f)
                moveTo(4f, 13.2f)
                lineTo(20f, 13.2f)
                moveTo(4.6f, 13.2f)
                lineTo(4.6f, 21f)
                lineTo(19.4f, 21f)
                lineTo(19.4f, 13.2f)
                moveTo(9.6f, 21f)
                lineTo(9.6f, 17.6f)
                curveTo(9.6f, 16.1f, 10.7f, 15.2f, 12f, 14.5f)
                curveTo(13.3f, 15.2f, 14.4f, 16.1f, 14.4f, 17.6f)
                lineTo(14.4f, 21f)
            }
        }.build()
    }

    // Tab 1 — Quran: Open Madinah Mushaf resting on Wooden Rehal Stand
    val NavQuranFilled: ImageVector by lazy {
        ImageVector.Builder("NavQuranFilled", 24.dp, 24.dp, 24f, 24f).apply {
            path(fill = SolidColor(Color.Black)) {
                // Left Mushaf page
                moveTo(3f, 5.2f)
                curveTo(6.2f, 4.3f, 9.6f, 5f, 11.4f, 6.8f)
                lineTo(11.4f, 15.6f)
                curveTo(9.2f, 14.1f, 6f, 13.7f, 3f, 14.4f)
                close()
                // Right Mushaf page
                moveTo(21f, 5.2f)
                curveTo(17.8f, 4.3f, 14.4f, 5f, 12.6f, 6.8f)
                lineTo(12.6f, 15.6f)
                curveTo(14.8f, 14.1f, 18f, 13.7f, 21f, 14.4f)
                close()
            }
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.9f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                // Wooden X-Rehal stand underneath
                moveTo(5.5f, 15.5f)
                lineTo(17.2f, 21f)
                moveTo(18.5f, 15.5f)
                lineTo(6.8f, 21f)
            }
        }.build()
    }

    val NavQuranOutlined: ImageVector by lazy {
        ImageVector.Builder("NavQuranOutlined", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(3.2f, 5.3f)
                curveTo(6.5f, 4.4f, 9.8f, 5.1f, 12f, 7f)
                curveTo(14.2f, 5.1f, 17.5f, 4.4f, 20.8f, 5.3f)
                lineTo(20.8f, 14.3f)
                curveTo(17.6f, 13.6f, 14.4f, 14.2f, 12f, 15.8f)
                curveTo(9.6f, 14.2f, 6.4f, 13.6f, 3.2f, 14.3f)
                close()
                moveTo(12f, 7f)
                lineTo(12f, 15.8f)
                // Wooden X-Rehal stand
                moveTo(6f, 15.6f)
                lineTo(16.8f, 21f)
                moveTo(18f, 15.6f)
                lineTo(7.2f, 21f)
            }
        }.build()
    }

    // Tab 2 — Dhikr: Beaded Islamic Tasbih Loop with Imamah Head Bead & Tassel
    val NavDhikrFilled: ImageVector by lazy {
        ImageVector.Builder("NavDhikrFilled", 24.dp, 24.dp, 24f, 24f).apply {
            // Top Imamah bead + ring beads
            val beadCenters = listOf(
                12f to 4.2f,
                15.4f to 5.1f,
                17.8f to 7.7f,
                18.5f to 11.1f,
                17.4f to 14.4f,
                14.8f to 16.7f,
                9.2f to 16.7f,
                6.6f to 14.4f,
                5.5f to 11.1f,
                6.2f to 7.7f,
                8.6f to 5.1f
            )
            beadCenters.forEach { (cx, cy) ->
                path(fill = SolidColor(Color.Black)) {
                    moveTo(cx, cy - 1.35f)
                    arcTo(1.35f, 1.35f, 0f, true, true, cx - 0.01f, cy - 1.35f)
                    close()
                }
            }
            // Larger Shaheed / Imamah bottom bead & tassel
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 16.3f)
                arcTo(1.65f, 1.65f, 0f, true, true, 11.99f, 16.3f)
                close()
            }
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.9f,
                strokeLineCap = StrokeCap.Round
            ) {
                moveTo(12f, 18.8f)
                lineTo(12f, 22f)
                moveTo(10.5f, 21.5f)
                lineTo(12f, 19.6f)
                lineTo(13.5f, 21.5f)
            }
        }.build()
    }

    val NavDhikrOutlined: ImageVector by lazy {
        ImageVector.Builder("NavDhikrOutlined", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 3.8f)
                curveTo(16.2f, 3.8f, 18.8f, 6.9f, 18.8f, 10.6f)
                curveTo(18.8f, 14.2f, 15.8f, 17f, 12f, 17f)
                curveTo(8.2f, 17f, 5.2f, 14.2f, 5.2f, 10.6f)
                curveTo(5.2f, 6.9f, 7.8f, 3.8f, 12f, 3.8f)
                close()
                moveTo(12f, 17f)
                lineTo(12f, 22f)
                moveTo(10.4f, 21.4f)
                lineTo(12f, 19.3f)
                lineTo(13.6f, 21.4f)
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 15.7f)
                arcTo(1.3f, 1.3f, 0f, true, true, 11.99f, 15.7f)
                close()
            }
        }.build()
    }

    // Tab 3 — Knowledge: Hanging Islamic Qandil Lantern of Illumination (Fanoos)
    val NavKnowledgeFilled: ImageVector by lazy {
        ImageVector.Builder("NavKnowledgeFilled", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round
            ) {
                moveTo(12f, 2f)
                lineTo(12f, 4.4f)
                moveTo(7.5f, 21.5f)
                lineTo(16.5f, 21.5f)
                moveTo(4f, 12f)
                lineTo(5.6f, 12f)
                moveTo(18.4f, 12f)
                lineTo(20f, 12f)
            }
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd
            ) {
                // Lantern crown + glowing body + carved inner mihrab flame window
                moveTo(12f, 4.3f)
                lineTo(16.2f, 7.6f)
                lineTo(15.2f, 17.8f)
                lineTo(16.4f, 19.6f)
                lineTo(7.6f, 19.6f)
                lineTo(8.8f, 17.8f)
                lineTo(7.8f, 7.6f)
                close()
                moveTo(12f, 9f)
                curveTo(10.6f, 10.6f, 10.4f, 12.6f, 12f, 14.8f)
                curveTo(13.6f, 12.6f, 13.4f, 10.6f, 12f, 9f)
                close()
            }
        }.build()
    }

    val NavKnowledgeOutlined: ImageVector by lazy {
        ImageVector.Builder("NavKnowledgeOutlined", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 2f)
                lineTo(12f, 4.3f)
                moveTo(12f, 4.3f)
                lineTo(16.2f, 7.6f)
                lineTo(15.2f, 17.8f)
                lineTo(16.5f, 19.8f)
                lineTo(7.5f, 19.8f)
                lineTo(8.8f, 17.8f)
                lineTo(7.8f, 7.6f)
                close()
                moveTo(8f, 7.6f)
                lineTo(16f, 7.6f)
                moveTo(12f, 9.6f)
                curveTo(10.7f, 11f, 10.7f, 13.2f, 12f, 14.8f)
                curveTo(13.3f, 13.2f, 13.3f, 11f, 12f, 9.6f)
                moveTo(7.5f, 21.5f)
                lineTo(16.5f, 21.5f)
            }
        }.build()
    }

    // Tab 4 — Tools: Islamic 8-Pointed Rub el Hizb & Astrolabe Precision Emblem
    val NavToolsFilled: ImageVector by lazy {
        ImageVector.Builder("NavToolsFilled", 24.dp, 24.dp, 24f, 24f).apply {
            // Overlapping two rotated squares forming an authentic 8-pointed Rub el Hizb with center jewel
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd
            ) {
                // Axis-aligned square
                moveTo(5.2f, 5.2f)
                lineTo(18.8f, 5.2f)
                lineTo(18.8f, 18.8f)
                lineTo(5.2f, 18.8f)
                close()
                // Center circle cutout
                moveTo(12f, 8.8f)
                arcTo(3.2f, 3.2f, 0f, true, false, 12.01f, 8.8f)
                close()
            }
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd
            ) {
                // 45-degree rotated diamond square
                moveTo(12f, 2.3f)
                lineTo(21.7f, 12f)
                lineTo(12f, 21.7f)
                lineTo(2.3f, 12f)
                close()
                // Center circle cutout
                moveTo(12f, 8.8f)
                arcTo(3.2f, 3.2f, 0f, true, false, 12.01f, 8.8f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 10.7f)
                arcTo(1.3f, 1.3f, 0f, true, true, 11.99f, 10.7f)
                close()
            }
        }.build()
    }

    val NavToolsOutlined: ImageVector by lazy {
        ImageVector.Builder("NavToolsOutlined", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.65f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(5.5f, 5.5f)
                lineTo(18.5f, 5.5f)
                lineTo(18.5f, 18.5f)
                lineTo(5.5f, 18.5f)
                close()
                moveTo(12f, 2.7f)
                lineTo(21.3f, 12f)
                lineTo(12f, 21.3f)
                lineTo(2.7f, 12f)
                close()
                moveTo(12f, 9.6f)
                arcTo(2.4f, 2.4f, 0f, true, true, 11.99f, 9.6f)
                close()
            }
        }.build()
    }

    // -------------------------------------------------------------------------
    // 2. Bespoke Sacred & Prayer Time Icons
    // -------------------------------------------------------------------------

    // Pointed Mihrab Arch & Hanging Qandil Lantern
    val MihrabArch: ImageVector by lazy {
        ImageVector.Builder(
            name = "MihrabArch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.85f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(4f, 21f)
                lineTo(4f, 11f)
                curveTo(4f, 6.8f, 7.8f, 3.8f, 12f, 2.2f)
                curveTo(16.2f, 3.8f, 20f, 6.8f, 20f, 11f)
                lineTo(20f, 21f)
                close()
                moveTo(7.5f, 21f)
                lineTo(7.5f, 12f)
                curveTo(7.5f, 9.2f, 9.6f, 7.1f, 12f, 6f)
                curveTo(14.4f, 7.1f, 16.5f, 9.2f, 16.5f, 12f)
                lineTo(16.5f, 21f)
                moveTo(12f, 6f)
                lineTo(12f, 10.2f)
                moveTo(10.5f, 12f)
                lineTo(13.5f, 12f)
                lineTo(12.8f, 14.5f)
                lineTo(11.2f, 14.5f)
                close()
            }
        }.build()
    }

    // Islamic 33-bead Tasbih loop
    val TasbihBeads: ImageVector by lazy { NavDhikrOutlined }

    // Kaaba orientation cube icon
    val KaabaCube: ImageVector by lazy {
        ImageVector.Builder(
            name = "KaabaCube",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.85f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 2.5f)
                lineTo(20f, 6.8f)
                lineTo(20f, 17.2f)
                lineTo(12f, 21.5f)
                lineTo(4f, 17.2f)
                lineTo(4f, 6.8f)
                close()
                moveTo(4f, 6.8f)
                lineTo(12f, 11f)
                lineTo(20f, 6.8f)
                moveTo(12f, 11f)
                lineTo(12f, 21.5f)
                moveTo(4f, 10f)
                lineTo(12f, 14.2f)
                lineTo(20f, 10f)
            }
        }.build()
    }

    // 8-Pointed Khatam Star & Crescent (Replaces generic AI sparkle icon!)
    val IslamicKhatamStar: ImageVector by lazy {
        ImageVector.Builder("IslamicKhatamStar", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                // 8-pointed Khatam star outer
                moveTo(12f, 2.5f)
                lineTo(14.5f, 7.5f)
                lineTo(19.8f, 6.2f)
                lineTo(17.5f, 11.2f)
                lineTo(21.5f, 14.8f)
                lineTo(16f, 16f)
                lineTo(15.2f, 21.4f)
                lineTo(12f, 17.4f)
                lineTo(8.8f, 21.4f)
                lineTo(8f, 16f)
                lineTo(2.5f, 14.8f)
                lineTo(6.5f, 11.2f)
                lineTo(4.2f, 6.2f)
                lineTo(9.5f, 7.5f)
                close()
                // Center jewel ring
                moveTo(12f, 9.8f)
                arcTo(2.2f, 2.2f, 0f, true, true, 11.99f, 9.8f)
                close()
            }
        }.build()
    }

    // Astrolabe Qibla Compass
    val QiblaCompass: ImageVector by lazy {
        ImageVector.Builder("QiblaCompass", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 3.2f)
                arcTo(8.8f, 8.8f, 0f, true, true, 11.99f, 3.2f)
                close()
                // Top ring
                moveTo(10.5f, 2f)
                lineTo(13.5f, 2f)
                // Compass diamond needle
                moveTo(15.2f, 8.8f)
                lineTo(13.2f, 13.2f)
                lineTo(8.8f, 15.2f)
                lineTo(10.8f, 10.8f)
                close()
            }
        }.build()
    }

    // Minaret Dome & Sound Arcs for Adhan Voice
    val MinaretAdhan: ImageVector by lazy {
        ImageVector.Builder("MinaretAdhan", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                // Minaret spire & balcony
                moveTo(9f, 2.5f)
                lineTo(9f, 4.2f)
                moveTo(6.5f, 8.5f)
                curveTo(6.5f, 6.2f, 7.6f, 4.7f, 9f, 4.2f)
                curveTo(10.4f, 4.7f, 11.5f, 6.2f, 11.5f, 8.5f)
                moveTo(5.5f, 9.2f)
                lineTo(12.5f, 9.2f)
                moveTo(6.5f, 9.2f)
                lineTo(6.5f, 21f)
                lineTo(11.5f, 21f)
                lineTo(11.5f, 9.2f)
                // Acoustic waves
                moveTo(14.8f, 7.5f)
                curveTo(16.2f, 8.9f, 16.2f, 11.5f, 14.8f, 12.9f)
                moveTo(17.5f, 5.5f)
                curveTo(19.9f, 8f, 19.9f, 12.4f, 17.5f, 14.9f)
            }
        }.build()
    }

    // Prayer Times Custom Icons (Fajr -> Isha)
    val PrayerDawn: ImageVector by lazy {
        ImageVector.Builder("PrayerDawn", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(3.5f, 17.5f)
                lineTo(20.5f, 17.5f)
                moveTo(7f, 17.5f)
                arcTo(5f, 5f, 0f, true, true, 17f, 17.5f)
                moveTo(12f, 5f)
                lineTo(12f, 8.2f)
                moveTo(5.6f, 8.2f)
                lineTo(7.4f, 10f)
                moveTo(18.4f, 8.2f)
                lineTo(16.6f, 10f)
                moveTo(7.5f, 20.5f)
                lineTo(16.5f, 20.5f)
            }
        }.build()
    }

    val PrayerZenith: ImageVector by lazy {
        ImageVector.Builder("PrayerZenith", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round
            ) {
                moveTo(12f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, true, true, 11.99f, 7.5f)
                close()
                moveTo(12f, 2.5f); lineTo(12f, 4.5f)
                moveTo(12f, 19.5f); lineTo(12f, 21.5f)
                moveTo(2.5f, 12f); lineTo(4.5f, 12f)
                moveTo(19.5f, 12f); lineTo(21.5f, 12f)
                moveTo(5.3f, 5.3f); lineTo(6.7f, 6.7f)
                moveTo(17.3f, 17.3f); lineTo(18.7f, 18.7f)
                moveTo(18.7f, 5.3f); lineTo(17.3f, 6.7f)
                moveTo(6.7f, 17.3f); lineTo(5.3f, 18.7f)
            }
        }.build()
    }

    val PrayerAsr: ImageVector by lazy {
        ImageVector.Builder("PrayerAsr", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                // Afternoon low sun
                moveTo(16f, 6.5f)
                arcTo(3.2f, 3.2f, 0f, true, true, 15.99f, 6.5f)
                close()
                moveTo(16f, 3.5f); lineTo(16f, 4.5f)
                moveTo(20.5f, 9.7f); lineTo(21.5f, 9.7f)
                moveTo(11f, 9.7f); lineTo(10f, 9.7f)
                // Ground + gnomon shadow length
                moveTo(3.5f, 19.5f); lineTo(20.5f, 19.5f)
                moveTo(9f, 13f); lineTo(9f, 19.5f)
                moveTo(9f, 19.5f); lineTo(3.8f, 19.5f)
            }
        }.build()
    }

    val PrayerMaghrib: ImageVector by lazy {
        ImageVector.Builder("PrayerMaghrib", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(3.5f, 16.5f)
                lineTo(20.5f, 16.5f)
                // Setting sun arc
                moveTo(7.5f, 16.5f)
                arcTo(4.5f, 4.5f, 0f, true, true, 16.5f, 16.5f)
                // Emerging twilight crescent above
                moveTo(17.5f, 4.5f)
                curveTo(15.8f, 5.1f, 15.6f, 7.6f, 17.5f, 8.3f)
                curveTo(16.1f, 8.7f, 14.3f, 7.8f, 14.3f, 6.4f)
                curveTo(14.3f, 5f, 16.1f, 4.1f, 17.5f, 4.5f)
                moveTo(6f, 20f); lineTo(18f, 20f)
            }
        }.build()
    }

    val PrayerIsha: ImageVector by lazy {
        ImageVector.Builder("PrayerIsha", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(14.5f, 4.5f)
                curveTo(9.8f, 5.2f, 8.2f, 11.4f, 11.2f, 15.6f)
                curveTo(13.2f, 18.4f, 16.9f, 19.3f, 19.5f, 18.2f)
                curveTo(16.2f, 21f, 10.6f, 20.6f, 7.6f, 17.4f)
                curveTo(4.5f, 14f, 4.8f, 8.6f, 8.2f, 5.6f)
                curveTo(10f, 4f, 12.4f, 3.7f, 14.5f, 4.5f)
                close()
                // Stars
                moveTo(18f, 6.2f); lineTo(18f, 8.8f)
                moveTo(16.7f, 7.5f); lineTo(19.3f, 7.5f)
            }
        }.build()
    }

    // Balance Scale for Zakat & Sharia Calculators
    val ZakatBalance: ImageVector by lazy {
        ImageVector.Builder("ZakatBalance", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 3.5f); lineTo(12f, 20.5f)
                moveTo(7.5f, 20.5f); lineTo(16.5f, 20.5f)
                moveTo(4.5f, 7f); lineTo(19.5f, 7f)
                // Left pan
                moveTo(4.5f, 7f); lineTo(3f, 13f); lineTo(7.5f, 13f); close()
                moveTo(3f, 13f); curveTo(3.5f, 15.3f, 7f, 15.3f, 7.5f, 13f)
                // Right pan
                moveTo(19.5f, 7f); lineTo(16.5f, 13f); lineTo(21f, 13f); close()
                moveTo(16.5f, 13f); curveTo(17f, 15.3f, 20.5f, 15.3f, 21f, 13f)
            }
        }.build()
    }

    // Support & Hospitality Icon
    val SupportCrescent: ImageVector by lazy {
        ImageVector.Builder("SupportCrescent", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(4f, 6f)
                curveTo(4f, 4.6f, 5.2f, 3.5f, 6.8f, 3.5f)
                lineTo(17.2f, 3.5f)
                curveTo(18.8f, 3.5f, 20f, 4.6f, 20f, 6f)
                lineTo(20f, 14f)
                curveTo(20f, 15.4f, 18.8f, 16.5f, 17.2f, 16.5f)
                lineTo(10f, 16.5f)
                lineTo(6f, 20.2f)
                lineTo(6f, 16.5f)
                curveTo(4.8f, 16.2f, 4f, 15.2f, 4f, 14f)
                close()
                // Crescent mark inside speech frame
                moveTo(13.2f, 7.2f)
                curveTo(11f, 7.7f, 10.6f, 11.4f, 13.2f, 12.6f)
                curveTo(11.3f, 13.2f, 9.2f, 12f, 9.2f, 9.9f)
                curveTo(9.2f, 7.8f, 11.3f, 6.6f, 13.2f, 7.2f)
            }
        }.build()
    }

    // Bottom Navigation / Rail semantic pairs (Filled, Outlined)
    fun navIcons(tabIndex: Int): Pair<ImageVector, ImageVector> = when (tabIndex) {
        0 -> NavPrayerFilled to NavPrayerOutlined
        1 -> NavQuranFilled to NavQuranOutlined
        2 -> NavDhikrFilled to NavDhikrOutlined
        3 -> NavKnowledgeFilled to NavKnowledgeOutlined
        else -> NavToolsFilled to NavToolsOutlined
    }

    // All 12 Adhkar Encyclopedia Categories
    fun iconForAdhkarCategory(categoryId: String): ImageVector =
        when (AdhkarCategoryMeta.fromId(categoryId)) {
            AdhkarCategoryMeta.MORNING -> PrayerDawn
            AdhkarCategoryMeta.EVENING -> PrayerMaghrib
            AdhkarCategoryMeta.AFTER_PRAYER -> Icons.Rounded.CheckCircle
            AdhkarCategoryMeta.SLEEP -> PrayerIsha
            AdhkarCategoryMeta.WAKING_UP -> Icons.Rounded.Alarm
            AdhkarCategoryMeta.MOSQUE -> NavPrayerOutlined
            AdhkarCategoryMeta.TRAVEL -> Icons.Rounded.Flight
            AdhkarCategoryMeta.HOME_FOOD -> Icons.Rounded.Home
            AdhkarCategoryMeta.RUQYAH -> Icons.Rounded.HealthAndSafety
            AdhkarCategoryMeta.QURANIC_DUAS -> NavQuranOutlined
            AdhkarCategoryMeta.PROPHETIC_DUAS -> Icons.Rounded.Verified
            AdhkarCategoryMeta.GENERAL_DUAS -> Icons.Rounded.VolunteerActivism
        }

    // Prayer time icons (Fajr -> Isha)
    fun iconForPrayer(prayerKey: String): ImageVector = when (prayerKey.lowercase()) {
        "fajr" -> PrayerDawn
        "dhuhr" -> PrayerZenith
        "asr" -> PrayerAsr
        "maghrib" -> PrayerMaghrib
        "isha" -> PrayerIsha
        else -> NavPrayerOutlined
    }

    // Per-prayer Adhan alert mode icons
    fun iconForAdhanMode(mode: AdhanAlertMode): ImageVector = when (mode) {
        AdhanAlertMode.FULL_ADHAN -> MinaretAdhan
        AdhanAlertMode.TAKBIR_ONLY -> Icons.Rounded.NotificationsActive
        AdhanAlertMode.GENTLE_CHIME -> Icons.Rounded.MusicNote
        AdhanAlertMode.SILENT -> Icons.Rounded.VolumeOff
    }

    // Semantic Icons for Quick Actions, Mushaf, Knowledge & Tools
    val Qibla: ImageVector = QiblaCompass
    val MethodTune: ImageVector = NavToolsOutlined
    val Guides: ImageVector = NavQuranOutlined
    val RakahTimer: ImageVector = Icons.Rounded.Timer
    val KhushuStar: ImageVector = IslamicKhatamStar
    val AdhanVoice: ImageVector = MinaretAdhan
    val MushafIndex: ImageVector = Icons.AutoMirrored.Rounded.List
    val Search: ImageVector = Icons.Rounded.Search
    val Bookmark: ImageVector = Icons.Rounded.Bookmark
    val Note: ImageVector = Icons.Rounded.EditNote
    val AiSpark: ImageVector = IslamicKhatamStar
    val AiQuiz: ImageVector = Icons.Rounded.Quiz
    val Language: ImageVector = Icons.Rounded.Language
    val ThemePalette: ImageVector = Icons.Rounded.Palette
    val Calculators: ImageVector = ZakatBalance
    val Privacy: ImageVector = Icons.Rounded.PrivacyTip
    val Settings: ImageVector = NavToolsOutlined
    val ScholarBook: ImageVector = NavKnowledgeOutlined
    val AdminShield: ImageVector = Icons.Rounded.AdminPanelSettings
    val BroadcastBanner: ImageVector = MihrabArch
    val DatabaseBackup: ImageVector = Icons.Rounded.Backup
    val FeatureFlags: ImageVector = Icons.Rounded.Flag
    val UsersManager: ImageVector = Icons.Rounded.Group

    val selectableAdhkarIconNames: List<String> = listOf(
        "WbSunny",
        "NightsStay",
        "CheckCircle",
        "Bedtime",
        "Alarm",
        "Mosque",
        "Flight",
        "Home",
        "HealthAndSafety",
        "AutoStories",
        "Verified",
        "VolunteerActivism",
        "TasbihBeads",
        "MihrabArch",
        "KaabaCube",
        "AiSpark"
    )

    fun iconForAdhkarItem(iconName: String, categoryId: String): ImageVector {
        return when (iconName.trim().lowercase()) {
            "wbsunny", "sun" -> PrayerZenith
            "nightsstay", "moon" -> PrayerMaghrib
            "checkcircle", "check-circle" -> Icons.Rounded.CheckCircle
            "bedtime", "sleep" -> PrayerIsha
            "alarm", "sunrise" -> Icons.Rounded.Alarm
            "mosque" -> NavPrayerOutlined
            "flight", "plane" -> Icons.Rounded.Flight
            "home" -> Icons.Rounded.Home
            "healthandsafety", "shield" -> Icons.Rounded.HealthAndSafety
            "autostories", "book-open" -> NavQuranOutlined
            "verified", "award" -> Icons.Rounded.Verified
            "volunteeractivism", "heart" -> Icons.Rounded.VolunteerActivism
            "tasbihbeads", "tasbih" -> TasbihBeads
            "mihrabarch", "mihrab" -> MihrabArch
            "kaabacube", "kaaba" -> KaabaCube
            "aispark", "sparkles" -> IslamicKhatamStar
            else -> iconForAdhkarCategory(categoryId)
        }
    }
}
