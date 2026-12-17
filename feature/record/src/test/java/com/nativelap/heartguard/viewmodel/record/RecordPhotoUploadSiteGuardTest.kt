package com.nativelap.heartguard.viewmodel.record

import com.nativelap.heartguard.core.network.ApiError
import com.nativelap.heartguard.core.network.ApiResult
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RecordPhotoUploadSiteGuardTest {
    @Test
    fun missingOrBlankSiteReturnsSiteNotSelectedWithoutUploading() =
        runBlocking {
            listOf(
                null to "site-123",
                "site-123" to null,
                "site-123" to "",
                "site-123" to "   ",
            ).forEach { (expectedSiteId, currentSiteId) ->
                var uploadStarted = false

                val result =
                    uploadRecordPhotosForSelectedSite(
                        expectedSelectedSiteId = expectedSiteId,
                        currentSelectedSiteId = currentSiteId,
                    ) {
                        uploadStarted = true
                        ApiResult.Success(Unit)
                    }

                assertEquals(ApiResult.Failure(ApiError.SiteNotSelected), result)
                assertFalse(uploadStarted)
            }
        }

    @Test
    fun selectedSiteAllowsPhotoUpload() =
        runBlocking {
            var uploadStarted = false

            val result =
                uploadRecordPhotosForSelectedSite(
                    expectedSelectedSiteId = "site-123",
                    currentSelectedSiteId = "site-123",
                ) {
                    uploadStarted = true
                    ApiResult.Success(Unit)
                }

            assertEquals(ApiResult.Success(Unit), result)
            assertTrue(uploadStarted)
        }

    @Test
    fun changedSiteReturnsSiteSelectionChangedWithoutUploading() =
        runBlocking {
            var uploadStarted = false

            val result =
                uploadRecordPhotosForSelectedSite(
                    expectedSelectedSiteId = "site-a",
                    currentSelectedSiteId = "site-b",
                ) {
                    uploadStarted = true
                    ApiResult.Success(Unit)
                }

            assertEquals(ApiResult.Failure(ApiError.SiteSelectionChanged), result)
            assertFalse(uploadStarted)
        }

    @Test
    fun siteSelectionErrorsDiscardCurrentDraftPhotoKeysButNetworkErrorsKeepThem() {
        listOf(ApiError.SiteNotSelected, ApiError.SiteSelectionChanged).forEach { error ->
            val uploadedPhotoKeys = mutableMapOf("photo-current" to "object-key-current")

            discardUploadedPhotoKeysForSiteSelectionFailure(
                error = error,
                photoUris = listOf("photo-current"),
                uploadedPhotoKeys = uploadedPhotoKeys,
            )

            assertTrue(uploadedPhotoKeys.isEmpty())
        }

        val uploadedPhotoKeys = mutableMapOf("photo-current" to "object-key-current")

        discardUploadedPhotoKeysForSiteSelectionFailure(
            error = ApiError.Network,
            photoUris = listOf("photo-current"),
            uploadedPhotoKeys = uploadedPhotoKeys,
        )

        assertEquals("object-key-current", uploadedPhotoKeys["photo-current"])
    }
}
