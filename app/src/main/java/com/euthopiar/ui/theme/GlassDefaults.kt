package com.euthopiar.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Shared styling constants for frosted-glass surfaces (FloatingNavbar and Hero "More Details" pill).
 */
object GlassDefaults {
    val BlurRadius: Dp = 24.dp
    const val TintAlpha: Float = 0.08f
    val TintColor: Color = Color(0xFFD2CEC7).copy(alpha = TintAlpha)
    const val NoiseFactor: Float = 0.045f

    val BorderBrush: Brush = Brush.verticalGradient(
        listOf(
            Color(0xFFD2CEC7).copy(alpha = 0.35f),
            Color(0xFFD2CEC7).copy(alpha = 0.14f),
            Color(0xFFD2CEC7).copy(alpha = 0.06f)
        )
    )

    val NavbarFallbackColor: Color = Color(0xCC3D3837)
    val PillFallbackColor: Color = Color(0xFFD2CEC7).copy(alpha = 0.16f)
}
