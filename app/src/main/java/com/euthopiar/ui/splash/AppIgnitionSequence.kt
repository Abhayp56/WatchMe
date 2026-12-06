package com.euthopiar.ui.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.euthopiar.ui.theme.SurfaceMid
import com.euthopiar.ui.theme.TextPrimary
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.euthopiar.ui.theme.AppFontFamily
import com.euthopiar.ui.theme.AppTypography
import com.euthopiar.ui.theme.Background
import com.euthopiar.ui.theme.LocalAmoledMode
import com.euthopiar.ui.theme.LocalReduceMotion
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull

// Soft breathing animation while the first screen is loading.
private val BreathingEasing = CubicBezierEasing(0.40f, 0.0f, 0.60f, 1.0f)

/**
 * Centered app logo and name shown while the first screen becomes ready.
 *
 * Implements:
 * - Emil Kowalski: Shared geometry docking, velocity continuity, zero artificial latency, zero recomposition.
 * - Leonxlnx Taste-Skill v2: Luxury of calm, typography dignity, elimination of strikethrough/neon gimmicks.
 * - Peter Bakaus Impeccable: Zero CLS, RenderThread hardware acceleration, display color science.
 */
@Composable
fun AppIgnitionSequence(
    onIgnitionFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    val reduceMotion = LocalReduceMotion.current
    val isAmoled = LocalAmoledMode.current
    val density = LocalDensity.current

    // Reduced motion fast path
    if (reduceMotion) {
        LaunchedEffect(Unit) {
            delay(120L)
            AppLaunchCoordinator.notifyIgnitionFinished()
            onIgnitionFinished()
        }
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(if (isAmoled) Color(0xFF171213) else Background)
        )
        return
    }

    // Animation clocks (driven on frame pulse without causing recomposition)
    val breathingClock = remember { Animatable(0f) }
    val dockClock = remember { Animatable(0f) }

    // Dynamic Early Release Orchestrator
    LaunchedEffect(Unit) {
        val breathingJob = launch {
            breathingClock.animateTo(
                targetValue = 1f,
                animationSpec = infiniteRepeatable(
                    animation = tween(durationMillis = 950, easing = BreathingEasing),
                    repeatMode = RepeatMode.Reverse
                )
            )
        }

        // Minimum fluid settling duration to establish visual anchor
        val minDelayJob = launch { delay(300L) }

        // Wait directly for Home catalog data to be 100% ready or Onboarding/PIN Lock fast path (safety ceiling of 8000ms for dead network)
        withTimeoutOrNull(8000L) {
            combine(
                AppLaunchCoordinator.isHomeDataReady,
                AppLaunchCoordinator.destinationMode
            ) { homeReady, mode ->
                homeReady || mode == LaunchDestinationMode.ONBOARDING || mode == LaunchDestinationMode.PIN_LOCK
            }.first { it }
        }

        // Ensure minimum visual anchor presence
        minDelayJob.join()

        breathingJob.cancel()

        // Phase 2: Shared Coordinate Docking with Apple/Emil spring physics (velocity continuity)
        dockClock.animateTo(
            targetValue = 1.0f,
            animationSpec = spring(
                dampingRatio = 0.90f,
                stiffness = 320f
            )
        )

        AppLaunchCoordinator.notifyIgnitionFinished()
        onIgnitionFinished()
    }

    val baseBg = if (isAmoled) Color(0xFF171213) else Background

    BoxWithConstraints(
        modifier = modifier.fillMaxSize()
    ) {
        val logoSize = minOf(maxWidth * 0.46f, maxHeight * 0.28f, 220.dp)

        // Child backdrop Box with dark background & radial glow fading out
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    val dock = dockClock.value
                    alpha = if (dock <= 0.15f) 1f else (1f - ((dock - 0.15f) / 0.70f)).coerceIn(0f, 1f)
                }
                .background(baseBg)
                .drawWithCache {
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val baseRadius = 220.dp.toPx()

                    // Display Color Science: AMOLED non-linear cubic stops vs LCD velvet obsidian
                    val amoledColors = listOf(
                        Color(0xFFD2CEC7).copy(alpha = 0.18f),
                        Color(0xFFD2CEC7).copy(alpha = 0.10f),
                        Color(0xFFD2CEC7).copy(alpha = 0.045f),
                        Color(0xFF242323).copy(alpha = 0.01f),
                        Color.Transparent
                    )
                    val lcdColors = listOf(
                        Color(0xFFD2CEC7).copy(alpha = 0.22f),
                        Color(0xFFD2CEC7).copy(alpha = 0.12f),
                        Color(0xFF3D3837).copy(alpha = 0.05f),
                        Color(0xFF171213).copy(alpha = 0.012f),
                        Color.Transparent
                    )
                    val gradientColors = if (isAmoled) amoledColors else lcdColors

                    onDrawBehind {
                        val breath = breathingClock.value
                        val dock = dockClock.value
                        val currentRadius = (baseRadius + 28.dp.toPx() * breath * (1f - dock)) * (1f - dock * 0.45f)
                        val currentAlpha = (1f - dock).coerceIn(0f, 1f)

                        if (currentAlpha > 0.01f) {
                            val brush = Brush.radialGradient(
                                colors = gradientColors,
                                center = center,
                                radius = currentRadius.coerceAtLeast(10f)
                            )
                            drawCircle(brush = brush, center = center, radius = currentRadius, alpha = currentAlpha)
                        }
                    }
                }
        )

        // Centered splash brand; fade it away as the first screen becomes ready.
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .graphicsLayer {
                    val dock = dockClock.value
                    val breath = breathingClock.value
                    val pulseScale = 1f + (0.025f * breath * (1f - dock))
                    scaleX = pulseScale
                    scaleY = pulseScale
                    alpha = (1f - dock).coerceIn(0f, 1f)
                    transformOrigin = TransformOrigin(0.5f, 0.5f)
                }
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(logoSize)
                        .clip(RoundedCornerShape(28.dp))
                        .background(SurfaceMid)
                        .border(1.dp, TextPrimary.copy(alpha = 0.25f), RoundedCornerShape(28.dp))
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = com.euthopiar.R.drawable.watch_me_logo),
                        contentDescription = "WatchMe logo",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(20.dp))
                    )
                }
                Text(
                    text = "WatchMe",
                    style = AppTypography.titleMedium.copy(
                        fontFamily = AppFontFamily,
                        fontWeight = FontWeight.Medium,
                        fontSize = 24.sp,
                        letterSpacing = 0.12.em,
                        color = Color(0xFFD2CEC7)
                    )
                )
            }
        }
    }
}
