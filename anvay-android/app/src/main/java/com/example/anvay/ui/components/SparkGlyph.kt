package com.example.anvay.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.anvay.theme.TerracottaGold

/**
 * SparkGlyph — Anvay's four-point spark ornament.
 *
 * Spec (design.md):
 *   The four-point spark mark beside the wordmark.
 *   Used sparingly: end of hero lines, loading indicator, success confirmations.
 *   NOT a logo replacement.
 */
@Composable
fun SparkGlyph(
    modifier: Modifier = Modifier,
    size: Dp = 12.dp,
    color: Color = TerracottaGold
) {
    Canvas(modifier = modifier) {
        drawSpark(size.toPx(), color)
    }
}

private fun DrawScope.drawSpark(sizePx: Float, color: Color) {
    val cx = sizePx / 2f
    val cy = sizePx / 2f
    val r  = sizePx / 2f
    val rInner = r * 0.22f

    // Four-point star (diamond cross)
    val path = Path().apply {
        // Top point
        moveTo(cx, cy - r)
        cubicTo(cx + rInner, cy - rInner, cx + rInner, cy - rInner, cx + r * 0.22f, cy - r * 0.22f)
        // Right side approaches center from top-right
        lineTo(cx + r, cy)
        cubicTo(cx + rInner, cy + rInner, cx + rInner, cy + rInner, cx + r * 0.22f, cy + r * 0.22f)
        // Bottom point
        lineTo(cx, cy + r)
        cubicTo(cx - rInner, cy + rInner, cx - rInner, cy + rInner, cx - r * 0.22f, cy + r * 0.22f)
        // Left point
        lineTo(cx - r, cy)
        cubicTo(cx - rInner, cy - rInner, cx - rInner, cy - rInner, cx - r * 0.22f, cy - r * 0.22f)
        close()
    }
    drawPath(path = path, color = color)
}
