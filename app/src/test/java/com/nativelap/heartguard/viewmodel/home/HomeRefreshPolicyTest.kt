package com.nativelap.heartguard.viewmodel.home

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Instant

class HomeRefreshPolicyTest {
    private val lastSuccessfulRefreshAt = Instant.parse("2026-12-01T00:00:00Z")

    @Test
    fun firstLoadIsNeverSkipped() {
        assertFalse(shouldSkipRefreshWithinHour(null, lastSuccessfulRefreshAt))
    }

    @Test
    fun refreshIsSkippedBeforeOneHour() {
        val now = lastSuccessfulRefreshAt.plusSeconds(3_599)

        assertTrue(shouldSkipRefreshWithinHour(lastSuccessfulRefreshAt, now))
    }

    @Test
    fun refreshIsAllowedAtOneHourBoundary() {
        val now = lastSuccessfulRefreshAt.plusSeconds(3_600)

        assertFalse(shouldSkipRefreshWithinHour(lastSuccessfulRefreshAt, now))
    }

    @Test
    fun refreshIsAllowedAfterOneHour() {
        val now = lastSuccessfulRefreshAt.plusSeconds(3_601)

        assertFalse(shouldSkipRefreshWithinHour(lastSuccessfulRefreshAt, now))
    }

    @Test
    fun explicitRetryIgnoresHourlyLimit() {
        val now = lastSuccessfulRefreshAt.plusSeconds(60)

        assertFalse(shouldSkipRefreshWithinHour(lastSuccessfulRefreshAt, now, isForced = true))
    }

    @Test
    fun futureRefreshTimeDoesNotSuppressRefresh() {
        val now = lastSuccessfulRefreshAt.minusSeconds(1)

        assertFalse(shouldSkipRefreshWithinHour(lastSuccessfulRefreshAt, now))
    }

    @Test
    fun overviewSuccessAndRecordFailureOnlyRefreshesRecordsOnReentry() {
        val policy = HomeRefreshPolicy()
        policy.recordOverviewSuccess(lastSuccessfulRefreshAt)

        val plan = policy.plan(lastSuccessfulRefreshAt.plusSeconds(30 * 60L))

        assertFalse(plan.refreshOverview)
        assertTrue(plan.refreshRecords)
        assertTrue(plan.hasRequests)
    }

    @Test
    fun recordSuccessAndOverviewFailureOnlyRefreshesOverviewOnReentry() {
        val policy = HomeRefreshPolicy()
        policy.recordRecordsSuccess(lastSuccessfulRefreshAt)

        val plan = policy.plan(lastSuccessfulRefreshAt.plusSeconds(30 * 60L))

        assertTrue(plan.refreshOverview)
        assertFalse(plan.refreshRecords)
        assertTrue(plan.hasRequests)
    }

    @Test
    fun overviewAndRecordSuccessExpireIndependentlyAtOneHour() {
        val policy = HomeRefreshPolicy()
        policy.recordOverviewSuccess(lastSuccessfulRefreshAt)
        policy.recordRecordsSuccess(lastSuccessfulRefreshAt.plusSeconds(60))

        val plan = policy.plan(lastSuccessfulRefreshAt.plusSeconds(3_600))

        assertTrue(plan.refreshOverview)
        assertFalse(plan.refreshRecords)
    }

    @Test
    fun resetMakesBothQueriesEligibleAgain() {
        val policy = HomeRefreshPolicy()
        policy.recordOverviewSuccess(lastSuccessfulRefreshAt)
        policy.recordRecordsSuccess(lastSuccessfulRefreshAt)

        policy.reset()
        val plan = policy.plan(lastSuccessfulRefreshAt.plusSeconds(60))

        assertTrue(plan.refreshOverview)
        assertTrue(plan.refreshRecords)
    }
}
