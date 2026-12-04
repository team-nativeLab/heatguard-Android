package com.nativelap.heartguard.data.record

import com.nativelap.heartguard.core.network.ApiAuthentication
import com.nativelap.heartguard.core.network.ApiError
import com.nativelap.heartguard.core.network.ApiExecutor
import com.nativelap.heartguard.core.network.ApiResult
import com.nativelap.heartguard.core.network.ApiRetrofitFactory
import com.nativelap.heartguard.core.network.BearerTokenInterceptor
import com.nativelap.heartguard.core.network.di.NetworkModule
import com.nativelap.heartguard.core.network.map
import com.nativelap.heartguard.core.session.SessionManager
import com.nativelap.heartguard.core.session.SessionRole
import com.nativelap.heartguard.core.session.TokenStorage
import com.nativelap.heartguard.data.record.di.RecordDataModule
import com.nativelap.heartguard.data.record.dto.RecordRequestDto
import com.nativelap.heartguard.data.record.remote.ExternalUploadService
import com.nativelap.heartguard.data.record.remote.RecordRemoteDataSourceImpl
import com.nativelap.heartguard.data.record.remote.UploadApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test
import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader
import java.net.ServerSocket
import java.net.Socket
import java.nio.charset.StandardCharsets
import java.util.concurrent.atomic.AtomicReference

class RecordSiteScopeApiTest {
    @Test
    fun selectedSiteIsAttachedToRecordRequest() =
        runBlocking {
            val fixture = createFixture(selectedSiteId = SELECTED_SITE_ID)
            fixture.use { testFixture ->
                val result = testFixture.submitRecord()

                assertEquals(ApiResult.Success(Unit), result)
                assertEquals(
                    SELECTED_SITE_ID,
                    testFixture.networkRequest
                        .get()
                        ?.headers
                        ?.get(SITE_ID_HEADER.lowercase()),
                )
            }
        }

    @Test
    fun missingSiteIsRejectedBeforeNetworkRequest() =
        runBlocking {
            val fixture = createFixture(selectedSiteId = null)
            fixture.use { testFixture ->
                val result = testFixture.submitRecord()

                assertEquals(ApiResult.Failure(ApiError.SiteNotSelected), result)
                assertNull(testFixture.networkRequest.get())
            }
        }

    @Test
    fun siteChangeAfterUploadSnapshotIsRejectedBeforeRecordRequest() =
        runBlocking {
            val fixture = createFixture(selectedSiteId = SELECTED_SITE_ID)
            fixture.use { testFixture ->
                testFixture.tokenStorage.selectSite(NEW_SITE_ID)

                val result = testFixture.submitRecord(expectedSelectedSiteId = SELECTED_SITE_ID)

                assertEquals(ApiResult.Failure(ApiError.SiteSelectionChanged), result)
                assertNull(testFixture.networkRequest.get())
            }
        }

    @Test
    fun ioFailureRemainsNetworkFailure() =
        runBlocking {
            val fixture =
                createFixture(
                    selectedSiteId = SELECTED_SITE_ID,
                    networkFailure = IOException("Connection failed"),
                )
            fixture.use { testFixture ->
                assertEquals(ApiResult.Failure(ApiError.Network), testFixture.submitRecord())
            }
        }

    @Test
    fun forbiddenHttpResponseRemainsHttpFailure() =
        runBlocking {
            val fixture =
                createFixture(
                    selectedSiteId = SELECTED_SITE_ID,
                    responseCode = HTTP_FORBIDDEN,
                    responseBody = """{"success":false,"error":{"code":"FORBIDDEN"}}""",
                )
            fixture.use { testFixture ->
                assertEquals(
                    ApiResult.Failure(ApiError.Http(HTTP_FORBIDDEN, FORBIDDEN_ERROR_CODE)),
                    testFixture.submitRecord(),
                )
                assertNotNull(testFixture.networkRequest.get())
            }
        }

    private suspend fun Fixture.submitRecord(expectedSelectedSiteId: String = SELECTED_SITE_ID): ApiResult<Unit> =
        recordDataSource
            .submitRecord(
                request =
                    RecordRequestDto(
                        type = "THERMOMETER",
                        photoKeys = emptyList(),
                        measuredAt = "2026-12-04T09:00:00+09:00",
                    ),
                expectedSessionGeneration = sessionManager.getSnapshot().generation,
                expectedSelectedSiteId = expectedSelectedSiteId,
            ).map { Unit }

    private fun createFixture(
        selectedSiteId: String?,
        responseCode: Int = HTTP_OK,
        responseBody: String = SUCCESS_RESPONSE,
        networkFailure: IOException? = null,
    ): Fixture {
        val localServer = LocalHttpServer(responseCode, responseBody)
        val tokenStorage = FakeTokenStorage(selectedSiteId)
        val sessionManager =
            SessionManager(
                tokenStorage = tokenStorage,
                ioDispatcher = Dispatchers.Unconfined,
                sessionScopedDataCleaners = emptySet(),
            )
        runBlocking { sessionManager.initialize() }
        val networkRequest = localServer.recordedRequest
        val authenticatedClient =
            OkHttpClient
                .Builder()
                .addInterceptor(BearerTokenInterceptor(sessionManager))
                .addInterceptor { chain ->
                    if (networkFailure != null) {
                        throw networkFailure
                    }
                    chain.proceed(chain.request())
                }.build()
        val retrofitFactory =
            ApiRetrofitFactory(
                authenticatedApiClient = authenticatedClient,
                unauthenticatedApiClient = NetworkModule.provideUnauthenticatedApiClient(),
                weatherApiClient = authenticatedClient,
                sessionManager = sessionManager,
                json = NetworkModule.provideJson(),
            )
        val recordApiService =
            RecordDataModule.createRecordApiService(
                apiRetrofitFactory = retrofitFactory,
                baseUrl = localServer.baseUrl,
            )
        val uploadApiService =
            retrofitFactory.createService(
                baseUrl = localServer.baseUrl,
                serviceClass = UploadApiService::class.java,
                authentication = ApiAuthentication.BEARER,
            )
        return Fixture(
            recordDataSource =
                RecordRemoteDataSourceImpl(
                    uploadApiService = uploadApiService,
                    recordApiService = recordApiService,
                    externalUploadService = ExternalUploadService(OkHttpClient()),
                    apiExecutor = ApiExecutor(),
                ),
            sessionManager = sessionManager,
            networkRequest = networkRequest,
            localServer = localServer,
            tokenStorage = tokenStorage,
        )
    }

    private data class Fixture(
        val recordDataSource: RecordRemoteDataSourceImpl,
        val sessionManager: SessionManager,
        val networkRequest: AtomicReference<RecordedRequest?>,
        private val localServer: LocalHttpServer,
        val tokenStorage: FakeTokenStorage,
    ) : AutoCloseable {
        override fun close() = localServer.close()
    }

    private class LocalHttpServer(
        private val responseCode: Int,
        private val responseBody: String,
    ) : AutoCloseable {
        private val serverSocket = ServerSocket(0)
        val baseUrl: String = "http://127.0.0.1:${serverSocket.localPort}/"
        val recordedRequest = AtomicReference<RecordedRequest?>()
        private val responseThread =
            Thread {
                try {
                    serverSocket.accept().use { clientSocket ->
                        clientSocket.soTimeout = SERVER_TIMEOUT_MILLISECONDS
                        recordedRequest.set(readRequest(clientSocket))
                        writeResponse(clientSocket)
                    }
                } catch (exception: IOException) {
                    if (!serverSocket.isClosed) {
                        throw AssertionError("Local HTTP server failed", exception)
                    }
                }
            }.apply(Thread::start)

        override fun close() {
            serverSocket.close()
            responseThread.join(SERVER_TIMEOUT_MILLISECONDS.toLong())
            check(!responseThread.isAlive) { "Local HTTP server did not finish" }
        }

        private fun readRequest(clientSocket: Socket): RecordedRequest {
            val input = BufferedReader(InputStreamReader(clientSocket.getInputStream(), StandardCharsets.ISO_8859_1))
            val requestLine = input.readLine() ?: error("Request line is missing")
            val headers = mutableMapOf<String, String>()
            while (true) {
                val line = input.readLine() ?: error("Request headers ended unexpectedly")
                if (line.isEmpty()) break
                val separatorIndex = line.indexOf(':')
                if (separatorIndex > 0) {
                    headers[line.substring(0, separatorIndex).lowercase()] = line.substring(separatorIndex + 1).trim()
                }
            }
            val contentLength = headers["content-length"]?.toIntOrNull() ?: 0
            repeat(contentLength) {
                check(input.read() != -1) { "Request body ended unexpectedly" }
            }
            return RecordedRequest(requestLine, headers)
        }

        private fun writeResponse(clientSocket: Socket) {
            val responseBytes = responseBody.toByteArray(StandardCharsets.UTF_8)
            val statusText = if (responseCode == HTTP_OK) "OK" else "Forbidden"
            val responseHeaders =
                "HTTP/1.1 $responseCode $statusText\r\n" +
                    "Content-Type: application/json; charset=utf-8\r\n" +
                    "Content-Length: ${responseBytes.size}\r\n" +
                    "Connection: close\r\n\r\n"
            clientSocket.getOutputStream().apply {
                write(responseHeaders.toByteArray(StandardCharsets.ISO_8859_1))
                write(responseBytes)
                flush()
            }
        }
    }

    private data class RecordedRequest(
        val requestLine: String,
        val headers: Map<String, String>,
    )

    private class FakeTokenStorage(
        private var selectedSiteId: String?,
    ) : TokenStorage {
        override fun readAccessToken(): String = ACCESS_TOKEN

        override fun saveAccessToken(accessToken: String) = Unit

        override fun readSessionRole(): SessionRole = SessionRole.TEAM_MEMBER

        override fun readSelectedSiteId(): String? = selectedSiteId

        fun selectSite(siteId: String) {
            selectedSiteId = siteId
        }

        override fun clear() = Unit
    }

    private companion object {
        const val ACCESS_TOKEN = "record-test-token"
        const val SELECTED_SITE_ID = "site-123"
        const val NEW_SITE_ID = "site-456"
        const val SITE_ID_HEADER = "X-Site-Id"
        const val HTTP_OK = 200
        const val HTTP_FORBIDDEN = 403
        const val FORBIDDEN_ERROR_CODE = "FORBIDDEN"
        const val SERVER_TIMEOUT_MILLISECONDS = 5_000
        const val SUCCESS_RESPONSE = """{"success":true,"data":{"recordId":"record-123"}}"""
    }
}
