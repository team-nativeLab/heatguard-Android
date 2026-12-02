package com.nativelap.heartguard.core.network

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.IOException

class ApiExecutorTest {
    @Test
    fun missingSelectedSiteRemainsDistinctFromNetworkFailure() =
        runBlocking {
            val result =
                ApiExecutor().execute<Unit> {
                    throw SiteNotSelectedException()
                }

            assertEquals(ApiResult.Failure(ApiError.SiteNotSelected), result)
        }

    @Test
    fun ioFailureRemainsNetworkFailure() =
        runBlocking {
            val result =
                ApiExecutor().execute<Unit> {
                    throw IOException("Connection failed")
                }

            assertEquals(ApiResult.Failure(ApiError.Network), result)
        }
}
