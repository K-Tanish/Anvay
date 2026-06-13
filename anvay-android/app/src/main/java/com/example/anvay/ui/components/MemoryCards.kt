package com.example.anvay.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.anvay.theme.*

/**
 * Memory card components — locked to design.md / Components / Cards.
 *
 * Spec:
 *   Ivory raised surface, 12dp radius, 1px hairline border, padding 12dp.
 *   No colored left border, no nested cards.
 *   Three variants: text, photo (arch-crop header), quote (Gambarino).
 */

// ── Text Memory Card ──────────────────────────────────────────

@Composable
fun MemoryCardText(
    title: String,
    meta: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(AnvayShapes.md)
            .background(SurfaceRaised)
            .border(1.dp, BorderColor, AnvayShapes.md)
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text     = title,
            style    = BodySmMediumStyle,
            color    = DeepMaroon,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text  = meta,
            style = MonoSmStyle,
            color = ForegroundMuted
        )
    }
}

// ── Quote Memory Card ─────────────────────────────────────────

@Composable
fun MemoryCardQuote(
    quote: String,
    meta: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(AnvayShapes.md)
            .background(SurfaceRaised)
            .border(1.dp, BorderColor, AnvayShapes.md)
            .clickable(onClick = onClick)
    ) {
        Text(
            text     = "\u201C$quote\u201D",
            style    = GambarinoQuoteStyle,
            color    = DeepMaroon,
            maxLines = 4,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(start = 12.dp, end = 12.dp, top = 12.dp, bottom = 4.dp)
        )
        Text(
            text     = meta,
            style    = MonoSmStyle,
            color    = ForegroundMuted,
            modifier = Modifier.padding(start = 12.dp, end = 12.dp, bottom = 10.dp)
        )
    }
}

// ── Photo Memory Card ─────────────────────────────────────────

@Composable
fun MemoryCardPhoto(
    title: String,
    meta: String,
    accentColor: Color = DeepTeal,
    label: String = "",
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    imageContent: (@Composable BoxScope.() -> Unit)? = null
) {
    Column(
        modifier = modifier
            .clip(AnvayShapes.md)
            .background(SurfaceRaised)
            .border(1.dp, BorderColor, AnvayShapes.md)
            .clickable(onClick = onClick)
    ) {
        // Arch-cropped colour block / image area
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .clip(
                    RoundedCornerShape(
                        topStart    = 12.dp,
                        topEnd      = 12.dp,
                        bottomStart = 0.dp,
                        bottomEnd   = 0.dp
                    )
                )
                .background(
                    Brush.linearGradient(
                        colors = listOf(accentColor, accentColor.copy(alpha = 0.7f))
                    )
                ),
            contentAlignment = Alignment.BottomStart
        ) {
            imageContent?.invoke(this)
            if (label.isNotEmpty()) {
                Text(
                    text     = label.uppercase(),
                    style    = MonoSmStyle,
                    color    = WarmIvory.copy(alpha = 0.8f),
                    modifier = Modifier.padding(7.dp)
                )
            }
        }
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text     = title,
                style    = BodySmMediumStyle,
                color    = DeepMaroon,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text  = meta,
                style = MonoSmStyle,
                color = ForegroundMuted
            )
        }
    }
}
