package com.example.ui.theme

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/**
 * Fluid spring-like easing curve matching cubic-bezier(0.22, 1, 0.36, 1)
 */
val SacredEaseOutExpo = CubicBezierEasing(0.22f, 1f, 0.36f, 1f)

/**
 * Sculpted 45° beveled Islamic architectural chamfer shape inspired by inlaid
 * Andalusian & Damascene woodwork panels.
 */
fun MihrabChamferShape(cornerCut: Dp = 15.dp): Shape = CutCornerShape(cornerCut)

/**
 * Calligraphic cartouche shape (angled hexagonal shoulders) for interactive chips,
 * time plaques, and navigation tabs.
 */
fun MihrabCartoucheShape(bevel: Dp = 11.dp): Shape = CutCornerShape(bevel)

/**
 * Pointed Islamic Mihrab Sanctuary Arch silhouette: graceful pointed ogee crest at top center,
 * beveled shoulders, and chamfered plinth corners at bottom.
 */
@Composable
fun rememberMihrabArchShape(archRise: Dp = 20.dp, bottomCut: Dp = 16.dp): Shape {
    val density = LocalDensity.current
    return remember(archRise, bottomCut, density) {
        val risePx = with(density) { archRise.toPx() }
        val cutPx = with(density) { bottomCut.toPx() }
        GenericShape { size, _ ->
            val w = size.width
            val h = size.height
            val r = min(risePx, h * 0.22f)
            val c = min(cutPx, min(w, h) * 0.16f)
            val shoulder = r * 1.45f
            moveTo(0f, shoulder)
            quadraticTo(w * 0.18f, r * 0.45f, w * 0.5f, 0f)
            quadraticTo(w * 0.82f, r * 0.45f, w, shoulder)
            lineTo(w, h - c)
            lineTo(w - c, h)
            lineTo(c, h)
            lineTo(0f, h - c)
            close()
        }
    }
}

/**
 * Ambient atmospheric canvas with deep Obsidian-Emerald gradient (Dark) or Warm Alabaster
 * luminous radial glows (Light) + faint top sanctuary cupola halo.
 */
@Composable
fun SacredAmbientCanvas(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val glass = LocalLiquidGlassPalette.current
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(glass.canvasTop, glass.canvasBottom)
                )
            )
            .drawWithContent {
                drawContent()
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(glass.ambientGlowPrimary, Color.Transparent),
                    center = Offset(size.width * 0.86f, size.height * 0.08f),
                    radius = size.width * 0.88f
                ),
                center = Offset(size.width * 0.86f, size.height * 0.08f),
                radius = size.width * 0.88f
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(glass.ambientGlowGold, Color.Transparent),
                    center = Offset(size.width * 0.14f, size.height * 0.34f),
                    radius = size.width * 0.74f
                ),
                center = Offset(size.width * 0.14f, size.height * 0.34f),
                radius = size.width * 0.74f
            )
            // Subtle centered cupola compass halo near top
            drawCircle(
                color = glass.accentGold.copy(alpha = if (glass.isDark) 0.045f else 0.06f),
                radius = size.width * 0.42f,
                center = Offset(size.width * 0.5f, size.height * 0.11f),
                style = Stroke(width = 1.dp.toPx())
            )
        }
        content()
    }
}

/**
 * Ultra-subtle procedural Islamic 8-pointed Khatam star & geometric lattice (3%–6% opacity)
 * strictly for atmospheric luxury inside Hero Cards and Mushaf frames.
 */
@Composable
fun IslamicGeometricPatternCanvas(
    modifier: Modifier = Modifier,
    tint: Color = Color.White,
    alpha: Float = 0.055f
) {
    Box(
        modifier = modifier.drawWithCache {
            val step = 64.dp.toPx()
            val strokeCol = tint.copy(alpha = alpha.coerceIn(0.02f, 0.085f))
            val cols = (size.width / step).toInt() + 2
            val rows = (size.height / step).toInt() + 2
            val rOuter = step * 0.36f
            val rInner = step * 0.16f
            val combinedPath = Path()
            val centers = ArrayList<Offset>((rows + 1) * (cols + 1))

            for (row in 0..rows) {
                for (col in 0..cols) {
                    val cx = col * step + (if (row % 2 == 1) step * 0.5f else 0f)
                    val cy = row * step
                    centers.add(Offset(cx, cy))
                    for (i in 0 until 16) {
                        val angle = (i * Math.PI / 8.0)
                        val radius = if (i % 2 == 0) rOuter else rInner
                        val px = cx + (cos(angle) * radius).toFloat()
                        val py = cy + (sin(angle) * radius).toFloat()
                        if (i == 0) combinedPath.moveTo(px, py) else combinedPath.lineTo(px, py)
                    }
                    combinedPath.close()
                }
            }
            val outerStroke = Stroke(width = 1.dp.toPx())
            val innerStroke = Stroke(width = 0.8.dp.toPx())
            val innerCircleRadius = rInner * 0.45f

            onDrawBehind {
                drawPath(path = combinedPath, color = strokeCol, style = outerStroke)
                for (c in centers) {
                    drawCircle(
                        color = strokeCol,
                        radius = innerCircleRadius,
                        center = c,
                        style = innerStroke
                    )
                }
            }
        }
    )
}

/**
 * Signature octagonal jewel medallion badge for icons across section headers,
 * prayer rows, quick shortcuts, calculators, and sanctuary badges.
 */
@Composable
fun IconMedallion(
    icon: ImageVector,
    modifier: Modifier = Modifier,
    tint: Color = MaterialTheme.colorScheme.primary,
    containerColor: Color = tint.copy(alpha = 0.14f),
    borderColor: Color? = null,
    size: Dp = 38.dp,
    iconSize: Dp = 20.dp,
    contentDescription: String? = null
) {
    val glass = LocalLiquidGlassPalette.current
    val resolvedBorder = borderColor ?: glass.accentGold.copy(alpha = 0.52f)
    val bevel = (size.value * 0.24f).dp
    Surface(
        shape = CutCornerShape(bevel),
        color = containerColor,
        border = BorderStroke(1.dp, resolvedBorder),
        modifier = modifier.size(size)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            tint.copy(alpha = 0.18f),
                            Color.Transparent
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = tint,
                modifier = Modifier.size(iconSize)
            )
        }
    }
}

/**
 * Architectural Liquid Glass Card with:
 * - Octagonal beveled chamfer silhouette (MihrabChamferShape)
 * - Gold specular crown highlight & subtle corner filigree ticks
 * - Tactile spring press scale when clickable
 */
@Composable
fun LiquidGlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = MihrabChamferShape(15.dp),
    containerColor: Color? = null,
    borderColor: Color? = null,
    elevation: Dp = 0.dp,
    onClick: (() -> Unit)? = null,
    contentPadding: Dp = 18.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    val glass = LocalLiquidGlassPalette.current
    val fill = containerColor ?: glass.glassFill
    val border = borderColor ?: glass.glassBorder

    val cardModifier = if (onClick != null) {
        val interactionSource = remember { MutableInteractionSource() }
        val pressed by interactionSource.collectIsPressedAsState()
        val scale by animateFloatAsState(
            targetValue = if (pressed) 0.975f else 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessMedium
            ),
            label = "glassScale"
        )
        modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(shape)
            .clickable(
                interactionSource = interactionSource,
                indication = androidx.compose.material3.ripple(),
                onClick = onClick
            )
    } else {
        modifier.clip(shape)
    }

    Surface(
        modifier = cardModifier,
        shape = shape,
        color = fill,
        shadowElevation = elevation,
        border = BorderStroke(1.1.dp, border)
    ) {
        Box(
            modifier = Modifier.drawWithContent {
                drawContent()
                val inset = 10.dp.toPx()
                val tick = 9.dp.toPx()
                val goldTick = glass.accentGold.copy(alpha = if (glass.isDark) 0.34f else 0.42f)
                // Specular top-edge highlight shimmer
                drawLine(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color.Transparent,
                            glass.specularHighlight,
                            Color.Transparent
                        )
                    ),
                    start = Offset(size.width * 0.10f, 1.dp.toPx()),
                    end = Offset(size.width * 0.90f, 1.dp.toPx()),
                    strokeWidth = 1.2.dp.toPx()
                )
                // Subtle corner filigree L-ticks inside chamfered frame
                if (size.width > 90f && size.height > 70f) {
                    val strokeW = 1.dp.toPx()
                    // Top-left & Top-right corner ticks
                    drawLine(goldTick, Offset(inset, inset + tick * 0.35f), Offset(inset + tick * 0.7f, inset), strokeW)
                    drawLine(goldTick, Offset(size.width - inset, inset + tick * 0.35f), Offset(size.width - inset - tick * 0.7f, inset), strokeW)
                    // Bottom-left & Bottom-right corner ticks
                    drawLine(goldTick, Offset(inset, size.height - inset - tick * 0.35f), Offset(inset + tick * 0.7f, size.height - inset), strokeW)
                    drawLine(goldTick, Offset(size.width - inset, size.height - inset - tick * 0.35f), Offset(size.width - inset - tick * 0.7f, size.height - inset), strokeW)
                }
            }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(contentPadding),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                content = content
            )
        }
    }
}

/**
 * Tactile Cartouche Glass Plaque for horizontal tabs, quick-actions & category filters.
 * Distinct hexagonal/beveled cartouche geometry with crisp color-coded icons.
 */
@Composable
fun LiquidGlassPill(
    selected: Boolean,
    onClick: () -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    activeColor: Color = MaterialTheme.colorScheme.primary
) {
    val glass = LocalLiquidGlassPalette.current
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.955f else 1f,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = 460f),
        label = "pillScale"
    )

    val bgColor by animateColorAsState(
        targetValue = if (selected) activeColor else glass.glassFill,
        animationSpec = tween(220, easing = SacredEaseOutExpo),
        label = "pillBg"
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
        animationSpec = tween(220, easing = SacredEaseOutExpo),
        label = "pillContent"
    )
    val iconTint = if (selected) contentColor else activeColor
    val borderCol = if (selected) glass.accentGold.copy(alpha = 0.82f) else glass.glassBorder

    Surface(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .height(42.dp),
        onClick = onClick,
        interactionSource = interactionSource,
        shape = MihrabCartoucheShape(11.dp),
        color = bgColor,
        border = BorderStroke(if (selected) 1.3.dp else 1.dp, borderCol)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(18.dp)
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * Architectural Sanctuary Bottom Navigation Dock with beveled top shoulders,
 * double champagne-gold & emerald cornice hairline, octagonal glowing medallion
 * behind the selected icon, and strict navigation bar inset padding.
 */
@Composable
fun FloatingLiquidGlassDock(
    items: List<Triple<String, ImageVector, ImageVector>>,
    selectedTab: Int,
    onSelectTab: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val glass = LocalLiquidGlassPalette.current
    val activeAccent = if (glass.isDark) glass.accentGold else MaterialTheme.colorScheme.primary
    val inactiveTint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.74f)
    val crownLineColor = if (glass.isDark) {
        glass.accentGold.copy(alpha = 0.42f)
    } else {
        MaterialTheme.colorScheme.primary.copy(alpha = 0.26f)
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = CutCornerShape(topStart = 20.dp, topEnd = 20.dp),
        color = glass.dockBackground,
        shadowElevation = if (glass.isDark) 18.dp else 12.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .drawWithContent {
                    drawContent()
                    // Outer gold-emerald architectural cornice line
                    drawLine(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                Color.Transparent,
                                crownLineColor,
                                glass.accentGold.copy(alpha = if (glass.isDark) 0.70f else 0.55f),
                                crownLineColor,
                                Color.Transparent
                            )
                        ),
                        start = Offset(size.width * 0.03f, 1.dp.toPx()),
                        end = Offset(size.width * 0.97f, 1.dp.toPx()),
                        strokeWidth = 1.4.dp.toPx()
                    )
                    // Subtle inner cornice line
                    drawLine(
                        color = glass.accentGold.copy(alpha = if (glass.isDark) 0.16f else 0.12f),
                        start = Offset(size.width * 0.14f, 4.dp.toPx()),
                        end = Offset(size.width * 0.86f, 4.dp.toPx()),
                        strokeWidth = 0.7.dp.toPx()
                    )
                }
                .navigationBarsPadding(),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier
                    .widthIn(max = 620.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 5.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEachIndexed { idx, (label, filledIcon, outlinedIcon) ->
                    val isSelected = selectedTab == idx
                    val interactionSource = remember { MutableInteractionSource() }
                    val pressed by interactionSource.collectIsPressedAsState()
                    val scale by animateFloatAsState(
                        targetValue = when {
                            pressed -> 0.92f
                            isSelected -> 1.06f
                            else -> 1f
                        },
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMediumLow
                        ),
                        label = "dockItemScale"
                    )
                    val liftPx by animateFloatAsState(
                        targetValue = if (isSelected) -3.5f else 0f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioNoBouncy,
                            stiffness = Spring.StiffnessMedium
                        ),
                        label = "dockLift"
                    )
                    val glowAlpha by animateFloatAsState(
                        targetValue = if (isSelected) 1f else 0f,
                        animationSpec = tween(260, easing = SacredEaseOutExpo),
                        label = "dockGlow"
                    )
                    val tint by animateColorAsState(
                        targetValue = if (isSelected) activeAccent else inactiveTint,
                        animationSpec = tween(220),
                        label = "dockTint"
                    )

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(CutCornerShape(12.dp))
                            .clickable(
                                interactionSource = interactionSource,
                                indication = androidx.compose.material3.ripple(bounded = true),
                                onClick = { onSelectTab(idx) }
                            )
                            .padding(top = 3.dp, bottom = 6.dp, start = 2.dp, end = 2.dp)
                            .testTag("nav_tab_$idx"),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(3.dp),
                            modifier = Modifier.padding(top = 2.dp)
                        ) {
                            // Pointed gold arch jewel bar above active tab
                            Box(
                                modifier = Modifier
                                    .width(if (isSelected) 26.dp else 0.dp)
                                    .height(3.dp)
                                    .clip(CutCornerShape(2.dp))
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(
                                                activeAccent.copy(alpha = 0.45f * glowAlpha),
                                                glass.accentGold.copy(alpha = glowAlpha),
                                                activeAccent.copy(alpha = 0.45f * glowAlpha)
                                            )
                                        )
                                    )
                            )
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(38.dp)
                                    .graphicsLayer {
                                        scaleX = scale
                                        scaleY = scale
                                        translationY = liftPx
                                    }
                            ) {
                                if (glowAlpha > 0.02f) {
                                    Surface(
                                        shape = CutCornerShape(9.dp),
                                        color = activeAccent.copy(alpha = 0.14f * glowAlpha),
                                        border = BorderStroke(
                                            0.9.dp,
                                            glass.accentGold.copy(alpha = 0.46f * glowAlpha)
                                        ),
                                        modifier = Modifier.size(36.dp)
                                    ) {}
                                }
                                Icon(
                                    imageVector = if (isSelected) filledIcon else outlinedIcon,
                                    contentDescription = label,
                                    tint = tint,
                                    modifier = Modifier.size(23.dp)
                                )
                            }
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = tint,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Dynamic Sky-Mood gradient palette driven by the active prayer period.
 */
enum class SkyMoodPeriod {
    FAJR_DAWN,
    DHUHR_DAYLIGHT,
    ASR_GOLDEN,
    MAGHRIB_TWILIGHT,
    ISHA_NIGHT
}

fun skyMoodGradient(period: SkyMoodPeriod): List<Color> = when (period) {
    SkyMoodPeriod.FAJR_DAWN -> listOf(Color(0xFF1D2448), Color(0xFF3A3564), Color(0xFF6A486B))
    SkyMoodPeriod.DHUHR_DAYLIGHT -> listOf(Color(0xFF0A473A), Color(0xFF0F6B56), Color(0xFF1A8772))
    SkyMoodPeriod.ASR_GOLDEN -> listOf(Color(0xFF0E4739), Color(0xFF285F47), Color(0xFF7B632E))
    SkyMoodPeriod.MAGHRIB_TWILIGHT -> listOf(Color(0xFF251A3B), Color(0xFF532A4B), Color(0xFF8E4D36))
    SkyMoodPeriod.ISHA_NIGHT -> listOf(Color(0xFF050F0E), Color(0xFF0B221E), Color(0xFF12332E))
}

@Composable
fun SacredSectionHeader(
    title: String,
    subtitle: String? = null,
    icon: ImageVector? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        if (icon != null) {
            IconMedallion(
                icon = icon,
                tint = MaterialTheme.colorScheme.primary,
                size = 38.dp,
                iconSize = 19.dp
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

