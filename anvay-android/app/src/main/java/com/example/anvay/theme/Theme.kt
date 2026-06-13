package com.example.anvay.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// ─────────────────────────────────────────────────────────────
//  Anvay Color System — locked to design.md
// ─────────────────────────────────────────────────────────────

// Base palette
val WarmIvory      = Color(0xFFEBEBEB)
val DeepMaroon     = Color(0xFF220C10)
val TerracottaGold = Color(0xFFC3966F)
val DeepTeal       = Color(0xFF16363B)
val BrightTeal     = Color(0xFF017D8D)
val Sage           = Color(0xFFA6B5AD)

// Extended
val Surface         = Color(0xFFF2EFEA)
val SurfaceRaised   = Color(0xFFFFFFFF)
val ForegroundMuted = Color(0xFF5C4A4D)
val BorderColor     = Color(0x22220C10)
val BorderStrong    = Color(0x55220C10)
val GridLine        = Color(0x14220C10)
val DangerColor     = Color(0xFF7A2A20)
val SuccessColor    = Color(0xFF17636B)
val Maroon30        = Color(0x4D220C10)
val Maroon12        = Color(0x1F220C10)
val Maroon06        = Color(0x0F220C10)

// Material3 color scheme mapped to Anvay tokens
private val AnvayColorScheme = lightColorScheme(
    primary            = BrightTeal,
    onPrimary          = WarmIvory,
    primaryContainer   = DeepTeal,
    onPrimaryContainer = WarmIvory,
    secondary          = TerracottaGold,
    onSecondary        = DeepMaroon,
    tertiary           = Sage,
    onTertiary         = DeepMaroon,
    background         = WarmIvory,
    onBackground       = DeepMaroon,
    surface            = Surface,
    onSurface          = DeepMaroon,
    surfaceVariant     = SurfaceRaised,
    onSurfaceVariant   = ForegroundMuted,
    error              = DangerColor,
    onError            = WarmIvory,
    outline            = BorderColor,
    outlineVariant     = BorderStrong,
)

@Composable
fun AnvayTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AnvayColorScheme,
        typography  = AnvayTypography,
        shapes      = AnvayMaterialShapes,
        content     = content
    )
}
