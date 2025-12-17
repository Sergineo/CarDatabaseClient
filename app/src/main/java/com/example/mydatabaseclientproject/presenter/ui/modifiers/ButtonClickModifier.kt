package com.example.mydatabaseclientproject.presenter.ui.modifiers

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Modifier.fastClickable(
    onClick: () -> Unit
): Modifier = composed{
    val interactionSource1 = remember { MutableInteractionSource() }
    val isPressed by interactionSource1.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.90f else 1f,
        tween(100)
    )
    this
        .scale(scale)
        .clickable(
            interactionSource = interactionSource1,
            indication = null,
            onClick = onClick
        )
}

@Composable
fun Modifier.clickableBottomBar(
    onClick: () -> Unit
): Modifier = composed {
    val interactionSource2 = remember { MutableInteractionSource() }
    val isPressed by interactionSource2.collectIsPressedAsState()
    if (isPressed){
        background(color = Color.LightGray, shape = RoundedCornerShape(20.dp))
    }
    this
        .clickable(
            interactionSource = interactionSource2,
            indication = null,
            onClick = onClick
        )
}