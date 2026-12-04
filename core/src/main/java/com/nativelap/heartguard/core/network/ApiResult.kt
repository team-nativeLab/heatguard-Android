package com.nativelap.heartguard.core.network

/** 원격 호출의 성공 또는 공통 오류를 표현한다. */
sealed interface ApiResult<out Value> {
    data class Success<Value>(
        val value: Value,
    ) : ApiResult<Value>

    data class Failure(
        val error: ApiError,
    ) : ApiResult<Nothing>
}

/** HTTP 응답, 연결, 변환 과정에서 발생한 앱 내부 공통 오류다. */
sealed interface ApiError {
    // 서버 본문이 없거나 오류 JSON이 아니면 errorCode와 errorMessage는 null이다.
    data class Http(
        val statusCode: Int,
        val errorCode: String? = null,
        val errorMessage: String? = null,
    ) : ApiError

    data object Network : ApiError

    // 요청을 만든 세션이 전송 전에 끝나 요청을 보내지 않았다. 화면에 오류로 노출하지 않는다.
    data object SessionChanged : ApiError

    data object SiteNotSelected : ApiError

    data object SiteSelectionChanged : ApiError

    data object TeamNotSelected : ApiError

    data object Serialization : ApiError

    data class ServerRejected(
        val errorCode: String,
        val errorMessage: String? = null,
    ) : ApiError

    data object LocalStorage : ApiError

    data object Unknown : ApiError
}

/** RepositoryImpl이 RemoteDataSource의 DTO 결과를 도메인 모델로 바꿀 때 쓰는 공통 변환이다.
 * Failure는 그대로 통과시키고 Success 값만 [transform]한다 — 여러 RepositoryImpl에 흩어져 있던
 * `when (result) { is Success -> Success(mapper); is Failure -> result }` 반복을 대신한다. */
inline fun <Value, MappedValue> ApiResult<Value>.map(transform: (Value) -> MappedValue): ApiResult<MappedValue> =
    when (this) {
        is ApiResult.Success -> ApiResult.Success(transform(value))
        is ApiResult.Failure -> this
    }
