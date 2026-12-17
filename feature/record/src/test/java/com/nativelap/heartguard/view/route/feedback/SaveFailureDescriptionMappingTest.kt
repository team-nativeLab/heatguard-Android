package com.nativelap.heartguard.view.route.feedback

import com.nativelap.heartguard.core.network.ApiError
import com.nativelap.heartguard.feature.record.R
import org.junit.Assert.assertEquals
import org.junit.Test
import com.nativelap.heartguard.designsystem.R as DesignSystemR

class SaveFailureDescriptionMappingTest {
    @Test
    fun siteNotSelectedShowsSiteSelectionGuidanceAboveErrorDetails() {
        assertEquals(
            DesignSystemR.string.site_not_selected,
            ApiError.SiteNotSelected.saveFailureDescriptionResource(),
        )
        assertEquals(
            R.string.save_error_site_not_selected_detail,
            ApiError.SiteNotSelected.saveFailureDetailResource(),
        )
    }

    @Test
    fun networkFailureKeepsExistingNetworkGuidance() {
        assertEquals(
            R.string.save_failure_description,
            ApiError.Network.saveFailureDescriptionResource(),
        )
    }

    @Test
    fun forbiddenHttpFailureDoesNotBecomeSiteSelectionGuidance() {
        assertEquals(
            R.string.save_error_forbidden_description,
            ApiError.Http(statusCode = 403).saveFailureDescriptionResource(),
        )
        assertEquals(
            R.string.save_error_forbidden_description,
            ApiError.ServerRejected(errorCode = "FORBIDDEN").saveFailureDescriptionResource(),
        )
    }

    @Test
    fun changedSiteUsesDistinctGuidanceAndDefinitiveDetail() {
        assertEquals(
            R.string.save_error_site_selection_changed,
            ApiError.SiteSelectionChanged.saveFailureDescriptionResource(),
        )
        assertEquals(
            R.string.save_error_site_selection_changed_detail,
            ApiError.SiteSelectionChanged.saveFailureDetailResource(),
        )
    }
}
