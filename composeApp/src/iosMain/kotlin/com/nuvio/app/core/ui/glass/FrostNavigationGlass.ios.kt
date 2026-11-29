package com.nuvio.app.core.ui.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.HazeTint
import dev.chrisbanes.haze.hazeEffect

@Composable
actual fun FrostNavigationGlass(
    modifier: Modifier,
    hazeState: HazeState?,
    content: @Composable BoxScope.() -> Unit,
) {
    val shape: Shape = RoundedCornerShape(999.dp)
    Box(
        modifier = modifier
            .shadow(18.dp, shape, clip = false)
            .clip(shape)
            .then(if (hazeState != null) Modifier.hazeEffect(state = hazeState) {
                blurRadius = 22.dp
                backgroundColor = Color(0xFF07111D)
                tints = listOf(HazeTint(Color(0xFF9DDCFF).copy(alpha = 0.10f)))
                noiseFactor = 0f
            } else Modifier)
            .background(
                Brush.verticalGradient(
                    0f to Color.White.copy(alpha = 0.16f),
                    0.35f to Color(0xFF9DDCFF).copy(alpha = 0.07f),
                    1f to Color(0xFF07111D).copy(alpha = 0.72f),
                )
            )
            .border(
                1.dp,
                Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.52f), Color(0xFF9DDCFF).copy(alpha = 0.18f), Color.White.copy(alpha = 0.06f))
                ),
                shape,
            ),
        content = content,
    )
}
