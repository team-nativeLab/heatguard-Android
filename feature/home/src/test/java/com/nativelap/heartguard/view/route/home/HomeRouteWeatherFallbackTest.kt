package com.nativelap.heartguard.view.route.home

import com.nativelap.heartguard.core.network.ApiError
import com.nativelap.heartguard.feature.home.R
import com.nativelap.heartguard.viewmodel.home.SiteStatusUiModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import com.nativelap.heartguard.designsystem.R as DesignSystemR

class HomeRouteWeatherFallbackTest {
    @Test
    fun siteNotSelectedUsesSiteSelectionMessage() {
        assertEquals(
            DesignSystemR.string.site_not_selected,
            homeLoadFailureMessageResource(ApiError.SiteNotSelected),
        )
    }

    @Test
    fun networkFailureKeepsNetworkSpecificMessage() {
        assertEquals(
            R.string.home_network_failure,
            homeLoadFailureMessageResource(ApiError.Network),
        )
    }

    @Test
    fun otherApiFailuresUseGenericHomeMessage() {
        assertEquals(
            R.string.home_load_failure,
            homeLoadFailureMessageResource(ApiError.Http(statusCode = 500)),
        )
    }

    @Test
    fun freshTimestampWithoutVisibleWeatherDoesNotQualifyAsSiteFallback() {
        val siteStatus =
            SiteStatusUiModel(
                weatherObservedAt = "2026-11-11T06:00:00Z",
                heatLevel = 1,
                temperatureDelta = "+1",
            )

        assertFalse(siteStatus.hasWeatherValueToDisplay())
    }

    @Test
    fun visibleTemperatureQualifiesAsSiteFallback() {
        val siteStatus =
            SiteStatusUiModel(
                temperature = "22",
                weatherObservedAt = "2026-11-11T06:00:00Z",
            )

        assertTrue(siteStatus.hasWeatherValueToDisplay())
    }
}
