package com.nuvio.app.core.ui.jelly

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp

/**
 * Shared Frost View touch response.
 *
 * The press phase is deliberately quick and controlled; the release uses a
 * lower-damped spring so the surface settles with a small, consistent rebound.
 * Keep this on interactive surfaces, not on whole scrolling containers.
 */
fun Modifier.jellyClickable(
    enabled: Boolean = true,
    pressedScale: Float = 0.955f,
    onClick: () -> Unit,
): Modifier = composed {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressProgress by animateFloatAsState(
        targetValue = if (enabled && isPressed) 1f else 0f,
        animationSpec = spring(
            dampingRatio = 0.46f,
            stiffness = Spring.StiffnessMedium,
            visibilityThreshold = 0.001f,
        ),
        label = "frost_jelly_press",
    )
    val density = LocalDensity.current
    this.graphicsLayer {
        val scale = 1f - (1f - pressedScale) * pressProgress
        scaleX = scale
        scaleY = scale
        translationY = 1.25.dp.toPx() * pressProgress
        shadowElevation = 4.dp.toPx() * pressProgress
        cameraDistance = 28f * density.density
    }.clickable(
        enabled = enabled,
        interactionSource = interactionSource,
        indication = null,
        onClick = onClick,
    )
}

/**
 * Jelly response for surfaces that also expose a long-press action.
 * Shares the same spring profile as [jellyClickable].
 */
@OptIn(ExperimentalFoundationApi::class)
fun Modifier.jellyCombinedClickable(
    enabled: Boolean = true,
    pressedScale: Float = 0.955f,
    onClick: () -> Unit,
    onLongClick: (() -> Unit)? = null,
): Modifier = composed {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressProgress by animateFloatAsState(
        targetValue = if (enabled && isPressed) 1f else 0f,
        animationSpec = spring(
            dampingRatio = 0.46f,
            stiffness = Spring.StiffnessMedium,
            visibilityThreshold = 0.001f,
        ),
        label = "frost_jelly_long_press",
    )
    val density = LocalDensity.current
    this.graphicsLayer {
        val scale = 1f - (1f - pressedScale) * pressProgress
        scaleX = scale
        scaleY = scale
        translationY = 1.25.dp.toPx() * pressProgress
        shadowElevation = 4.dp.toPx() * pressProgress
        cameraDistance = 28f * density.density
    }.combinedClickable(
        enabled = enabled,
        interactionSource = interactionSource,
        indication = null,
        onClick = onClick,
        onLongClick = onLongClick,
    )
}
