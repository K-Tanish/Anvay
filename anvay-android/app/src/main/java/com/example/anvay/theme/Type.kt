package com.example.anvay.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.anvay.R

// ─────────────────────────────────────────────────────────────
//  Font families — all bundled in res/font/
// ─────────────────────────────────────────────────────────────

val GambarinoFamily = FontFamily(
    Font(R.font.gambarino_regular, FontWeight.Normal)
)

val SwitzerFamily = FontFamily(
    Font(R.font.switzer_regular,  FontWeight.Normal),
    Font(R.font.switzer_medium,   FontWeight.Medium),
    Font(R.font.switzer_semibold, FontWeight.SemiBold)
)

val JetBrainsMonoFamily = FontFamily(
    Font(R.font.jetbrainsmono_regular, FontWeight.Normal),
    Font(R.font.jetbrainsmono_medium,  FontWeight.Medium)
)

// ─────────────────────────────────────────────────────────────
//  Anvay type roles — locked to design.md
// ─────────────────────────────────────────────────────────────

/** Gambarino display — hero, wordmark, section openers */
val DisplayStyle = TextStyle(
    fontFamily   = GambarinoFamily,
    fontWeight   = FontWeight.Normal,
    fontSize     = 40.sp,
    lineHeight   = 48.sp,
    letterSpacing = (-0.5).sp
)

val DisplayLgStyle = TextStyle(
    fontFamily   = GambarinoFamily,
    fontWeight   = FontWeight.Normal,
    fontSize     = 56.sp,
    lineHeight   = 64.sp,
    letterSpacing = (-1).sp
)

val H1Style = TextStyle(
    fontFamily   = GambarinoFamily,
    fontWeight   = FontWeight.Normal,
    fontSize     = 28.sp,
    lineHeight   = 36.sp,
    letterSpacing = (-0.25).sp
)

val H2Style = TextStyle(
    fontFamily   = GambarinoFamily,
    fontWeight   = FontWeight.Normal,
    fontSize     = 22.sp,
    lineHeight   = 28.sp
)

/** Gambarino at card scale — used for quote card body text */
val GambarinoQuoteStyle = TextStyle(
    fontFamily = GambarinoFamily,
    fontWeight = FontWeight.Normal,
    fontSize   = 14.sp,
    lineHeight = 20.sp
)

/** Switzer — all UI body text */
val BodyStyle = TextStyle(
    fontFamily = SwitzerFamily,
    fontWeight = FontWeight.Normal,
    fontSize   = 15.sp,
    lineHeight = 22.sp
)

val BodyMediumStyle = TextStyle(
    fontFamily = SwitzerFamily,
    fontWeight = FontWeight.Medium,
    fontSize   = 15.sp,
    lineHeight = 22.sp
)

val BodySmStyle = TextStyle(
    fontFamily = SwitzerFamily,
    fontWeight = FontWeight.Normal,
    fontSize   = 13.sp,
    lineHeight = 18.sp
)

val BodySmMediumStyle = TextStyle(
    fontFamily = SwitzerFamily,
    fontWeight = FontWeight.Medium,
    fontSize   = 13.sp,
    lineHeight = 18.sp
)

val CaptionStyle = TextStyle(
    fontFamily = SwitzerFamily,
    fontWeight = FontWeight.Normal,
    fontSize   = 12.sp,
    lineHeight = 16.sp
)

/**
 * Eyebrow — Switzer 500, uppercase, +120 tracking.
 * Use for section labels, category tags (apply .uppercase() on the text).
 */
val EyebrowStyle = TextStyle(
    fontFamily    = SwitzerFamily,
    fontWeight    = FontWeight.Medium,
    fontSize      = 11.sp,
    lineHeight    = 14.sp,
    letterSpacing = 1.2.sp
)

/** JetBrains Mono — timestamps, IDs, annotations */
val MonoStyle = TextStyle(
    fontFamily = JetBrainsMonoFamily,
    fontWeight = FontWeight.Normal,
    fontSize   = 12.sp,
    lineHeight = 16.sp
)

val MonoSmStyle = TextStyle(
    fontFamily = JetBrainsMonoFamily,
    fontWeight = FontWeight.Normal,
    fontSize   = 10.sp,
    lineHeight = 14.sp
)

val MonoMediumStyle = TextStyle(
    fontFamily = JetBrainsMonoFamily,
    fontWeight = FontWeight.Medium,
    fontSize   = 12.sp,
    lineHeight = 16.sp
)

// ─────────────────────────────────────────────────────────────
//  Material3 Typography mapping
// ─────────────────────────────────────────────────────────────
val AnvayTypography = Typography(
    displayLarge  = DisplayLgStyle,
    displayMedium = DisplayStyle,
    displaySmall  = H1Style,
    headlineLarge = H1Style,
    headlineMedium = H2Style,
    headlineSmall  = H2Style,
    titleLarge     = BodyMediumStyle.copy(fontSize = 18.sp, lineHeight = 26.sp),
    titleMedium    = BodyMediumStyle.copy(fontSize = 16.sp, lineHeight = 24.sp),
    titleSmall     = BodySmMediumStyle,
    bodyLarge      = BodyStyle,
    bodyMedium     = BodySmStyle,
    bodySmall      = CaptionStyle,
    labelLarge     = BodySmMediumStyle,
    labelMedium    = EyebrowStyle,
    labelSmall     = MonoSmStyle
)
