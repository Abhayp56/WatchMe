package com.euthopiar.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class AppSurfaces(
    val scrim: Color,
    val glassTint: Color,
    val outline: Color,
    val isAmoled: Boolean,
)

val LocalAppSurfaces = staticCompositionLocalOf<AppSurfaces> {
    AppSurfaces(
        scrim = Color(0x99171213),
        glassTint = Color(0xCC3D3837),
        outline = Color(0x1AD2CEC7),
        isAmoled = false
    )
}

// ============================================================================
// Semantic Color Tokens (Calm Dark Design System)
// ============================================================================

val Background = Color(0xFF171213)
val SurfaceLow = Color(0xFF242323)     // Cards, content rows, poster surfaces
val SurfaceMid = Color(0xFF3D3837)     // Bottom sheets, dialogs, search inputs
val SurfaceHigh = Color(0xFF3D3837)    // Selected pills, pressed surfaces
val OverlayScrim = Color(0x99171213)   // 60% black scrim
val Outline = Color(0x1AD2CEC7)        // 10% white hairline border
val BorderSubtle = Outline


val TextPrimary = Color(0xFFD2CEC7)
val TextSecondary = Color(0xFFD2CEC7)  // WCAG AA on Background (>= 4.5:1)
val TextTertiary = Color(0xFFD2CEC7)   // Captions, subtle metadata (>= 3:1)

val Accent = Color(0xFFA11A17)         // Single vibrant accent for progress & active indicators
val Success = Color(0xFF3D3837)
val Warning = Color(0xFFA11A17)
val Error = Color(0xFFA11A17)

// Signal Health & Player Modernization Tokens
val SignalGood = Color(0xFFD2CEC7)
val SignalFair = Color(0xFFD2CEC7)
val SignalPoor = Color(0xFFA11A17)
val GoldAccent = Color(0xFFD2CEC7)

val SpecularBorderBrush = androidx.compose.ui.graphics.Brush.verticalGradient(
    colors = listOf(
        Color(0xFFD2CEC7).copy(alpha = 0.22f),
        Color(0xFFD2CEC7).copy(alpha = 0.04f)
    )
)

// Skeleton Loading Tokens
val SkeletonBase = Color(0xFF171213)
val SkeletonHighlight = Color(0xFF242323)

// Brand Rating Tokens
val ImdbGold = Color(0xFFD2CEC7)
val RottenTomatoesFresh = Color(0xFFA11A17)
val RottenTomatoesRotten = Color(0xFF3D3837)


// Overlays (Glass/blur reserved only for floating navigation, player HUD, sheets over video)
val GlassSurfaceNavbar = Color(0xCC3D3837)
val GlassBorder = Outline
val RefractiveGlassBorder = Outline

// ============================================================================
// Deprecated Legacy Aliases (Supported during incremental screen migrations)
// ============================================================================
@Deprecated("Use Background instead", ReplaceWith("Background"))
val VelvetBlack = Background

@Deprecated("Use SurfaceLow instead", ReplaceWith("SurfaceLow"))
val ObsidianDark = SurfaceLow

@Deprecated("Use SurfaceLow instead", ReplaceWith("SurfaceLow"))
val GlassSurface = SurfaceLow

@Deprecated("Use SurfaceHigh instead", ReplaceWith("SurfaceHigh"))
val GlassSurfacePill = SurfaceHigh

@Deprecated("Use TextPrimary instead", ReplaceWith("TextPrimary"))
val PureWhite = TextPrimary

@Deprecated("Use Background instead", ReplaceWith("Background"))
val PureBlack = Color(0xFF171213)

@Deprecated("Use TextTertiary instead", ReplaceWith("TextTertiary"))
val TextMuted = TextTertiary

@Deprecated("Use Warning or TextPrimary instead", ReplaceWith("Warning"))
val StarGold = Color(0xFFD2CEC7)

@Deprecated("Use Background instead", ReplaceWith("Background"))
val BackgroundDark = Background

@Deprecated("Use SurfaceLow instead", ReplaceWith("SurfaceLow"))
val SurfaceDark = SurfaceLow

@Deprecated("Use SurfaceMid instead", ReplaceWith("SurfaceMid"))
val SurfaceGlass = SurfaceMid

@Deprecated("Use Outline instead", ReplaceWith("Outline"))
val SurfaceGlassBorder = Outline

@Deprecated("Use Error instead", ReplaceWith("Error"))
val CrimsonAlert = Error

@Deprecated("Use Success instead", ReplaceWith("Success"))
val EmeraldGreen = Success
