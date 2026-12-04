package com.nativelap.heartguard.data.site.remote

import android.os.Trace
import com.nativelap.heartguard.core.network.ApiExecutor
import com.nativelap.heartguard.core.network.ApiResult
import com.nativelap.heartguard.core.network.requireSuccessData
import com.nativelap.heartguard.data.site.dto.CurrentLocationWeatherRequestDto
import com.nativelap.heartguard.data.site.dto.CurrentLocationWeatherResponseDto
import com.nativelap.heartguard.data.site.dto.TeamSiteResponseDto
import java.util.concurrent.atomic.AtomicInteger
import javax.inject.Inject

class TeamSiteRemoteDataSourceImpl
    @Inject
    constructor(
        private val teamSiteApiService: TeamSiteApiService,
        private val teamWeatherApiService: TeamWeatherApiService,
        private val apiExecutor: ApiExecutor,
    ) : TeamSiteRemoteDataSource {
        override suspend fun getTeamSite(): ApiResult<TeamSiteResponseDto> =
            apiExecutor
                .execute {
                    teamSiteApiService.getTeamSite()
                }.requireSuccessData()

        override suspend fun getCurrentLocationWeather(
            request: CurrentLocationWeatherRequestDto,
        ): ApiResult<CurrentLocationWeatherResponseDto> =
            apiExecutor
                .execute {
                    val remoteCallTraceCookie = nextRemoteCallTraceCookie()
                    Trace.beginAsyncSection(TRACE_WEATHER_REMOTE_CALL, remoteCallTraceCookie)
                    try {
                        teamWeatherApiService.getCurrentLocationWeather(request)
                    } finally {
                        Trace.endAsyncSection(TRACE_WEATHER_REMOTE_CALL, remoteCallTraceCookie)
                    }
                }.requireSuccessData()

        private companion object {
            const val TRACE_WEATHER_REMOTE_CALL = "home_weather_remote_call"

            val remoteCallTraceCookieSequence = AtomicInteger()

            fun nextRemoteCallTraceCookie(): Int = remoteCallTraceCookieSequence.incrementAndGet()
        }
    }
