package com.example.anvay.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.anvay.theme.GridLine

/**
 * Faded maroon grid background — Anvay's signature texture.
 *
 * Spec (design.md):
 *   ~24dp cell size, 0.5px lines, 6–10% opacity maroon (#220C10 at ~0.08 alpha).
 *   Must read as paper structure, never as a UI grid.
 *   Implement as tiled, never dark.
 */
@Composable
fun GridBackground(
    modifier: Modifier = Modifier,
    cellSize: Dp = 24.dp,
    lineColor: Color = GridLine,     // 0x14220C10 ≈ 8% opacity
    strokeWidth: Float = 0.5f
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val cellPx = cellSize.toPx()
        val cols = (size.width  / cellPx).toInt() + 2
        val rows = (size.height / cellPx).toInt() + 2

        // Vertical lines
        for (i in 0..cols) {
            val x = i * cellPx
            drawLine(
                color       = lineColor,
                start       = Offset(x, 0f),
                end         = Offset(x, size.height),
                strokeWidth = strokeWidth
            )
        }
        // Horizontal lines
        for (j in 0..rows) {
            val y = j * cellPx
            drawLine(
                color       = lineColor,
                start       = Offset(0f, y),
                end         = Offset(size.width, y),
                strokeWidth = strokeWidth
            )
        }
    }
}
