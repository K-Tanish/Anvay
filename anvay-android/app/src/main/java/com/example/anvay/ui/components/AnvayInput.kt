package com.example.anvay.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.unit.dp
import com.example.anvay.theme.*

/**
 * Anvay Input field — locked to design.md Components/Inputs.
 *
 * Spec:
 *   Ivory fill, 1px border at 30% maroon, 10dp radius → (using md=12dp)
 *   14px label inside in Switzer 400, leading icon in DeepMaroon at 70%.
 *   Focus: 1px BrightTeal border + 2px BrightTeal halo at 20%.
 *   Error: border in danger, helper text below in danger.
 *   Search input shows a microphone trailing icon for voice capture.
 */
@Composable
fun AnvayInput(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String = "",
    modifier: Modifier = Modifier,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    singleLine: Boolean = true,
    maxLines: Int = 1,
    isError: Boolean = false,
    errorMessage: String? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()

    val borderColor by animateColorAsState(
        targetValue = when {
            isError  -> DangerColor
            isFocused -> BrightTeal
            else      -> BorderStrong
        },
        animationSpec = tween(durationMillis = Motion.Fast),
        label = "input_border"
    )

    val borderWidth = if (isFocused || isError) 1.5.dp else 1.dp

    Column(modifier = modifier) {
        BasicTextField(
            value             = value,
            onValueChange     = onValueChange,
            singleLine        = singleLine,
            maxLines          = maxLines,
            textStyle         = BodyStyle.copy(color = DeepMaroon),
            cursorBrush       = SolidColor(BrightTeal),
            interactionSource = interactionSource,
            keyboardOptions   = keyboardOptions,
            keyboardActions   = keyboardActions,
            decorationBox     = { innerTextField ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(AnvayShapes.md)
                        .background(WarmIvory)
                        .border(borderWidth, borderColor, AnvayShapes.md)
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (leadingIcon != null) {
                        leadingIcon()
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                    Box(modifier = Modifier.weight(1f)) {
                        if (value.isEmpty()) {
                            Text(
                                text  = placeholder,
                                style = BodyStyle,
                                color = ForegroundMuted.copy(alpha = 0.7f)
                            )
                        }
                        innerTextField()
                    }
                    if (trailingIcon != null) {
                        Spacer(modifier = Modifier.width(8.dp))
                        trailingIcon()
                    }
                }
            }
        )
        if (isError && errorMessage != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text  = errorMessage,
                style = CaptionStyle,
                color = DangerColor
            )
        }
    }
}
