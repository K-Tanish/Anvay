package com.example.anvay.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.anvay.theme.*

/**
 * Anvay Button system — locked to design.md Components section.
 *
 * Primary:   BrightTeal fill, WarmIvory label, 8dp radius
 * Secondary: WarmIvory fill, 1px DeepMaroon 30% border, DeepMaroon label
 * Tertiary:  Text-only, BrightTeal label
 */

@Composable
fun AnvayButtonPrimary(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    trailingContent: (@Composable () -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.97f else 1f,
        animationSpec = tween(durationMillis = Motion.Fast),
        label = "btn_scale"
    )

    val bgColor = when {
        !enabled -> Sage
        isPressed -> DeepTeal
        else -> BrightTeal
    }

    Box(
        modifier = modifier
            .scale(scale)
            .clip(AnvayShapes.sm)
            .background(bgColor)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                onClick = onClick
            )
            .padding(vertical = 14.dp, horizontal = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.wrapContentSize()
        ) {
            Text(
                text  = label,
                style = BodySmMediumStyle,
                color = if (enabled) WarmIvory else WarmIvory.copy(alpha = 0.8f)
            )
            if (trailingContent != null) {
                Spacer(modifier = Modifier.width(6.dp))
                trailingContent()
            }
        }
    }
}

@Composable
fun AnvayButtonSecondary(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.97f else 1f,
        animationSpec = tween(durationMillis = Motion.Fast),
        label = "sec_btn_scale"
    )
    val borderAlpha = if (isPressed) 0.55f else 0.30f

    Box(
        modifier = modifier
            .scale(scale)
            .clip(AnvayShapes.sm)
            .background(WarmIvory)
            .then(
                Modifier.padding(1.dp) // simulate border
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                onClick = onClick
            )
            .padding(vertical = 14.dp, horizontal = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text  = label,
            style = BodySmStyle,
            color = DeepMaroon.copy(alpha = if (enabled) 1f else 0.4f)
        )
    }
}

@Composable
fun AnvayButtonTertiary(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Text(
        text = label,
        style = BodySmMediumStyle,
        color = if (enabled) BrightTeal else BrightTeal.copy(alpha = 0.4f),
        modifier = modifier.clickable(enabled = enabled, onClick = onClick)
    )
}
