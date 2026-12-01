package com.nativelap.heartguard.viewmodel.home

import java.time.Duration
import java.time.Instant

internal fun shouldSkipRefreshWithinHour(
    lastSuccessfulRefreshAt: Instant?,
    now: Instant,
    isForced: Boolean = false,
): Boolean {
    if (isForced) {
        return false
    }
    val completedAt = lastSuccessfulRefreshAt ?: return false
    if (completedAt.isAfter(now)) {
        return false
    }
    return Duration.between(completedAt, now) < HOME_REFRESH_INTERVAL
}

private val HOME_REFRESH_INTERVAL: Duration = Duration.ofHours(1)

internal data class HomeRefreshPlan(
    val refreshOverview: Boolean,
    val refreshRecords: Boolean,
) {
    val hasRequests: Boolean
        get() = refreshOverview || refreshRecords
}

internal class HomeRefreshPolicy {
    private var lastSuccessfulOverviewRefreshAt: Instant? = null
    private var lastSuccessfulRecordRefreshAt: Instant? = null

    fun plan(now: Instant): HomeRefreshPlan =
        HomeRefreshPlan(
            refreshOverview = !shouldSkipRefreshWithinHour(lastSuccessfulOverviewRefreshAt, now),
            refreshRecords = !shouldSkipRefreshWithinHour(lastSuccessfulRecordRefreshAt, now),
        )

    fun recordOverviewSuccess(at: Instant) {
        lastSuccessfulOverviewRefreshAt = at
    }

    fun recordRecordsSuccess(at: Instant) {
        lastSuccessfulRecordRefreshAt = at
    }

    fun reset() {
        lastSuccessfulOverviewRefreshAt = null
        lastSuccessfulRecordRefreshAt = null
    }
}
