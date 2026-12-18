package com.nativelap.heartguard.view.component

import org.junit.Assert.assertEquals
import org.junit.Test

class HeartGuardTimeWheelPickerTest {
    // 44dp 항목을 3배 밀도로 잰 높이라고 가정한다.
    private val itemHeightPx = 132f

    @Test
    fun wheelCenterIndex_isZero_whenWheelIsAtTop() {
        assertEquals(0, wheelCenterIndex(0, 0, itemHeightPx, 24))
    }

    @Test
    fun wheelCenterIndex_followsFirstVisibleItem_atHourBoundaries() {
        assertEquals(1, wheelCenterIndex(1, 0, itemHeightPx, 24))
        assertEquals(22, wheelCenterIndex(22, 0, itemHeightPx, 24))
        assertEquals(23, wheelCenterIndex(23, 0, itemHeightPx, 24))
    }

    @Test
    fun wheelCenterIndex_reachesLastMinute() {
        assertEquals(59, wheelCenterIndex(59, 0, itemHeightPx, 60))
    }

    @Test
    fun wheelCenterIndex_clampsToLastItem_whenScrolledPastEnd() {
        assertEquals(23, wheelCenterIndex(30, 0, itemHeightPx, 24))
    }

    @Test
    fun wheelCenterIndex_roundsToNearestItem_whileScrolling() {
        // 항목 높이의 절반 미만이면 위 항목, 절반 이상이면 아래 항목이 가운데에 온다.
        assertEquals(0, wheelCenterIndex(0, 60, itemHeightPx, 24))
        assertEquals(1, wheelCenterIndex(0, 70, itemHeightPx, 24))
        // 정확히 절반이면 아래 항목(22.5 -> 23)으로 본다.
        assertEquals(23, wheelCenterIndex(22, 66, itemHeightPx, 24))
    }

    @Test
    fun wheelCenterIndex_isZero_beforeItemHeightIsMeasured() {
        assertEquals(0, wheelCenterIndex(5, 10, 0f, 24))
    }
}
