package com.st.ui.composables

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator
import androidx.compose.material3.pulltorefresh.PullToRefreshState
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.st.ui.theme.Grey10
import com.st.ui.theme.NotActiveColor
import com.st.ui.theme.PrimaryYellow

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
@ExperimentalMaterial3Api
fun BlueMSPullToRefreshBox(
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
    state: PullToRefreshState = rememberPullToRefreshState(),
    isBetaRelease: Boolean = false,
    useMaterial3Expressive: Boolean = false,
    content: @Composable BoxScope.() -> Unit
) {

    PullToRefreshBox(
        modifier = modifier,
        isRefreshing = isRefreshing,
        onRefresh = onRefresh,
        state = state,
        indicator = {
            if(useMaterial3Expressive) {
                val showIndicator = isRefreshing || state.distanceFraction > 0f
                if (showIndicator) {
                    ContainedLoadingIndicator(
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .graphicsLayer {
                                val progress =
                                    if (isRefreshing) 1f else state.distanceFraction.coerceIn(
                                        0f,
                                        1.25f
                                    )
                                translationY = progress * 48.dp.toPx() - 24.dp.toPx()
                                scaleX = progress.coerceIn(0f, 1f)
                                scaleY = progress.coerceIn(0f, 1f)
                            },
                        containerColor = if (isBetaRelease) PrimaryYellow else NotActiveColor,
                        indicatorColor = Grey10
                    )
                }
            } else {
                Indicator(
                    modifier = Modifier.align(Alignment.TopCenter),
                    isRefreshing = isRefreshing,
                    containerColor = if(isBetaRelease) PrimaryYellow else NotActiveColor,
                    color = Grey10,
                    state = state
                )
            }
        }
    ) {
        content()
    }
}