package com.nuvio.app.core.ui.glass

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.chrisbanes.haze.HazeState

@Composable
actual fun FrostNavigationGlass(
    modifier: Modifier,
    hazeState: HazeState?,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(modifier) {
        GlassBarSurface(
            hazeState = hazeState,
            modifier = Modifier.fillMaxSize(),
            glowStrength = 1.15f,
        )
        content()
    }
}
