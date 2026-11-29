package com.nuvio.app.core.ui.glass

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.chrisbanes.haze.HazeState

/**
 * Platform glass renderer for the floating navigation dock.
 * Android uses an AGSL backdrop refraction pass; other platforms use live Haze
 * blur with a restrained Frost View tint and specular edge.
 */
@Composable
expect fun FrostNavigationGlass(
    modifier: Modifier = Modifier,
    hazeState: HazeState? = null,
    content: @Composable BoxScope.() -> Unit,
)
