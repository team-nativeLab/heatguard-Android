package com.nativelap.heartguard.view.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nativelap.heartguard.ui.theme.HeartGuardBorderWidth
import com.nativelap.heartguard.ui.theme.HeartGuardComponentSize
import com.nativelap.heartguard.ui.theme.HeartGuardRadius
import com.nativelap.heartguard.ui.theme.extraColors
import kotlin.math.roundToInt

/** 0부터 [itemCount]-1까지의 숫자 항목을 세로로 고르는 휠 한 개다. 가운데 띠에 스냅된 값을 [onValueSelected]로 알린다. */
@Composable
internal fun HeartGuardWheelColumn(
    itemCount: Int,
    initialValue: Int,
    onValueSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val minItemHeight = HeartGuardComponentSize.TimeWheelItemHeight
    val wheelHeight = HeartGuardComponentSize.TimeWheelHeight
    val fadeHeight = HeartGuardComponentSize.TimeWheelFadeHeight
    val density = LocalDensity.current
    // 큰 글꼴에서는 항목이 최소 높이보다 커지므로, 실제로 잰 높이를 띠·여백·중심 계산에 함께 쓴다.
    var measuredItemHeightPx by remember { mutableIntStateOf(0) }
    val itemHeightPx = maxOf(with(density) { minItemHeight.toPx() }, measuredItemHeightPx.toFloat())
    val itemHeight = with(density) { itemHeightPx.toDp() }
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = initialValue)
    val currentOnValueSelected by rememberUpdatedState(onValueSelected)
    val fadeColor = MaterialTheme.colorScheme.surface

    val centerIndex =
        remember(listState, itemCount, itemHeightPx) {
            derivedStateOf {
                wheelCenterIndex(
                    firstVisibleItemIndex = listState.firstVisibleItemIndex,
                    firstVisibleItemScrollOffset = listState.firstVisibleItemScrollOffset,
                    itemHeightPx = itemHeightPx,
                    itemCount = itemCount,
                )
            }
        }

    LaunchedEffect(centerIndex) {
        snapshotFlow { centerIndex.value }.collect { currentOnValueSelected(it) }
    }

    Box(modifier = modifier.height(wheelHeight)) {
        Box(
            modifier =
                Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth()
                    .height(itemHeight)
                    .background(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(HeartGuardRadius.Button),
                    ).border(
                        width = HeartGuardBorderWidth.Divider,
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(HeartGuardRadius.Button),
                    ),
        )
        LazyColumn(
            state = listState,
            modifier =
                Modifier
                    .fillMaxSize()
                    .drawWithContent {
                        drawContent()
                        // 위·아래 끝을 배경색으로 서서히 가려 휠이 말려 들어가 보이게 한다.
                        val fadePx = fadeHeight.toPx()
                        drawRect(
                            brush =
                                Brush.verticalGradient(
                                    colors = listOf(fadeColor, Color.Transparent),
                                    startY = 0f,
                                    endY = fadePx,
                                ),
                            size = Size(size.width, fadePx),
                        )
                        drawRect(
                            brush =
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, fadeColor),
                                    startY = size.height - fadePx,
                                    endY = size.height,
                                ),
                            topLeft = Offset(0f, size.height - fadePx),
                            size = Size(size.width, fadePx),
                        )
                    },
            // 위·아래 여백을 (휠 높이 - 항목 높이) / 2로 두어 첫·끝 항목도 가운데 띠에 올 수 있게 한다.
            contentPadding = PaddingValues(vertical = ((wheelHeight - itemHeight) / 2).coerceAtLeast(0.dp)),
            flingBehavior = rememberSnapFlingBehavior(lazyListState = listState),
        ) {
            items(itemCount) { index ->
                val isSelected = index == centerIndex.value
                Box(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .heightIn(min = minItemHeight)
                            .onSizeChanged { size -> measuredItemHeightPx = size.height },
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "%02d".format(index),
                        color =
                            if (isSelected) {
                                MaterialTheme.extraColors.strongText
                            } else {
                                MaterialTheme.extraColors.homeMutedText
                            },
                        style =
                            MaterialTheme.typography.titleLarge.copy(
                                fontWeight =
                                    if (isSelected) {
                                        FontWeight.Bold
                                    } else {
                                        FontWeight.Medium
                                    },
                            ),
                    )
                }
            }
        }
    }
}

/**
 * 스크롤 위치로 가운데 선택 띠에 놓인 항목 번호를 구한다.
 * 항목 높이를 아직 잴 수 없으면(0 이하) 0을 돌려준다.
 */
internal fun wheelCenterIndex(
    firstVisibleItemIndex: Int,
    firstVisibleItemScrollOffset: Int,
    itemHeightPx: Float,
    itemCount: Int,
): Int {
    if (itemHeightPx <= 0f || itemCount <= 0) {
        return 0
    }
    val scrolledPx = firstVisibleItemIndex * itemHeightPx + firstVisibleItemScrollOffset
    return (scrolledPx / itemHeightPx).roundToInt().coerceIn(0, itemCount - 1)
}
