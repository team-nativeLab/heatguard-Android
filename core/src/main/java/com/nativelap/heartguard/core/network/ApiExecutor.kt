package com.nativelap.heartguard.core.network

import kotlinx.coroutines.CancellationException
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

/** API 호출의 예상 가능한 실패를 공통 결과로 변환하고 취소를 보존한다. */
class ApiExecutor
    @Inject
    constructor() {
        suspend fun <Value> execute(request: suspend () -> Value): ApiResult<Value> =
            try {
                ApiResult.Success(request())
            } catch (cancellationException: CancellationException) {
                throw cancellationException
            } catch (httpException: HttpException) {
                val errorDetails = httpException.readErrorDetails()
                ApiResult.Failure(
                    ApiError.Http(
                        statusCode = httpException.code(),
                        errorCode = errorDetails?.code,
                        errorMessage = errorDetails?.message,
                    ),
                )
            } catch (_: SessionChangedException) {
                ApiResult.Failure(ApiError.SessionChanged)
            } catch (_: SiteNotSelectedException) {
                ApiResult.Failure(ApiError.SiteNotSelected)
            } catch (_: SiteSelectionChangedException) {
                ApiResult.Failure(ApiError.SiteSelectionChanged)
            } catch (_: TeamNotSelectedException) {
                ApiResult.Failure(ApiError.TeamNotSelected)
            } catch (_: IOException) {
                ApiResult.Failure(ApiError.Network)
            } catch (_: SerializationException) {
                ApiResult.Failure(ApiError.Serialization)
            } catch (_: Exception) {
                ApiResult.Failure(ApiError.Unknown)
            }

        // 오류 본문은 Retrofit이 이미 메모리에 버퍼링해 두었으므로 한 번 읽어도 안전하다.
        // 읽기·파싱에 실패해도 원래 HTTP 오류 변환을 막지 않도록 모든 실패를 null로 처리한다.
        private fun HttpException.readErrorDetails(): ApiEnvelopeError? {
            val errorBody = response()?.errorBody() ?: return null

            if (errorBody.contentLength() > ApiErrorCodeReader.MAX_ERROR_BODY_BYTES) {
                return null
            }

            return try {
                ApiErrorCodeReader.read(errorBody.string())
            } catch (_: IOException) {
                null
            }
        }
    }
