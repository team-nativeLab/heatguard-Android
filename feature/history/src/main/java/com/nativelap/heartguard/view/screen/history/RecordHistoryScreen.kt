package com.nativelap.heartguard.view.screen.history

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nativelap.heartguard.domain.record.model.FieldRecordType
import com.nativelap.heartguard.domain.record.model.PendingRecordSubmission
import com.nativelap.heartguard.domain.record.model.RecordHistoryEntry
import com.nativelap.heartguard.feature.history.R
import com.nativelap.heartguard.ui.theme.HeartGuardSpacing
import com.nativelap.heartguard.ui.theme.HeartGuardTheme
import com.nativelap.heartguard.ui.theme.extraColors
import com.nativelap.heartguard.view.component.BottomActionBar
import com.nativelap.heartguard.view.component.LoadErrorCard
import com.nativelap.heartguard.view.component.RecordType
import com.nativelap.heartguard.view.component.ResponsivePageContent
import com.nativelap.heartguard.view.component.account.WithdrawTopBar
import com.nativelap.heartguard.view.component.history.PendingRecordSubmissionCard
import com.nativelap.heartguard.view.component.history.RecordHistoryCountSummaryCard
import com.nativelap.heartguard.view.component.history.RecordHistoryDateStripCard
import com.nativelap.heartguard.view.component.history.RecordHistoryDayCard
import com.nativelap.heartguard.view.component.history.RecordHistoryDayHeader
import com.nativelap.heartguard.view.component.history.RecordHistoryEmptyState
import com.nativelap.heartguard.view.component.history.RecordHistoryFilterRow
import com.nativelap.heartguard.view.component.list.LoadMoreWhenNearEnd
import com.nativelap.heartguard.view.component.list.pagedListFooter
import com.nativelap.heartguard.view.component.temperature.RecordSaveButton
import com.nativelap.heartguard.viewmodel.history.RecordHistoryFilter
import com.nativelap.heartguard.viewmodel.history.RecordHistoryLoadState
import com.nativelap.heartguard.viewmodel.history.RecordHistoryScreenEvent
import com.nativelap.heartguard.viewmodel.history.RecordHistoryUiState
import java.time.LocalDate
import java.time.OffsetDateTime
import java.time.YearMonth
import com.nativelap.heartguard.designsystem.R as DesignSystemR
import com.nativelap.heartguard.feature.record.R as RecordR

/** Figma 20_기록내역_목록·23_기록내역_빈상태 화면이다. 날짜 카드·유형 필터·유형별 건수·선택한 날짜의 기록 목록을 보여준다.
 * 빈 결과일 때만 하단에 "기록하기" 버튼을 둔다. */
@Composable
fun RecordHistoryScreen(
    uiState: RecordHistoryUiState,
    onEvent: (RecordHistoryScreenEvent) -> Unit,
    modifier: Modifier = Modifier,
    temporaryDraftType: RecordType? = null,
    temporaryDraftSavedAt: OffsetDateTime? = null,
    pendingSubmissions: List<PendingRecordSubmission> = emptyList(),
    hasPendingLoadFailed: Boolean = false,
    hasPendingCleanup: Boolean = false,
) {
    val loadState = uiState.loadState
    val dayGroups = uiState.dayGroups
    val temporaryDraftDate = temporaryDraftSavedAt?.toLocalDate() ?: uiState.today
    // 임시 저장 행은 선택한 날짜에 저장한 기록일 때만 그 날 목록 맨 위에 보여준다.
    val visibleTemporaryDraftType =
        temporaryDraftType?.takeIf { draftType ->
            draftType.matches(uiState.selectedFilter) &&
                temporaryDraftDate == uiState.selectedDate
        }
    // 선택한 날짜에 남은 기록이 있으면 빈 상태 대신 계속 이어 받는다(필터로 걸러진 경우 포함).
    val isEmptyResult =
        loadState is RecordHistoryLoadState.Loaded &&
            dayGroups.isEmpty() &&
            visibleTemporaryDraftType == null &&
            !uiState.hasMore &&
            !uiState.hasLoadMoreError
    val listState = rememberLazyListState()
    LoadMoreWhenNearEnd(
        listState = listState,
        canLoadMore = uiState.hasMore && !uiState.isLoadingMore && !uiState.hasLoadMoreError,
        onLoadMore = { onEvent(RecordHistoryScreenEvent.LoadMore) },
    )

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.extraColors.pageBackground,
        bottomBar = {
            if (isEmptyResult) {
                BottomActionBar {
                    RecordSaveButton(
                        title = stringResource(R.string.history_create_record),
                        onClick = { onEvent(RecordHistoryScreenEvent.CreateRecordClicked) },
                    )
                }
            }
        },
    ) { innerPadding ->
        ResponsivePageContent(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
        ) {
            WithdrawTopBar(
                title = stringResource(R.string.history_title),
                backContentDescription = stringResource(DesignSystemR.string.common_back_description),
                onBackClick = { onEvent(RecordHistoryScreenEvent.BackClicked) },
            )

            LazyColumn(
                state = listState,
                modifier =
                    Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                contentPadding =
                    PaddingValues(
                        start = HeartGuardSpacing.AccountContentHorizontal,
                        end = HeartGuardSpacing.AccountContentHorizontal,
                        top = HeartGuardSpacing.Item,
                        bottom = HeartGuardSpacing.Section,
                    ),
            ) {
                spacedItem(key = "dateStrip") {
                    RecordHistoryDateStripCard(
                        selectedDate = uiState.selectedDate,
                        today = uiState.today,
                        weekDates = uiState.selectedWeekDates,
                        recordDayMarkers = uiState.recordDayMarkers,
                        onMonthClick = { onEvent(RecordHistoryScreenEvent.DatePickerClicked) },
                        onTodayClick = { onEvent(RecordHistoryScreenEvent.TodayClicked) },
                        onDateClick = { date ->
                            onEvent(RecordHistoryScreenEvent.DateSelected(date))
                        },
                    )
                }
                spacedItem(key = "filters") {
                    RecordHistoryFilterRow(
                        selectedFilter = uiState.selectedFilter,
                        onFilterClick = { filter ->
                            onEvent(RecordHistoryScreenEvent.FilterSelected(filter))
                        },
                    )
                }

                if (hasPendingCleanup) {
                    spacedItem(key = "cleanup-warning") {
                        LoadErrorCard(
                            title = stringResource(RecordR.string.save_cleanup_title),
                            description = stringResource(RecordR.string.save_cleanup_description),
                            onRetryClick = { onEvent(RecordHistoryScreenEvent.PendingSubmissionsRetryClicked) },
                        )
                    }
                }
                if (hasPendingLoadFailed) {
                    spacedItem(key = "pending-error") {
                        LoadErrorCard(
                            title = stringResource(RecordR.string.save_unknown_title),
                            description = stringResource(R.string.pending_submissions_load_failure),
                            onRetryClick = { onEvent(RecordHistoryScreenEvent.PendingSubmissionsRetryClicked) },
                        )
                    }
                }
                pendingSubmissions.forEach { pending ->
                    spacedItem(key = "pending-${pending.submissionId}") {
                        PendingRecordSubmissionCard(submission = pending)
                    }
                }

                when (loadState) {
                    RecordHistoryLoadState.Loading -> {
                        spacedItem(key = "loading") {
                            Box(
                                modifier =
                                    Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = HeartGuardSpacing.LargeSection),
                                contentAlignment = Alignment.Center,
                            ) {
                                CircularProgressIndicator()
                            }
                        }
                    }

                    RecordHistoryLoadState.Failed -> {
                        spacedItem(key = "error") {
                            LoadErrorCard(
                                title = stringResource(R.string.history_load_failure_title),
                                description = stringResource(R.string.history_load_failure_description),
                                onRetryClick = { onEvent(RecordHistoryScreenEvent.RetryClicked) },
                            )
                        }
                    }

                    is RecordHistoryLoadState.Loaded -> {
                        if (isEmptyResult) {
                            spacedItem(key = "empty") {
                                RecordHistoryEmptyState(selectedFilter = uiState.selectedFilter)
                            }
                        } else {
                            spacedItem(key = "counts") {
                                RecordHistoryCountSummaryCard(
                                    recordCounts = uiState.recordCounts,
                                    hasMoreRecords = uiState.hasMore,
                                )
                            }
                            val selectedDayGroup =
                                dayGroups.firstOrNull { dayGroup ->
                                    dayGroup.date == uiState.selectedDate
                                }
                            if (visibleTemporaryDraftType != null) {
                                spacedItem(key = "header-${uiState.selectedDate}") {
                                    RecordHistoryDayHeader(date = uiState.selectedDate, today = uiState.today)
                                }
                                val selectedEntries = selectedDayGroup?.entries.orEmpty()
                                item(key = "draft-${uiState.selectedDate}") {
                                    val draftSpacing = if (selectedEntries.isEmpty()) HeartGuardSpacing.Item else 0.dp
                                    RecordHistoryDayCard(
                                        recordEntries = emptyList(),
                                        temporaryDraftType = visibleTemporaryDraftType,
                                        temporaryDraftSavedAt = temporaryDraftSavedAt,
                                        onTemporaryDraftClick = {
                                            onEvent(RecordHistoryScreenEvent.TemporaryDraftClicked)
                                        },
                                        onRecordClick = {},
                                        isLast = selectedEntries.isEmpty(),
                                        modifier = Modifier.padding(bottom = draftSpacing),
                                    )
                                }
                                itemsIndexed(
                                    items = selectedEntries,
                                    key = { _, entry -> "record-${uiState.selectedDate}-${entry.recordId}" },
                                ) { index, entry ->
                                    val isLast = index == selectedEntries.lastIndex
                                    RecordHistoryDayCard(
                                        recordEntries = listOf(entry),
                                        onRecordClick = { id -> onEvent(RecordHistoryScreenEvent.RecordClicked(id)) },
                                        isFirst = false,
                                        isLast = isLast,
                                        modifier =
                                            Modifier.padding(
                                                bottom = if (isLast) HeartGuardSpacing.Item else 0.dp,
                                            ),
                                    )
                                }
                            }
                            dayGroups
                                .filterNot { dayGroup ->
                                    visibleTemporaryDraftType != null && dayGroup.date == uiState.selectedDate
                                }.forEach { dayGroup ->
                                    spacedItem(key = "header-${dayGroup.date}") {
                                        RecordHistoryDayHeader(date = dayGroup.date, today = uiState.today)
                                    }
                                    itemsIndexed(
                                        items = dayGroup.entries,
                                        key = { _, entry -> "record-${dayGroup.date}-${entry.recordId}" },
                                    ) { index, entry ->
                                        val isLast = index == dayGroup.entries.lastIndex
                                        RecordHistoryDayCard(
                                            recordEntries = listOf(entry),
                                            onRecordClick = { id ->
                                                onEvent(RecordHistoryScreenEvent.RecordClicked(id))
                                            },
                                            isFirst = index == 0,
                                            isLast = isLast,
                                            modifier =
                                                Modifier.padding(
                                                    bottom = if (isLast) HeartGuardSpacing.Item else 0.dp,
                                                ),
                                        )
                                    }
                                }
                        }
                        pagedListFooter(
                            keyPrefix = "history",
                            isLoadingMore = uiState.isLoadingMore,
                            hasLoadMoreError = uiState.hasLoadMoreError,
                            canRetry = uiState.hasMore,
                            onRetryClick = { onEvent(RecordHistoryScreenEvent.LoadMore) },
                        )
                    }
                }
            }
        }
    }
}

private fun LazyListScope.spacedItem(
    key: String,
    content: @Composable LazyItemScope.() -> Unit,
) {
    item(key = key) {
        Box(Modifier.padding(bottom = HeartGuardSpacing.Item)) {
            content()
        }
    }
}

private fun RecordType.matches(filter: RecordHistoryFilter): Boolean =
    when (filter) {
        RecordHistoryFilter.ALL -> true
        RecordHistoryFilter.THERMOMETER -> this == RecordType.TEMPERATURE
        RecordHistoryFilter.WORK -> this == RecordType.WORK
        RecordHistoryFilter.REST -> this == RecordType.REST
    }

@Preview(showBackground = true, widthDp = 402, heightDp = 874)
@Composable
private fun RecordHistoryScreenLoadedPreview() {
    HeartGuardTheme {
        RecordHistoryScreen(
            uiState =
                RecordHistoryUiState(
                    today = LocalDate.of(2026, 9, 27),
                    selectedDate = LocalDate.of(2026, 9, 27),
                    visibleMonth = YearMonth.of(2026, 9),
                    loadState =
                        RecordHistoryLoadState.Loaded(
                            entries =
                                listOf(
                                    RecordHistoryEntry(
                                        recordId = "rec_01",
                                        type = FieldRecordType.THERMOMETER,
                                        temperature = 36.2,
                                        humidity = 65.0,
                                        apparentTemperature = 38.7,
                                        heatLevel = 1,
                                        photoCount = 1,
                                        photoUrls = emptyList(),
                                        memo = null,
                                        measuredAt = OffsetDateTime.parse("2026-09-27T14:02:00+09:00"),
                                    ),
                                    RecordHistoryEntry(
                                        recordId = "rec_02",
                                        type = FieldRecordType.REST,
                                        temperature = null,
                                        humidity = null,
                                        apparentTemperature = null,
                                        heatLevel = null,
                                        photoCount = 2,
                                        photoUrls = emptyList(),
                                        memo = null,
                                        measuredAt = OffsetDateTime.parse("2026-09-26T12:10:00+09:00"),
                                    ),
                                ),
                        ),
                ),
            onEvent = {},
        )
    }
}

@Preview(showBackground = true, widthDp = 402, heightDp = 874)
@Composable
private fun RecordHistoryScreenEmptyPreview() {
    HeartGuardTheme {
        RecordHistoryScreen(
            uiState =
                RecordHistoryUiState(
                    today = LocalDate.of(2026, 9, 27),
                    selectedDate = LocalDate.of(2026, 9, 27),
                    visibleMonth = YearMonth.of(2026, 9),
                    loadState = RecordHistoryLoadState.Loaded(entries = emptyList()),
                ),
            onEvent = {},
        )
    }
}
