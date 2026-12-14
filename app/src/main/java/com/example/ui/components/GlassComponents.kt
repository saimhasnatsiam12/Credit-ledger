package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.EmeraldHeroEnd
import com.example.ui.theme.EmeraldHeroStart
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.GlassBorderHighlight
import com.example.ui.theme.GlassBorderTint
import com.example.ui.theme.GlassSurfaceBottom
import com.example.ui.theme.GlassSurfaceTop
import com.example.ui.theme.MarbleBaseLight
import com.example.ui.theme.MarbleBaseSoft
import com.example.ui.theme.MarbleVeinGold
import com.example.ui.theme.MarbleVeinJade
import com.example.ui.theme.MarbleVeinSoft
import com.example.ui.theme.PageBackground

@Composable
fun GlassBackdrop(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        MarbleBaseLight,
                        PageBackground,
                        MarbleBaseSoft,
                        MarbleBaseLight
                    ),
                    start = Offset.Zero,
                    end = Offset(1200f, 2200f)
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        MarbleVeinSoft.copy(alpha = 0.26f),
                        Color.Transparent
                    ),
                    center = Offset(w * 0.14f, h * 0.14f),
                    radius = w * 0.72f
                ),
                radius = w * 0.72f,
                center = Offset(w * 0.14f, h * 0.14f)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        MarbleVeinSoft.copy(alpha = 0.22f),
                        Color.Transparent
                    ),
                    center = Offset(w * 0.88f, h * 0.44f),
                    radius = w * 0.68f
                ),
                radius = w * 0.68f,
                center = Offset(w * 0.88f, h * 0.44f)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        MarbleVeinJade.copy(alpha = 0.14f),
                        Color.Transparent
                    ),
                    center = Offset(w * 0.25f, h * 0.82f),
                    radius = w * 0.75f
                ),
                radius = w * 0.75f,
                center = Offset(w * 0.25f, h * 0.82f)
            )

            val primaryVein1 = Path().apply {
                moveTo(-w * 0.1f, h * 0.18f)
                cubicTo(w * 0.22f, h * 0.09f, w * 0.46f, h * 0.30f, w * 1.12f, h * 0.14f)
            }
            drawPath(
                path = primaryVein1,
                color = MarbleVeinSoft.copy(alpha = 0.30f),
                style = Stroke(width = 22f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
            drawPath(
                path = primaryVein1,
                color = MarbleVeinJade.copy(alpha = 0.22f),
                style = Stroke(width = 4.5f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )

            val primaryVein2 = Path().apply {
                moveTo(-w * 0.08f, h * 0.56f)
                cubicTo(w * 0.34f, h * 0.43f, w * 0.64f, h * 0.68f, w * 1.1f, h * 0.49f)
            }
            drawPath(
                path = primaryVein2,
                color = MarbleVeinSoft.copy(alpha = 0.26f),
                style = Stroke(width = 26f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
            drawPath(
                path = primaryVein2,
                color = MarbleVeinJade.copy(alpha = 0.20f),
                style = Stroke(width = 4f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )

            val primaryVein3 = Path().apply {
                moveTo(-w * 0.05f, h * 0.88f)
                cubicTo(w * 0.28f, h * 0.76f, w * 0.72f, h * 0.94f, w * 1.08f, h * 0.79f)
            }
            drawPath(
                path = primaryVein3,
                color = MarbleVeinSoft.copy(alpha = 0.24f),
                style = Stroke(width = 18f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
            drawPath(
                path = primaryVein3,
                color = MarbleVeinJade.copy(alpha = 0.18f),
                style = Stroke(width = 3.5f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )

            val fineVein1 = Path().apply {
                moveTo(w * 0.16f, -h * 0.02f)
                cubicTo(w * 0.32f, h * 0.24f, w * 0.54f, h * 0.38f, w * 0.78f, h * 0.66f)
            }
            drawPath(
                path = fineVein1,
                color = MarbleVeinGold.copy(alpha = 0.18f),
                style = Stroke(width = 2.4f, cap = StrokeCap.Round)
            )

            val fineVein2 = Path().apply {
                moveTo(w * 0.74f, h * 0.22f)
                cubicTo(w * 0.52f, h * 0.44f, w * 0.38f, h * 0.66f, w * 0.12f, h * 0.98f)
            }
            drawPath(
                path = fineVein2,
                color = MarbleVeinJade.copy(alpha = 0.16f),
                style = Stroke(width = 2.6f, cap = StrokeCap.Round)
            )

            drawRect(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.34f),
                        Color.Transparent,
                        Color.White.copy(alpha = 0.20f)
                    ),
                    start = Offset(0f, 0f),
                    end = Offset(w, h * 0.7f)
                )
            )
        }
        content()
    }
}

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 20.dp,
    alphaBoost: Float = 0f,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape: Shape = RoundedCornerShape(cornerRadius)
    val topColor = GlassSurfaceTop.copy(alpha = (GlassSurfaceTop.alpha + alphaBoost).coerceAtMost(0.95f))
    val bottomColor = GlassSurfaceBottom.copy(alpha = (GlassSurfaceBottom.alpha + alphaBoost).coerceAtMost(0.90f))

    Card(
        modifier = modifier
            .clip(shape)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(topColor, bottomColor, Color.White.copy(alpha = (0.72f + alphaBoost).coerceAtMost(0.94f)))
                ),
                shape = shape
            )
            .border(
                width = 1.3.dp,
                brush = Brush.linearGradient(
                    colors = listOf(GlassBorderHighlight, GlassBorderTint, GlassBorderHighlight.copy(alpha = 0.75f))
                ),
                shape = shape
            ),
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        content = content
    )
}

/**
 * Alternating emerald-green marble or warm golden-yellow marble glass card with veined stone texture inside.
 */
@Composable
fun MarbleCustomerCardContainer(
    isGreenMarble: Boolean,
    veinVariant: Int,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 20.dp,
    content: @Composable BoxScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    val bgBrush = if (isGreenMarble) {
        Brush.linearGradient(
            colors = listOf(
                EmeraldPrimary.copy(alpha = 0.90f),
                EmeraldHeroEnd.copy(alpha = 0.85f),
                Color(0xFF1F7741).copy(alpha = 0.88f)
            )
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                com.example.ui.theme.GoldMarbleStart.copy(alpha = 0.90f),
                com.example.ui.theme.GoldMarbleMid.copy(alpha = 0.86f),
                com.example.ui.theme.GoldMarbleEnd.copy(alpha = 0.90f)
            )
        )
    }

    val borderBrush = if (isGreenMarble) {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.62f),
                MarbleVeinSoft.copy(alpha = 0.35f),
                Color.White.copy(alpha = 0.45f)
            )
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.88f),
                com.example.ui.theme.GoldMarbleVeinDark.copy(alpha = 0.32f),
                Color.White.copy(alpha = 0.72f)
            )
        )
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(brush = bgBrush, shape = shape)
            .border(width = 1.4.dp, brush = borderBrush, shape = shape)
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val w = size.width
            val h = size.height
            val flip = (veinVariant % 2 == 0)

            // Soft mineral cloud wash
            drawCircle(
                brush = Brush.radialGradient(
                    colors = if (isGreenMarble) {
                        listOf(Color.White.copy(alpha = 0.16f), Color.Transparent)
                    } else {
                        listOf(Color.White.copy(alpha = 0.32f), Color.Transparent)
                    },
                    center = Offset(if (flip) w * 0.22f else w * 0.76f, h * 0.30f),
                    radius = w * 0.55f
                ),
                radius = w * 0.55f,
                center = Offset(if (flip) w * 0.22f else w * 0.76f, h * 0.30f)
            )

            // Primary marble vein sweeping across card
            val mainVein = Path().apply {
                if (flip) {
                    moveTo(-w * 0.04f, h * 0.82f)
                    cubicTo(w * 0.28f, h * 0.28f, w * 0.62f, h * 0.72f, w * 1.05f, h * 0.16f)
                } else {
                    moveTo(-w * 0.04f, h * 0.22f)
                    cubicTo(w * 0.32f, h * 0.76f, w * 0.68f, h * 0.24f, w * 1.05f, h * 0.78f)
                }
            }
            drawPath(
                path = mainVein,
                color = if (isGreenMarble) Color.White.copy(alpha = 0.14f) else Color.White.copy(alpha = 0.36f),
                style = Stroke(width = 16f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
            drawPath(
                path = mainVein,
                color = if (isGreenMarble) Color.White.copy(alpha = 0.28f) else com.example.ui.theme.GoldMarbleVeinDark.copy(alpha = 0.24f),
                style = Stroke(width = 3.2f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )

            // Secondary fine mineral fracture vein
            val accentVein = Path().apply {
                if (flip) {
                    moveTo(w * 0.18f, -h * 0.08f)
                    cubicTo(w * 0.40f, h * 0.45f, w * 0.58f, h * 0.52f, w * 0.88f, h * 1.08f)
                } else {
                    moveTo(w * 0.78f, -h * 0.08f)
                    cubicTo(w * 0.54f, h * 0.42f, w * 0.36f, h * 0.60f, w * 0.14f, h * 1.08f)
                }
            }
            drawPath(
                path = accentVein,
                color = if (isGreenMarble) MarbleVeinGold.copy(alpha = 0.28f) else EmeraldPrimary.copy(alpha = 0.18f),
                style = Stroke(width = 2.2f, cap = StrokeCap.Round)
            )

            // Glossy polished stone sheen
            drawRect(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = if (isGreenMarble) 0.16f else 0.26f),
                        Color.Transparent
                    ),
                    start = Offset.Zero,
                    end = Offset(w * 0.65f, h)
                )
            )
        }
        content()
    }
}

@Composable
fun GlassHeroCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    content: @Composable BoxScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        EmeraldHeroStart.copy(alpha = 0.92f),
                        EmeraldHeroEnd.copy(alpha = 0.84f),
                        EmeraldHeroStart.copy(alpha = 0.88f)
                    )
                )
            )
            .border(
                width = 1.3.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.65f),
                        Color.White.copy(alpha = 0.18f),
                        Color.White.copy(alpha = 0.40f)
                    )
                ),
                shape = shape
            )
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val w = size.width
            val h = size.height
            val jadeVein = Path().apply {
                moveTo(-w * 0.05f, h * 0.78f)
                cubicTo(w * 0.30f, h * 0.42f, w * 0.65f, h * 0.64f, w * 1.05f, h * 0.18f)
            }
            drawPath(
                path = jadeVein,
                color = Color.White.copy(alpha = 0.14f),
                style = Stroke(width = 14f, cap = StrokeCap.Round)
            )
            drawPath(
                path = jadeVein,
                color = MarbleVeinGold.copy(alpha = 0.24f),
                style = Stroke(width = 2.5f, cap = StrokeCap.Round)
            )
            drawRect(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.16f),
                        Color.Transparent
                    ),
                    start = Offset.Zero,
                    end = Offset(w * 0.6f, h)
                )
            )
        }
        content()
    }
}

@Composable
fun GlassTopBarSurface(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Surface(
        color = Color.Transparent,
        contentColor = Color.White,
        modifier = modifier
            .fillMaxWidth()
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        EmeraldHeroStart.copy(alpha = 0.92f),
                        EmeraldHeroEnd.copy(alpha = 0.86f)
                    )
                )
            )
            .border(
                width = 0.8.dp,
                color = Color.White.copy(alpha = 0.30f)
            ),
        content = content
    )
}

@Composable
fun GlassBottomBarSurface(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Surface(
        color = Color.White.copy(alpha = 0.78f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.92f)),
        shadowElevation = 0.dp,
        modifier = modifier.fillMaxWidth(),
        content = content
    )
}
