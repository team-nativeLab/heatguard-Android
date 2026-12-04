package com.nativelap.heartguard.domain.record.usecase

import com.nativelap.heartguard.core.network.ApiError
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RecordSubmissionErrorPolicyTest {
    @Test
    fun siteNotSelectedMeansRecordWasNotSaved() {
        assertTrue(ApiError.SiteNotSelected.isDefinitiveRecordSubmissionRejection())
    }

    @Test
    fun changedSiteMeansRecordWasNotSaved() {
        assertTrue(ApiError.SiteSelectionChanged.isDefinitiveRecordSubmissionRejection())
    }

    @Test
    fun networkFailureDoesNotProveRecordWasNotSaved() {
        assertFalse(ApiError.Network.isDefinitiveRecordSubmissionRejection())
    }

    @Test
    fun forbiddenHttpResponseUsesItsHttpErrorCodePolicy() {
        assertTrue(ApiError.Http(statusCode = 403, errorCode = "FORBIDDEN").isDefinitiveRecordSubmissionRejection())
    }
}
