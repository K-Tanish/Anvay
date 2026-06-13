package com.example.anvay.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.anvay.theme.*

/**
 * ContextChip — tag pill with `#` prefix.
 *
 * Spec (design.md / Components / Chips):
 *   Pill, ivory fill, 1px hairline border.
 *   Leading `#` glyph in mono for tags.
 *   Selected chip fills in Sage.
 */
@Composable
fun ContextChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bgColor by animateColorAsState(
        targetValue = if (selected) Sage else WarmIvory,
        animationSpec = tween(Motion.Fast),
        label = "chip_bg"
    )
    val textColor by animateColorAsState(
        targetValue = if (selected) DeepTeal else ForegroundMuted,
        animationSpec = tween(Motion.Fast),
        label = "chip_text"
    )
    val borderColor = if (selected) Sage else BorderColor

    Row(
        modifier = modifier
            .clip(AnvayShapes.pill)
            .background(bgColor)
            .border(1.dp, borderColor, AnvayShapes.pill)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text  = "#",
            style = MonoSmStyle,
            color = textColor
        )
        Spacer(modifier = Modifier.width(2.dp))
        Text(
            text  = label,
            style = BodySmStyle,
            color = textColor
        )
    }
}

/**
 * DateFilterStrip — horizontal scrollable pill row for time filters.
 * Design: wireframe Screen 02 · Recall.
 */
@Composable
fun DateFilterStrip(
    options: List<String>,
    selectedOption: String,
    onOptionSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        items(options) { option ->
            val isActive = option == selectedOption
            val bgColor by animateColorAsState(
                targetValue = if (isActive) DeepMaroon else WarmIvory,
                animationSpec = tween(Motion.Fast),
                label = "date_pill_bg"
            )
            val textColor by animateColorAsState(
                targetValue = if (isActive) WarmIvory else ForegroundMuted,
                animationSpec = tween(Motion.Fast),
                label = "date_pill_text"
            )

            Box(
                modifier = Modifier
                    .clip(AnvayShapes.pill)
                    .background(bgColor)
                    .border(1.dp, if (isActive) DeepMaroon else BorderStrong, AnvayShapes.pill)
                    .clickable { onOptionSelect(option) }
                    .padding(horizontal = 14.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text  = option,
                    style = BodySmMediumStyle,
                    color = textColor
                )
            }
        }
    }
}
