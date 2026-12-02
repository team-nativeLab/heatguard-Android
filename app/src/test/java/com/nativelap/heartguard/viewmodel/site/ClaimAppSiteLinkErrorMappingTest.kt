package com.nativelap.heartguard.viewmodel.site

import com.nativelap.heartguard.core.network.ApiError
import org.junit.Assert.assertEquals
import org.junit.Test

class ClaimAppSiteLinkErrorMappingTest {
    @Test
    fun siteSelectionAndNetworkFailuresRemainDistinct() {
        assertEquals(
            ClaimAppSiteLinkFailure.SITE_NOT_SELECTED,
            ApiError.SiteNotSelected.toClaimAppSiteLinkFailure(),
        )
        assertEquals(
            ClaimAppSiteLinkFailure.NETWORK,
            ApiError.Network.toClaimAppSiteLinkFailure(),
        )
        assertEquals(
            ClaimAppSiteLinkFailure.GENERIC,
            ApiError.TeamNotSelected.toClaimAppSiteLinkFailure(),
        )
    }
}
