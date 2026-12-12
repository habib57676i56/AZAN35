package com.example.ui.icons

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Backup
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Search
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
 * Bespoke, unmistakable architectural Islamic vector iconography for Mihrab.
 * Every navigation destination, prayer window, Quran tool, Adhkar category,
 * Sharia calculator, and theme/device setting uses a dedicated handcrafted vector
 * with crisp, self-explanatory silhouettes so users immediately recognize every action.
 */
object MihrabIcons {

    // -------------------------------------------------------------------------
    // 1. Bottom Navigation Bar Icons (Bold Filled Active + Crisp Outlined Idle)
    // -------------------------------------------------------------------------

    // Tab 0 — Prayer: Iconic Mosque Dome + Tall Minaret + Crescent Finial + Mihrab Gate
    val NavPrayerFilled: ImageVector by lazy {
        ImageVector.Builder("NavPrayerFilled", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd
            ) {
                // Main Mosque Dome
                moveTo(10.2f, 4.6f)
                curveTo(6.9f, 6.2f, 5f, 8.8f, 5f, 11.8f)
                lineTo(15.4f, 11.8f)
                curveTo(15.4f, 8.8f, 13.5f, 6.2f, 10.2f, 4.6f)
                close()
                // Mosque Prayer Hall with Hollowed Arched Gate
                moveTo(3.2f, 12.8f)
                lineTo(17f, 12.8f)
                lineTo(17f, 21f)
                lineTo(12.3f, 21f)
                lineTo(12.3f, 17.6f)
                curveTo(12.3f, 16.2f, 11.4f, 15.3f, 10.2f, 14.8f)
                curveTo(9f, 15.3f, 8.1f, 16.2f, 8.1f, 17.6f)
                lineTo(8.1f, 21f)
                lineTo(3.2f, 21f)
                close()
                // Tall Right Minaret Tower
                moveTo(18.2f, 8.8f)
                lineTo(20.8f, 8.8f)
                lineTo(21.1f, 21f)
                lineTo(17.9f, 21f)
                close()
                // Minaret Spire Cap
                moveTo(19.5f, 4.8f)
                lineTo(21f, 8f)
                lineTo(18f, 8f)
                close()
            }
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round
            ) {
                // Crescent finial atop main dome
                moveTo(10.2f, 2.2f)
                lineTo(10.2f, 4.7f)
                moveTo(9f, 3.1f)
                curveTo(9.6f, 2.5f, 10.8f, 2.5f, 11.4f, 3.1f)
                // Minaret spire needle
                moveTo(19.5f, 3.2f)
                lineTo(19.5f, 5f)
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
                // Crescent finial + main mosque dome
                moveTo(10.2f, 2.2f)
                lineTo(10.2f, 4.6f)
                moveTo(10.2f, 4.6f)
                curveTo(6.9f, 6.2f, 5f, 8.8f, 5f, 12f)
                lineTo(15.4f, 12f)
                curveTo(15.4f, 8.8f, 13.5f, 6.2f, 10.2f, 4.6f)
                // Sanctuary hall + arched door
                moveTo(3.4f, 12.6f)
                lineTo(16.8f, 12.6f)
                moveTo(3.8f, 12.6f)
                lineTo(3.8f, 21f)
                lineTo(21.2f, 21f)
                moveTo(16.6f, 21f)
                lineTo(16.6f, 12.6f)
                moveTo(8.1f, 21f)
                lineTo(8.1f, 17.6f)
                curveTo(8.1f, 16.2f, 9f, 15.3f, 10.2f, 14.8f)
                curveTo(11.4f, 15.3f, 12.3f, 16.2f, 12.3f, 17.6f)
                lineTo(12.3f, 21f)
                // Right minaret
                moveTo(19.3f, 3.6f)
                lineTo(19.3f, 5.2f)
                moveTo(17.9f, 8.2f)
                lineTo(19.3f, 5.2f)
                lineTo(20.7f, 8.2f)
                close()
                moveTo(18f, 8.2f)
                lineTo(18f, 21f)
                moveTo(20.6f, 8.2f)
                lineTo(20.6f, 21f)
            }
        }.build()
    }

    // Tab 1 — Quran: Open Madinah Mushaf Book resting on Wooden X-Rehal Stand
    val NavQuranFilled: ImageVector by lazy {
        ImageVector.Builder("NavQuranFilled", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd
            ) {
                // Left Mushaf page with ruled script cutout
                moveTo(2.8f, 5f)
                curveTo(6.2f, 4f, 9.6f, 4.8f, 11.4f, 6.7f)
                lineTo(11.4f, 15.4f)
                curveTo(9.2f, 13.9f, 6f, 13.5f, 2.8f, 14.3f)
                close()
                // Right Mushaf page
                moveTo(21.2f, 5f)
                curveTo(17.8f, 4f, 14.4f, 4.8f, 12.6f, 6.7f)
                lineTo(12.6f, 15.4f)
                curveTo(14.8f, 13.9f, 18f, 13.5f, 21.2f, 14.3f)
                close()
            }
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.9f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                // Wooden X-Rehal stand legs
                moveTo(5.6f, 15.4f)
                lineTo(17.2f, 21.2f)
                moveTo(18.4f, 15.4f)
                lineTo(6.8f, 21.2f)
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
                moveTo(3f, 5.2f)
                curveTo(6.4f, 4.2f, 9.8f, 4.9f, 12f, 6.9f)
                curveTo(14.2f, 4.9f, 17.6f, 4.2f, 21f, 5.2f)
                lineTo(21f, 14.3f)
                curveTo(17.7f, 13.5f, 14.4f, 14.1f, 12f, 15.7f)
                curveTo(9.6f, 14.1f, 6.3f, 13.5f, 3f, 14.3f)
                close()
                moveTo(12f, 6.9f)
                lineTo(12f, 15.7f)
                // Page script lines
                moveTo(5.6f, 8.6f); lineTo(9.2f, 9.1f)
                moveTo(5.6f, 11.2f); lineTo(9.2f, 11.7f)
                moveTo(14.8f, 9.1f); lineTo(18.4f, 8.6f)
                moveTo(14.8f, 11.7f); lineTo(18.4f, 11.2f)
                // Rehal Stand
                moveTo(5.8f, 15.5f)
                lineTo(17f, 21.2f)
                moveTo(18.2f, 15.5f)
                lineTo(7f, 21.2f)
            }
        }.build()
    }

    // Tab 2 — Dhikr: Unmistakable Beaded Tasbih Loop + Shaheed Crown Bead & Tassel
    val NavDhikrFilled: ImageVector by lazy {
        ImageVector.Builder("NavDhikrFilled", 24.dp, 24.dp, 24f, 24f).apply {
            val beadCenters = listOf(
                12f to 3.8f,
                15.5f to 4.8f,
                18f to 7.5f,
                18.7f to 11f,
                17.6f to 14.4f,
                14.9f to 16.7f,
                9.1f to 16.7f,
                6.4f to 14.4f,
                5.3f to 11f,
                6f to 7.5f,
                8.5f to 4.8f
            )
            beadCenters.forEach { (cx, cy) ->
                path(fill = SolidColor(Color.Black)) {
                    moveTo(cx, cy - 1.4f)
                    arcTo(1.4f, 1.4f, 0f, true, true, cx - 0.01f, cy - 1.4f)
                    close()
                }
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 16.2f)
                arcTo(1.75f, 1.75f, 0f, true, true, 11.99f, 16.2f)
                close()
            }
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.9f,
                strokeLineCap = StrokeCap.Round
            ) {
                moveTo(12f, 18.9f); lineTo(12f, 22.2f)
                moveTo(10.3f, 21.7f); lineTo(12f, 19.6f); lineTo(13.7f, 21.7f)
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
                moveTo(12f, 3.6f)
                curveTo(16.4f, 3.6f, 19f, 6.8f, 19f, 10.6f)
                curveTo(19f, 14.3f, 15.9f, 17.2f, 12f, 17.2f)
                curveTo(8.1f, 17.2f, 5f, 14.3f, 5f, 10.6f)
                curveTo(5f, 6.8f, 7.6f, 3.6f, 12f, 3.6f)
                close()
                moveTo(12f, 17.2f); lineTo(12f, 22f)
                moveTo(10.3f, 21.5f); lineTo(12f, 19.4f); lineTo(13.7f, 21.5f)
            }
            // Cardinal bead markers so even outlined clearly reads as Prayer Beads
            listOf(12f to 3.6f, 18.9f to 10.6f, 5.1f to 10.6f, 12f to 17.1f).forEach { (cx, cy) ->
                path(fill = SolidColor(Color.Black)) {
                    moveTo(cx, cy - 1.35f)
                    arcTo(1.35f, 1.35f, 0f, true, true, cx - 0.01f, cy - 1.35f)
                    close()
                }
            }
        }.build()
    }

    // Tab 3 — Knowledge & Calendar: Illuminated Fanous Qandil Lantern with Rays
    val NavKnowledgeFilled: ImageVector by lazy {
        ImageVector.Builder("NavKnowledgeFilled", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round
            ) {
                moveTo(12f, 2f); lineTo(12f, 4.4f)
                moveTo(7.2f, 21.5f); lineTo(16.8f, 21.5f)
                moveTo(3.4f, 12f); lineTo(5.3f, 12f)
                moveTo(18.7f, 12f); lineTo(20.6f, 12f)
                moveTo(5f, 7.2f); lineTo(6.4f, 8.2f)
                moveTo(19f, 7.2f); lineTo(17.6f, 8.2f)
            }
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(12f, 4.2f)
                lineTo(16.5f, 7.6f)
                lineTo(15.3f, 17.8f)
                lineTo(16.6f, 19.7f)
                lineTo(7.4f, 19.7f)
                lineTo(8.7f, 17.8f)
                lineTo(7.5f, 7.6f)
                close()
                moveTo(12f, 9f)
                curveTo(10.5f, 10.8f, 10.4f, 12.9f, 12f, 15.1f)
                curveTo(13.6f, 12.9f, 13.5f, 10.8f, 12f, 9f)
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
                moveTo(12f, 2f); lineTo(12f, 4.2f)
                moveTo(12f, 4.2f)
                lineTo(16.4f, 7.6f)
                lineTo(15.3f, 17.8f)
                lineTo(16.6f, 19.8f)
                lineTo(7.4f, 19.8f)
                lineTo(8.7f, 17.8f)
                lineTo(7.6f, 7.6f)
                close()
                moveTo(7.8f, 7.6f); lineTo(16.2f, 7.6f)
                moveTo(12f, 9.5f)
                curveTo(10.7f, 11f, 10.7f, 13.3f, 12f, 15f)
                curveTo(13.3f, 13.3f, 13.3f, 11f, 12f, 9.5f)
                moveTo(7.2f, 21.5f); lineTo(16.8f, 21.5f)
                moveTo(3.6f, 12f); lineTo(5.4f, 12f)
                moveTo(18.6f, 12f); lineTo(20.4f, 12f)
            }
        }.build()
    }

    // Tab 4 — Tools & Settings: 8-Pointed Islamic Astrolabe Precision Gear Rosette
    // Universally legible as "Tools & Settings" while preserving authentic 8-point geometry!
    val NavToolsFilled: ImageVector by lazy {
        ImageVector.Builder("NavToolsFilled", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd
            ) {
                // Rosette gear outer star silhouette (8-pointed)
                moveTo(12f, 2.2f)
                lineTo(13.8f, 4.5f)
                lineTo(16.8f, 3.6f)
                lineTo(17.1f, 6.6f)
                lineTo(20.4f, 7.2f)
                lineTo(19.5f, 10.2f)
                lineTo(21.8f, 12f)
                lineTo(19.5f, 13.8f)
                lineTo(20.4f, 16.8f)
                lineTo(17.1f, 17.4f)
                lineTo(16.8f, 20.4f)
                lineTo(13.8f, 19.5f)
                lineTo(12f, 21.8f)
                lineTo(10.2f, 19.5f)
                lineTo(7.2f, 20.4f)
                lineTo(6.9f, 17.4f)
                lineTo(3.6f, 16.8f)
                lineTo(4.5f, 13.8f)
                lineTo(2.2f, 12f)
                lineTo(4.5f, 10.2f)
                lineTo(3.6f, 7.2f)
                lineTo(6.9f, 6.6f)
                lineTo(7.2f, 3.6f)
                lineTo(10.2f, 4.5f)
                close()
                // Center circular axle cutout
                moveTo(12f, 8.2f)
                arcTo(3.8f, 3.8f, 0f, true, false, 12.01f, 8.2f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 10.5f)
                arcTo(1.5f, 1.5f, 0f, true, true, 11.99f, 10.5f)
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
                moveTo(12f, 2.5f)
                lineTo(13.7f, 4.7f)
                lineTo(16.6f, 3.9f)
                lineTo(17f, 6.7f)
                lineTo(20.1f, 7.4f)
                lineTo(19.3f, 10.3f)
                lineTo(21.5f, 12f)
                lineTo(19.3f, 13.7f)
                lineTo(20.1f, 16.6f)
                lineTo(17f, 17.3f)
                lineTo(16.6f, 20.1f)
                lineTo(13.7f, 19.3f)
                lineTo(12f, 21.5f)
                lineTo(10.3f, 19.3f)
                lineTo(7.4f, 20.1f)
                lineTo(7f, 17.3f)
                lineTo(3.9f, 16.6f)
                lineTo(4.7f, 13.7f)
                lineTo(2.5f, 12f)
                lineTo(4.7f, 10.3f)
                lineTo(3.9f, 7.4f)
                lineTo(7f, 6.7f)
                lineTo(7.4f, 3.9f)
                lineTo(10.3f, 4.7f)
                close()
                moveTo(12f, 8.7f)
                arcTo(3.3f, 3.3f, 0f, true, true, 11.99f, 8.7f)
                close()
            }
        }.build()
    }

    // -------------------------------------------------------------------------
    // 2. Immediately Recognizable Sacred & Architectural Feature Icons
    // -------------------------------------------------------------------------

    // Pointed Mihrab Arch + Hanging Lantern Silhouette
    val MihrabArch: ImageVector by lazy {
        ImageVector.Builder("MihrabArch", 24.dp, 24.dp, 24f, 24f).apply {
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
                moveTo(12f, 6f); lineTo(12f, 10.2f)
                moveTo(10.5f, 12f); lineTo(13.5f, 12f); lineTo(12.8f, 14.5f); lineTo(11.2f, 14.5f); close()
            }
        }.build()
    }

    val TasbihBeads: ImageVector by lazy { NavDhikrOutlined }

    // Unmistakable Holy Kaaba Cube with Kiswah Golden Belt Band & Door
    val KaabaCube: ImageVector by lazy {
        ImageVector.Builder("KaabaCube", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.85f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 2.5f)
                lineTo(20f, 6.7f)
                lineTo(20f, 17.3f)
                lineTo(12f, 21.5f)
                lineTo(4f, 17.3f)
                lineTo(4f, 6.7f)
                close()
                moveTo(4f, 6.7f); lineTo(12f, 10.9f); lineTo(20f, 6.7f)
                moveTo(12f, 10.9f); lineTo(12f, 21.5f)
                // Kiswah horizontal Hizam belt
                moveTo(4f, 9.8f); lineTo(12f, 14f); lineTo(20f, 9.8f)
                // Bab al-Kaaba door on right face
                moveTo(14.7f, 19.8f); lineTo(14.7f, 15.2f); lineTo(17f, 14f); lineTo(17f, 18.6f)
            }
        }.build()
    }

    // Astrolabe Qibla Compass with Hanging Crown & Diamond Needle
    val QiblaCompass: ImageVector by lazy {
        ImageVector.Builder("QiblaCompass", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 3.4f)
                arcTo(8.6f, 8.6f, 0f, true, true, 11.99f, 3.4f)
                close()
                moveTo(10.3f, 2f); lineTo(13.7f, 2f)
                moveTo(15.6f, 8.4f)
                lineTo(13.3f, 13.3f)
                lineTo(8.4f, 15.6f)
                lineTo(10.7f, 10.7f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(15.6f, 8.4f)
                lineTo(13.3f, 13.3f)
                lineTo(10.7f, 10.7f)
                close()
            }
        }.build()
    }

    // GPS Location Teardrop Pin with Center Sight
    val PinLocation: ImageVector by lazy {
        ImageVector.Builder("PinLocation", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.85f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 21.2f)
                curveTo(12f, 21.2f, 18.4f, 14.5f, 18.4f, 9.6f)
                curveTo(18.4f, 5.9f, 15.5f, 3f, 12f, 3f)
                curveTo(8.5f, 3f, 5.6f, 5.9f, 5.6f, 9.6f)
                curveTo(5.6f, 14.5f, 12f, 21.2f, 12f, 21.2f)
                close()
                moveTo(12f, 7.2f)
                arcTo(2.4f, 2.4f, 0f, true, true, 11.99f, 7.2f)
                close()
            }
        }.build()
    }

    // Minaret Spire + Acoustic Sound Arcs (Adhan Voice)
    val MinaretAdhan: ImageVector by lazy {
        ImageVector.Builder("MinaretAdhan", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(8.8f, 2.4f); lineTo(8.8f, 4.2f)
                moveTo(6.3f, 8.4f)
                curveTo(6.3f, 6.2f, 7.4f, 4.7f, 8.8f, 4.2f)
                curveTo(10.2f, 4.7f, 11.3f, 6.2f, 11.3f, 8.4f)
                moveTo(5.2f, 9.1f); lineTo(12.4f, 9.1f)
                moveTo(6.3f, 9.1f); lineTo(6.3f, 21f); lineTo(11.3f, 21f); lineTo(11.3f, 9.1f)
                moveTo(14.8f, 7.4f); curveTo(16.2f, 8.8f, 16.2f, 11.6f, 14.8f, 13f)
                moveTo(17.6f, 5.3f); curveTo(20f, 7.9f, 20f, 12.5f, 17.6f, 15.1f)
            }
        }.build()
    }

    // Bell + Sound Wave (Prayer Notifications / Takbir)
    val PrayerBell: ImageVector by lazy {
        ImageVector.Builder("PrayerBell", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 2.5f); lineTo(12f, 4.2f)
                moveTo(6.2f, 16f)
                lineTo(6.2f, 10.5f)
                curveTo(6.2f, 7.1f, 8.8f, 4.5f, 12f, 4.5f)
                curveTo(15.2f, 4.5f, 17.8f, 7.1f, 17.8f, 10.5f)
                lineTo(17.8f, 16f)
                moveTo(4.5f, 16.5f); lineTo(19.5f, 16.5f)
                moveTo(9.8f, 18.8f); curveTo(10.5f, 20.5f, 13.5f, 20.5f, 14.2f, 18.8f)
                // Active waves
                moveTo(3.5f, 8.5f); curveTo(2.5f, 9.8f, 2.5f, 12.2f, 3.5f, 13.5f)
                moveTo(20.5f, 8.5f); curveTo(21.5f, 9.8f, 21.5f, 12.2f, 20.5f, 13.5f)
            }
        }.build()
    }

    // Musical Chime Bell (Gentle Chime)
    val ChimeCrescent: ImageVector by lazy {
        ImageVector.Builder("ChimeCrescent", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(9.5f, 17.5f)
                arcTo(2.6f, 2.6f, 0f, true, true, 9.49f, 17.5f)
                moveTo(12.1f, 17.5f); lineTo(12.1f, 5.2f); lineTo(19f, 3.8f); lineTo(19f, 15f)
                moveTo(16.4f, 15f)
                arcTo(2.6f, 2.6f, 0f, true, true, 16.39f, 15f)
            }
        }.build()
    }

    // Muted Speaker (Silent Mode / Stop Adhan)
    val AdhanMuted: ImageVector by lazy {
        ImageVector.Builder("AdhanMuted", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(11f, 5.2f)
                lineTo(6.8f, 8.8f)
                lineTo(3.5f, 8.8f)
                lineTo(3.5f, 15.2f)
                lineTo(6.8f, 15.2f)
                lineTo(11f, 18.8f)
                close()
                moveTo(15.5f, 9.2f); lineTo(20.5f, 14.8f)
                moveTo(20.5f, 9.2f); lineTo(15.5f, 14.8f)
            }
        }.build()
    }

    // 8-Pointed Khatam Star & Inner Jewel (Scholar Wisdom, Tafsir, Khushu)
    val IslamicKhatamStar: ImageVector by lazy {
        ImageVector.Builder("IslamicKhatamStar", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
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
                moveTo(12f, 9.8f)
                arcTo(2.2f, 2.2f, 0f, true, true, 11.99f, 9.8f)
                close()
            }
        }.build()
    }

    // 12-Pointed Ornate Shamsa Sunburst Medallion for Asma al-Husna (99 Names)
    val NamesOfAllah99: ImageVector by lazy {
        ImageVector.Builder("NamesOfAllah99", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                // 12-ray shamsa outer
                moveTo(12f, 2f); lineTo(13.8f, 6f); lineTo(18f, 4.3f); lineTo(17.2f, 8.6f)
                lineTo(21.5f, 10.2f); lineTo(18.6f, 13.5f); lineTo(20.8f, 17.2f); lineTo(16.6f, 17.4f)
                lineTo(15.6f, 21.6f); lineTo(12f, 19.2f); lineTo(8.4f, 21.6f); lineTo(7.4f, 17.4f)
                lineTo(3.2f, 17.2f); lineTo(5.4f, 13.5f); lineTo(2.5f, 10.2f); lineTo(6.8f, 8.6f)
                lineTo(6f, 4.3f); lineTo(10.2f, 6f); close()
                // Inner luminous core circle
                moveTo(12f, 9f)
                arcTo(3f, 3f, 0f, true, true, 11.99f, 9f)
                close()
            }
        }.build()
    }

    // Two Cupped Raised Palms in Dua (Supplication, Community Dua Wall, Daily Adhkar)
    val DuaHands: ImageVector by lazy {
        ImageVector.Builder("DuaHands", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                // Left hand
                moveTo(10.6f, 20f)
                lineTo(5.2f, 16.8f)
                curveTo(3.8f, 15.8f, 3.2f, 14f, 3.8f, 12.2f)
                lineTo(5.6f, 7.6f)
                curveTo(6.2f, 6.2f, 7.8f, 6.6f, 7.6f, 8.1f)
                lineTo(7f, 11.8f)
                lineTo(9.4f, 13.2f)
                lineTo(10.8f, 16f)
                lineTo(10.8f, 20f)
                // Right hand
                moveTo(13.4f, 20f)
                lineTo(18.8f, 16.8f)
                curveTo(20.2f, 15.8f, 20.8f, 14f, 20.2f, 12.2f)
                lineTo(18.4f, 7.6f)
                curveTo(17.8f, 6.2f, 16.2f, 6.6f, 16.4f, 8.1f)
                lineTo(17f, 11.8f)
                lineTo(14.6f, 13.2f)
                lineTo(13.2f, 16f)
                lineTo(13.2f, 20f)
                // Rising Noor sparks between hands
                moveTo(12f, 3.2f); lineTo(12f, 6.4f)
                moveTo(10.2f, 4.6f); lineTo(13.8f, 4.6f)
            }
        }.build()
    }

    // Prayer Timing Icons (Dawn, Zenith, Asr Shadow, Sunset Crescent, Night Crescent)
    val PrayerDawn: ImageVector by lazy {
        ImageVector.Builder("PrayerDawn", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(3f, 17f); lineTo(21f, 17f)
                moveTo(7f, 17f); arcTo(5f, 5f, 0f, true, true, 17f, 17f)
                moveTo(12f, 4.5f); lineTo(12f, 8f)
                moveTo(5.4f, 8f); lineTo(7.4f, 10f)
                moveTo(18.6f, 8f); lineTo(16.6f, 10f)
                moveTo(7.5f, 20.4f); lineTo(16.5f, 20.4f)
            }
        }.build()
    }

    val PrayerZenith: ImageVector by lazy {
        ImageVector.Builder("PrayerZenith", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round
            ) {
                moveTo(12f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, true, true, 11.99f, 7.5f)
                close()
                moveTo(12f, 2.4f); lineTo(12f, 4.5f)
                moveTo(12f, 19.5f); lineTo(12f, 21.6f)
                moveTo(2.4f, 12f); lineTo(4.5f, 12f)
                moveTo(19.5f, 12f); lineTo(21.6f, 12f)
                moveTo(5.2f, 5.2f); lineTo(6.7f, 6.7f)
                moveTo(17.3f, 17.3f); lineTo(18.8f, 18.8f)
                moveTo(18.8f, 5.2f); lineTo(17.3f, 6.7f)
                moveTo(6.7f, 17.3f); lineTo(5.2f, 18.8f)
            }
        }.build()
    }

    val PrayerAsr: ImageVector by lazy {
        ImageVector.Builder("PrayerAsr", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(16f, 6.4f)
                arcTo(3.2f, 3.2f, 0f, true, true, 15.99f, 6.4f)
                close()
                moveTo(16f, 3.2f); lineTo(16f, 4.2f)
                moveTo(20.6f, 9.6f); lineTo(21.6f, 9.6f)
                moveTo(10.8f, 9.6f); lineTo(9.8f, 9.6f)
                moveTo(3.4f, 19.5f); lineTo(20.6f, 19.5f)
                moveTo(9f, 12.8f); lineTo(9f, 19.5f)
                moveTo(9f, 19.5f); lineTo(3.8f, 19.5f)
            }
        }.build()
    }

    val PrayerMaghrib: ImageVector by lazy {
        ImageVector.Builder("PrayerMaghrib", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(3.4f, 16.5f); lineTo(20.6f, 16.5f)
                moveTo(7.4f, 16.5f); arcTo(4.6f, 4.6f, 0f, true, true, 16.6f, 16.5f)
                moveTo(17.5f, 4.4f)
                curveTo(15.8f, 5f, 15.6f, 7.6f, 17.5f, 8.3f)
                curveTo(16f, 8.7f, 14.2f, 7.8f, 14.2f, 6.4f)
                curveTo(14.2f, 5f, 16f, 4f, 17.5f, 4.4f)
                moveTo(6f, 20f); lineTo(18f, 20f)
            }
        }.build()
    }

    val PrayerIsha: ImageVector by lazy {
        ImageVector.Builder("PrayerIsha", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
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
                moveTo(18f, 6.2f); lineTo(18f, 8.8f)
                moveTo(16.7f, 7.5f); lineTo(19.3f, 7.5f)
            }
        }.build()
    }

    // Luminous Full Moon with Stars (White Days ١٣-١٥ & Tahajjud)
    val WhiteDaysMoon: ImageVector by lazy {
        ImageVector.Builder("WhiteDaysMoon", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round
            ) {
                moveTo(12f, 5f)
                arcTo(7f, 7f, 0f, true, true, 11.99f, 5f)
                close()
                // Soft inner glow arcs
                moveTo(9.5f, 8.5f); curveTo(10.8f, 7.7f, 12.8f, 7.7f, 14.2f, 8.8f)
                // Surrounding 3 stars
                moveTo(4.2f, 5.4f); lineTo(4.2f, 7.6f); moveTo(3.1f, 6.5f); lineTo(5.3f, 6.5f)
                moveTo(19.8f, 5.4f); lineTo(19.8f, 7.6f); moveTo(18.7f, 6.5f); lineTo(20.9f, 6.5f)
                moveTo(19.5f, 17.2f); lineTo(19.5f, 19f); moveTo(18.6f, 18.1f); lineTo(20.4f, 18.1f)
            }
        }.build()
    }

    // Hijri Calendar with Crescent Badge inside frame
    val HijriCalendar: ImageVector by lazy {
        ImageVector.Builder("HijriCalendar", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(4f, 6f); lineTo(20f, 6f); lineTo(20f, 20.5f); lineTo(4f, 20.5f); close()
                moveTo(8f, 3.2f); lineTo(8f, 6.4f)
                moveTo(16f, 3.2f); lineTo(16f, 6.4f)
                moveTo(4f, 9.6f); lineTo(20f, 9.6f)
                // Crescent inside calendar body
                moveTo(13.6f, 12f)
                curveTo(11.3f, 12.4f, 10.6f, 15.8f, 13.6f, 17.4f)
                curveTo(11.4f, 18.2f, 8.9f, 16.9f, 8.9f, 14.7f)
                curveTo(8.9f, 12.4f, 11.4f, 11.2f, 13.6f, 12f)
            }
        }.build()
    }

    // Al-Musammi' Studio Microphone + Sound Waves
    val RecitationMic: ImageVector by lazy {
        ImageVector.Builder("RecitationMic", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 3.2f)
                curveTo(13.8f, 3.2f, 15.2f, 4.6f, 15.2f, 6.4f)
                lineTo(15.2f, 11.4f)
                curveTo(15.2f, 13.2f, 13.8f, 14.6f, 12f, 14.6f)
                curveTo(10.2f, 14.6f, 8.8f, 13.2f, 8.8f, 11.4f)
                lineTo(8.8f, 6.4f)
                curveTo(8.8f, 4.6f, 10.2f, 3.2f, 12f, 3.2f)
                close()
                moveTo(6.2f, 11.2f)
                curveTo(6.2f, 14.6f, 8.8f, 17.2f, 12f, 17.2f)
                curveTo(15.2f, 17.2f, 17.8f, 14.6f, 17.8f, 11.2f)
                moveTo(12f, 17.2f); lineTo(12f, 20.8f)
                moveTo(8.5f, 20.8f); lineTo(15.5f, 20.8f)
                // Waves
                moveTo(19f, 7.2f); curveTo(20.6f, 8.8f, 20.6f, 11.8f, 19f, 13.4f)
            }
        }.build()
    }

    // Khatmah Completion Bookmark Seal with Checkmark
    val KhatmahSeal: ImageVector by lazy {
        ImageVector.Builder("KhatmahSeal", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(6f, 3.5f); lineTo(18f, 3.5f); lineTo(18f, 20.8f); lineTo(12f, 17f); lineTo(6f, 20.8f); close()
                moveTo(9.2f, 10.6f); lineTo(11.1f, 12.6f); lineTo(15f, 8.6f)
            }
        }.build()
    }

    // Al-Noorania Pronunciation & Letters Icon (Open Sound Wave + Arabic Alef/Vowels)
    val NooraniaVoice: ImageVector by lazy {
        ImageVector.Builder("NooraniaVoice", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                // Calligraphy Alif + Fathah vowel mark on left
                moveTo(7.4f, 7.8f); lineTo(7.4f, 16.8f)
                moveTo(5.6f, 5.2f); lineTo(9.2f, 4f)
                // Acoustic rings
                moveTo(12f, 8.2f); curveTo(14f, 9.8f, 14f, 14.2f, 12f, 15.8f)
                moveTo(15.2f, 6f); curveTo(18.2f, 8.8f, 18.2f, 15.2f, 15.2f, 18f)
                moveTo(18.4f, 4f); curveTo(21.8f, 8f, 21.8f, 16f, 18.4f, 20f)
            }
        }.build()
    }

    // Islamic Video Dome Player (Arched Frame + Play Triangle)
    val IslamicVideos: ImageVector by lazy {
        ImageVector.Builder("IslamicVideos", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(3.5f, 9.5f)
                curveTo(3.5f, 6f, 7f, 4f, 12f, 4f)
                curveTo(17f, 4f, 20.5f, 6f, 20.5f, 9.5f)
                lineTo(20.5f, 19.5f)
                lineTo(3.5f, 19.5f)
                close()
                // Crisp Play Triangle centered inside arch
                moveTo(10.2f, 9.5f); lineTo(15.8f, 12.6f); lineTo(10.2f, 15.7f); close()
            }
        }.build()
    }

    // Rak'ah Focus & Stopwatch Timer Dial
    val RakahClock: ImageVector by lazy {
        ImageVector.Builder("RakahClock", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(10f, 2.5f); lineTo(14f, 2.5f)
                moveTo(12f, 5.2f); arcTo(7.8f, 7.8f, 0f, true, true, 11.99f, 5.2f); close()
                moveTo(12f, 8.8f); lineTo(12f, 13.2f); lineTo(15.2f, 15f)
            }
        }.build()
    }

    // Balance Scale for Zakat & Sharia Calculators
    val ZakatBalance: ImageVector by lazy {
        ImageVector.Builder("ZakatBalance", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 3.5f); lineTo(12f, 20.5f)
                moveTo(7.5f, 20.5f); lineTo(16.5f, 20.5f)
                moveTo(4.5f, 7f); lineTo(19.5f, 7f)
                moveTo(4.5f, 7f); lineTo(3f, 13f); lineTo(7.5f, 13f); close()
                moveTo(3f, 13f); curveTo(3.5f, 15.3f, 7f, 15.3f, 7.5f, 13f)
                moveTo(19.5f, 7f); lineTo(16.5f, 13f); lineTo(21f, 13f); close()
                moveTo(16.5f, 13f); curveTo(17f, 15.3f, 20.5f, 15.3f, 21f, 13f)
            }
        }.build()
    }

    // Clear Water Droplet with Reflection (Wudu Conservation)
    val WaterDropPure: ImageVector by lazy {
        ImageVector.Builder("WaterDropPure", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.85f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 2.8f)
                curveTo(12f, 2.8f, 5.5f, 10.2f, 5.5f, 14.5f)
                curveTo(5.5f, 18.2f, 8.4f, 21f, 12f, 21f)
                curveTo(15.6f, 21f, 18.5f, 18.2f, 18.5f, 14.5f)
                curveTo(18.5f, 10.2f, 12f, 2.8f, 12f, 2.8f)
                close()
                moveTo(9f, 14.6f); curveTo(9f, 16.5f, 10.2f, 17.8f, 12f, 18f)
            }
        }.build()
    }

    // AR Camera with Sight Ring
    val ArCameraSight: ImageVector by lazy {
        ImageVector.Builder("ArCameraSight", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(4f, 7.5f); lineTo(8f, 7.5f); lineTo(9.5f, 5f); lineTo(14.5f, 5f); lineTo(16f, 7.5f)
                lineTo(20f, 7.5f); lineTo(20f, 19.5f); lineTo(4f, 19.5f); close()
                moveTo(12f, 10f); arcTo(3.5f, 3.5f, 0f, true, true, 11.99f, 10f); close()
            }
        }.build()
    }

    // Mosque City Skyline (Quick City Selection)
    val CityDome: ImageVector by lazy {
        ImageVector.Builder("CityDome", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(3.5f, 20.5f); lineTo(20.5f, 20.5f)
                moveTo(4.5f, 20.5f); lineTo(4.5f, 10.5f); lineTo(9.5f, 10.5f); lineTo(9.5f, 20.5f)
                moveTo(10.5f, 20.5f); lineTo(10.5f, 7f); lineTo(15.5f, 4.5f); lineTo(19.5f, 7f); lineTo(19.5f, 20.5f)
                moveTo(13.5f, 10.5f); lineTo(16.5f, 10.5f)
                moveTo(13.5f, 14f); lineTo(16.5f, 14f)
            }
        }.build()
    }

    // Pointed Padlock (Privacy / Trust)
    val SanctuaryLock: ImageVector by lazy {
        ImageVector.Builder("SanctuaryLock", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.85f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(8f, 10.5f); lineTo(8f, 7.5f)
                curveTo(8f, 5f, 9.8f, 3.2f, 12f, 3.2f)
                curveTo(14.2f, 3.2f, 16f, 5f, 16f, 7.5f)
                lineTo(16f, 10.5f)
                moveTo(5.2f, 10.5f); lineTo(18.8f, 10.5f); lineTo(18.8f, 20.5f); lineTo(5.2f, 20.5f); close()
                moveTo(12f, 14.2f); lineTo(12f, 17f)
            }
        }.build()
    }

    // Theme Auto Half-Circle Sun/Moon
    val ThemeAutoHalf: ImageVector by lazy {
        ImageVector.Builder("ThemeAutoHalf", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f
            ) {
                moveTo(12f, 3.5f); arcTo(8.5f, 8.5f, 0f, true, true, 11.99f, 3.5f); close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 3.5f); arcTo(8.5f, 8.5f, 0f, false, true, 12f, 20.5f); close()
            }
        }.build()
    }

    // 4-Diamond Lattice Grid (Home Shortcuts)
    val ShortcutsTiles: ImageVector by lazy {
        ImageVector.Builder("ShortcutsTiles", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.75f,
                strokeLineJoin = StrokeJoin.Round
            ) {
                // Top-left box
                moveTo(4f, 4f); lineTo(10.5f, 4f); lineTo(10.5f, 10.5f); lineTo(4f, 10.5f); close()
                // Top-right box
                moveTo(13.5f, 4f); lineTo(20f, 4f); lineTo(20f, 10.5f); lineTo(13.5f, 10.5f); close()
                // Bottom-left box
                moveTo(4f, 13.5f); lineTo(10.5f, 13.5f); lineTo(10.5f, 20f); lineTo(4f, 20f); close()
                // Bottom-right diamond
                moveTo(16.75f, 12.8f); lineTo(20.6f, 16.75f); lineTo(16.75f, 20.6f); lineTo(12.8f, 16.75f); close()
            }
        }.build()
    }

    // Export Vault Arrow Down
    val ExportVault: ImageVector by lazy {
        ImageVector.Builder("ExportVault", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.85f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 3.5f); lineTo(12f, 15.2f)
                moveTo(7.5f, 11f); lineTo(12f, 15.5f); lineTo(16.5f, 11f)
                moveTo(4.5f, 16.2f); lineTo(4.5f, 20f); lineTo(19.5f, 20f); lineTo(19.5f, 16.2f)
            }
        }.build()
    }

    // Travel & Protection Adhkar Custom Vectors
    val JourneyCompass: ImageVector by lazy {
        ImageVector.Builder("JourneyCompass", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(20.5f, 3.5f); lineTo(13.8f, 20.5f); lineTo(11f, 13f); lineTo(3.5f, 10.2f); close()
            }
        }.build()
    }

    val SanctuaryHome: ImageVector by lazy {
        ImageVector.Builder("SanctuaryHome", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(3.5f, 11f); lineTo(12f, 3.8f); lineTo(20.5f, 11f)
                moveTo(5.8f, 9.2f); lineTo(5.8f, 20.2f); lineTo(18.2f, 20.2f); lineTo(18.2f, 9.2f)
                moveTo(10f, 20.2f); lineTo(10f, 14.5f); curveTo(10f, 13.3f, 11f, 12.5f, 12f, 12.2f); curveTo(13f, 12.5f, 14f, 13.3f, 14f, 14.5f); lineTo(14f, 20.2f)
            }
        }.build()
    }

    val ProtectionShield: ImageVector by lazy {
        ImageVector.Builder("ProtectionShield", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 3f)
                lineTo(19f, 6f)
                lineTo(19f, 11.8f)
                curveTo(19f, 16.4f, 15.8f, 19.6f, 12f, 21f)
                curveTo(8.2f, 19.6f, 5f, 16.4f, 5f, 11.8f)
                lineTo(5f, 6f)
                close()
                moveTo(9.4f, 12f); lineTo(11.3f, 14f); lineTo(15f, 9.8f)
            }
        }.build()
    }

    val SunriseAlarm: ImageVector by lazy {
        ImageVector.Builder("SunriseAlarm", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 6f); arcTo(7f, 7f, 0f, true, true, 11.99f, 6f); close()
                moveTo(12f, 9.2f); lineTo(12f, 13.2f); lineTo(14.8f, 14.6f)
                moveTo(4.2f, 6.2f); lineTo(7f, 3.6f)
                moveTo(19.8f, 6.2f); lineTo(17f, 3.6f)
            }
        }.build()
    }

    val DhikrCheckSeal: ImageVector by lazy {
        ImageVector.Builder("DhikrCheckSeal", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 3.2f); arcTo(8.8f, 8.8f, 0f, true, true, 11.99f, 3.2f); close()
                moveTo(8.4f, 12.2f); lineTo(11f, 14.8f); lineTo(16f, 9.4f)
            }
        }.build()
    }

    val QuranIndexScroll: ImageVector by lazy {
        ImageVector.Builder("QuranIndexScroll", 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round
            ) {
                moveTo(4.5f, 6.5f); lineTo(6f, 6.5f)
                moveTo(9f, 6.5f); lineTo(19.5f, 6.5f)
                moveTo(4.5f, 12f); lineTo(6f, 12f)
                moveTo(9f, 12f); lineTo(19.5f, 12f)
                moveTo(4.5f, 17.5f); lineTo(6f, 17.5f)
                moveTo(9f, 17.5f); lineTo(19.5f, 17.5f)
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
            AdhkarCategoryMeta.AFTER_PRAYER -> DhikrCheckSeal
            AdhkarCategoryMeta.SLEEP -> PrayerIsha
            AdhkarCategoryMeta.WAKING_UP -> SunriseAlarm
            AdhkarCategoryMeta.MOSQUE -> NavPrayerOutlined
            AdhkarCategoryMeta.TRAVEL -> JourneyCompass
            AdhkarCategoryMeta.HOME_FOOD -> SanctuaryHome
            AdhkarCategoryMeta.RUQYAH -> ProtectionShield
            AdhkarCategoryMeta.QURANIC_DUAS -> NavQuranOutlined
            AdhkarCategoryMeta.PROPHETIC_DUAS -> NamesOfAllah99
            AdhkarCategoryMeta.GENERAL_DUAS -> DuaHands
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
        AdhanAlertMode.TAKBIR_ONLY -> PrayerBell
        AdhanAlertMode.GENTLE_CHIME -> ChimeCrescent
        AdhanAlertMode.SILENT -> AdhanMuted
    }

    // Semantic Icons across the entire app
    val Qibla: ImageVector = QiblaCompass
    val MethodTune: ImageVector = NavToolsOutlined
    val Guides: ImageVector = NavQuranOutlined
    val RakahTimer: ImageVector = RakahClock
    val KhushuStar: ImageVector = IslamicKhatamStar
    val AdhanVoice: ImageVector = MinaretAdhan
    val MushafIndex: ImageVector = QuranIndexScroll
    val Search: ImageVector = Icons.Rounded.Search
    val Bookmark: ImageVector = Icons.Rounded.Bookmark
    val Note: ImageVector = Icons.Rounded.EditNote
    val AiSpark: ImageVector = IslamicKhatamStar
    val AiQuiz: ImageVector = Icons.Rounded.Quiz
    val Language: ImageVector = Icons.Rounded.Language
    val ThemePalette: ImageVector = Icons.Rounded.Palette
    val Calculators: ImageVector = ZakatBalance
    val Privacy: ImageVector = SanctuaryLock
    val Settings: ImageVector = NavToolsOutlined
    val ScholarBook: ImageVector = NavKnowledgeOutlined
    val AdminShield: ImageVector = Icons.Rounded.AdminPanelSettings
    val BroadcastBanner: ImageVector = MihrabArch
    val DatabaseBackup: ImageVector = Icons.Rounded.Backup
    val FeatureFlags: ImageVector = Icons.Rounded.Flag
    val UsersManager: ImageVector = Icons.Rounded.Group

    /** Bespoke Mihrab architectural crown with octagonal jewel tip for Mihrab Premium */
    val PremiumCrown: ImageVector by lazy {
        ImageVector.Builder(
            name = "MihrabPremiumCrown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.0f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(3.5f, 17.5f)
                lineTo(2.5f, 8.5f)
                lineTo(7.5f, 12.0f)
                lineTo(12.0f, 5.0f)
                lineTo(16.5f, 12.0f)
                lineTo(21.5f, 8.5f)
                lineTo(20.5f, 17.5f)
                close()
                moveTo(4.5f, 20.5f)
                lineTo(19.5f, 20.5f)
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 2.2f)
                lineTo(13.2f, 3.6f)
                lineTo(12f, 5.0f)
                lineTo(10.8f, 3.6f)
                close()
                moveTo(12f, 12.0f)
                lineTo(13.4f, 13.7f)
                lineTo(12f, 15.4f)
                lineTo(10.6f, 13.7f)
                close()
            }
        }.build()
    }

    /** Crisp cloud download icon for offline Surah & Juz audio packs */
    val OfflineCloud: ImageVector by lazy {
        ImageVector.Builder(
            name = "MihrabOfflineCloud",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.0f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(7.2f, 18.0f)
                horizontalLineTo(6.5f)
                curveTo(4.0f, 18.0f, 2.2f, 16.2f, 2.2f, 13.8f)
                curveTo(2.2f, 11.7f, 3.7f, 9.9f, 5.8f, 9.6f)
                curveTo(6.6f, 6.7f, 9.2f, 4.8f, 12.2f, 4.8f)
                curveTo(15.6f, 4.8f, 18.4f, 7.2f, 18.9f, 10.5f)
                curveTo(20.6f, 11.0f, 21.8f, 12.5f, 21.8f, 14.3f)
                curveTo(21.8f, 16.4f, 20.1f, 18.0f, 18.0f, 18.0f)
                horizontalLineTo(16.8f)
                moveTo(12.0f, 11.0f)
                verticalLineTo(19.5f)
                moveTo(9.0f, 16.5f)
                lineTo(12.0f, 19.5f)
                lineTo(15.0f, 16.5f)
            }
        }.build()
    }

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
            "checkcircle", "check-circle" -> DhikrCheckSeal
            "bedtime", "sleep" -> PrayerIsha
            "alarm", "sunrise" -> SunriseAlarm
            "mosque" -> NavPrayerOutlined
            "flight", "plane" -> JourneyCompass
            "home" -> SanctuaryHome
            "healthandsafety", "shield" -> ProtectionShield
            "autostories", "book-open" -> NavQuranOutlined
            "verified", "award" -> NamesOfAllah99
            "volunteeractivism", "heart" -> DuaHands
            "tasbihbeads", "tasbih" -> TasbihBeads
            "mihrabarch", "mihrab" -> MihrabArch
            "kaabacube", "kaaba" -> KaabaCube
            "aispark", "sparkles" -> IslamicKhatamStar
            else -> iconForAdhkarCategory(categoryId)
        }
    }
}
