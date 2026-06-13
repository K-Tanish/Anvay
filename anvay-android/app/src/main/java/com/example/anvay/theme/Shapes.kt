package com.example.anvay.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// ─────────────────────────────────────────────────────────────
//  Anvay Shapes — locked to design.md radius section
// ─────────────────────────────────────────────────────────────

object AnvayShapes {
    /** 4dp — smallest, rarely used */
    val xs = RoundedCornerShape(4.dp)

    /** 8dp — buttons */
    val sm = RoundedCornerShape(8.dp)

    /** 12dp — default cards and inputs */
    val md = RoundedCornerShape(12.dp)

    /** 16dp — bottom sheet top corners, panels */
    val lg = RoundedCornerShape(16.dp)

    /** 999dp — chips, pills, tags */
    val pill = RoundedCornerShape(999.dp)

    /**
     * Arch — signature shape. Top fully rounded, bottom at md.
     * One arch per screen max. Hero crops, onboarding panels, image masks.
     */
    val arch = RoundedCornerShape(
        topStart    = 999.dp,
        topEnd      = 999.dp,
        bottomStart = 12.dp,
        bottomEnd   = 12.dp
    )
}

// Material3 Shapes mapping
val AnvayMaterialShapes = Shapes(
    extraSmall = AnvayShapes.xs,
    small      = AnvayShapes.sm,
    medium     = AnvayShapes.md,
    large      = AnvayShapes.lg,
    extraLarge = AnvayShapes.pill
)

// ─────────────────────────────────────────────────────────────
//  Spacing scale — design.md
// ─────────────────────────────────────────────────────────────
object Spacing {
    val none = 0.dp
    val xs2  = 2.dp
    val xs4  = 4.dp
    val sm   = 8.dp
    val md   = 12.dp
    val lg   = 16.dp
    val xl   = 20.dp
    val xxl  = 24.dp
    val s32  = 32.dp
    val s40  = 40.dp
    val s56  = 56.dp
    val s72  = 72.dp
    val s96  = 96.dp
    val s128 = 128.dp

    val screenH = 16.dp   // horizontal screen margin
    val componentInner = 8.dp
    val componentMd    = 12.dp
    val componentLg    = 16.dp
    val componentXl    = 24.dp
}

// ─────────────────────────────────────────────────────────────
//  Motion — design.md
// ─────────────────────────────────────────────────────────────
object Motion {
    const val Fast = 140
    const val Base = 220
    const val Slow = 360
}
