package com.nativelap.heartguard.view.screen.home

import androidx.annotation.DrawableRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nativelap.heartguard.feature.home.R
import com.nativelap.heartguard.ui.theme.HeartGuardComponentSize
import com.nativelap.heartguard.ui.theme.HeartGuardSpacing
import com.nativelap.heartguard.ui.theme.HeartGuardTheme
import com.nativelap.heartguard.ui.theme.extraColors
import com.nativelap.heartguard.view.component.BottomActionBar
import com.nativelap.heartguard.view.component.HeartGuardHeader
import com.nativelap.heartguard.view.component.home.CheckTimelineItem
import com.nativelap.heartguard.view.component.home.HomeAdditionalRecordCard
import com.nativelap.heartguard.view.component.home.HomeCheckTimeline
import com.nativelap.heartguard.view.component.home.HomeContactCard
import com.nativelap.heartguard.view.component.home.WeatherStatusCard
import com.nativelap.heartguard.view.component.temperature.RecordSaveButton
import com.nativelap.heartguard.designsystem.R as DesignSystemR
import com.nativelap.heartguard.designsystem.R as SharedR

/** Figma 홈 리디자인의 날씨, 점검, 연락처, 추가 기록 영역을 하나의 화면으로 조립한다. */
@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun HomeScreen(
    currentTemperature: String,
    feelsLikeTemperature: String,
    humidity: String,
    temperatureDelta: String,
    isTemperatureIncreasing: Boolean?,
    isTemperatureDeltaZero: Boolean,
    weatherValue: String,
    @DrawableRes weatherImageRes: Int,
    riskLabel: String,
    nextCheckDescription: String,
    checkTimelineItems: List<CheckTimelineItem>,
    onMenuClick: () -> Unit,
    onNotificationClick: () -> Unit,
    onManagerCallClick: () -> Unit,
    onEmergencyClick: () -> Unit,
    onFieldPhotoClick: () -> Unit,
    onRecordHistoryClick: () -> Unit,
    onChecklistClick: () -> Unit,
    onRecordClick: () -> Unit,
    modifier: Modifier = Modifier,
    hasUnreadNotifications: Boolean = false,
    isColdWaveAlert: Boolean = false,
    notice: String? = null,
    onNoticeRetry: (() -> Unit)? = null,
    weatherRetryLabel: String = "",
    isRefreshingWeather: Boolean = false,
    onRefreshWeather: (() -> Unit)? = null,
    weatherStatusTitle: String? = null,
) {
    val pullToRefreshState = rememberPullToRefreshState()

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.extraColors.pageBackground,
        bottomBar = {
            BottomActionBar {
                Box(modifier = Modifier.padding(top = HeartGuardSpacing.Tight / 2)) {
                    RecordSaveButton(
                        title = stringResource(R.string.home_record_action),
                        onClick = onRecordClick,
                        modifier = Modifier.testTag(HOME_RECORD_ACTION_TEST_TAG),
                    )
                }
            }
        },
    ) { innerPadding ->
        Box(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            contentAlignment = Alignment.TopCenter,
        ) {
            PullToRefreshBox(
                isRefreshing = isRefreshingWeather,
                onRefresh = { onRefreshWeather?.invoke() },
                modifier = Modifier.fillMaxSize(),
                state = pullToRefreshState,
                contentAlignment = Alignment.TopCenter,
                indicator = {
                    PullToRefreshDefaults.Indicator(
                        state = pullToRefreshState,
                        isRefreshing = isRefreshingWeather,
                        modifier = Modifier.align(Alignment.TopCenter),
                        containerColor = MaterialTheme.colorScheme.surface,
                        color = MaterialTheme.colorScheme.primary,
                    )
                },
            ) {
                LazyColumn(
                    modifier =
                        Modifier
                            .widthIn(max = HeartGuardComponentSize.PageContentMaxWidth)
                            .fillMaxSize()
                            .testTag(HOME_SCROLL_CONTENT_TEST_TAG),
                    contentPadding = PaddingValues(bottom = homeRecordActionContentGap),
                    verticalArrangement = Arrangement.spacedBy(HeartGuardSpacing.Compact),
                ) {
                    item {
                        HeartGuardHeader(
                            title = stringResource(DesignSystemR.string.brand_name),
                            menuPainter = painterResource(SharedR.drawable.menu_hamburger),
                            notificationPainter = painterResource(DesignSystemR.drawable.notification_bell),
                            hasUnreadNotifications = hasUnreadNotifications,
                            onMenuClick = onMenuClick,
                            onNotificationClick = onNotificationClick,
                        )
                    }

                    item {
                        WeatherStatusCard(
                            modifier =
                                Modifier.padding(
                                    top = HeartGuardSpacing.Section - HeartGuardSpacing.Compact,
                                ),
                            weatherPainter = painterResource(weatherImageRes),
                            weatherContentDescription = null,
                            statusTitle = weatherStatusTitle ?: stringResource(R.string.home_weather_status),
                            currentTemperature = currentTemperature,
                            feelsLikeTemperature = feelsLikeTemperature,
                            feelsLikeTemperatureLabel = stringResource(R.string.home_feels_like),
                            humidity = humidity,
                            humidityLabel = stringResource(SharedR.string.home_humidity),
                            weatherValue = weatherValue,
                            weatherLabel = stringResource(R.string.home_weather_label),
                            temperatureDeltaLabel = stringResource(R.string.home_temperature_change),
                            temperatureDelta = temperatureDelta,
                            riskLabel = riskLabel,
                            isTemperatureIncreasing = isTemperatureIncreasing,
                            isTemperatureDeltaZero = isTemperatureDeltaZero,
                            isColdWaveAlert = isColdWaveAlert,
                        )
                    }

                    if (notice != null) {
                        item {
                            val density = LocalDensity.current
                            val noticeTextHeightState = remember(notice) { mutableIntStateOf(0) }
                            val noticeTextLineCountState = remember(notice) { mutableIntStateOf(0) }
                            val noticeTextHeight =
                                with(density) {
                                    noticeTextHeightState.intValue.toDp()
                                }
                            val retryRowHeight =
                                maxOf(
                                    HeartGuardComponentSize.TouchTarget,
                                    noticeTextHeight,
                                )
                            // 48dp 재시도 영역 아래 남는 높이를 빼 안내 마지막 줄과 제목 사이를 약 32dp로 맞춘다.
                            val retryNoticeToDataRecordsGap =
                                when {
                                    onNoticeRetry == null -> {
                                        HeartGuardSpacing.HomeNoticeToDataRecords
                                    }

                                    noticeTextLineCountState.intValue == 1 && density.fontScale == 1f -> {
                                        HeartGuardSpacing.Tight
                                    }

                                    else -> {
                                        (
                                            HeartGuardSpacing.HomeNoticeToDataRecords -
                                                (retryRowHeight - noticeTextHeight)
                                        ).coerceAtLeast(HeartGuardSpacing.Tight)
                                    }
                                }

                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(retryNoticeToDataRecordsGap),
                            ) {
                                Row(
                                    modifier =
                                        Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = HeartGuardSpacing.HomeMetricCardHorizontal),
                                    horizontalArrangement = Arrangement.spacedBy(HeartGuardSpacing.Tight),
                                    verticalAlignment = Alignment.Top,
                                ) {
                                    Text(
                                        text = notice,
                                        modifier = if (onNoticeRetry != null) Modifier.weight(1f) else Modifier,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        style = MaterialTheme.typography.bodySmall,
                                        onTextLayout = { textLayoutResult: TextLayoutResult ->
                                            if (noticeTextHeightState.intValue != textLayoutResult.size.height) {
                                                noticeTextHeightState.intValue = textLayoutResult.size.height
                                            }
                                            if (noticeTextLineCountState.intValue != textLayoutResult.lineCount) {
                                                noticeTextLineCountState.intValue = textLayoutResult.lineCount
                                            }
                                        },
                                    )
                                    if (onNoticeRetry != null) {
                                        Box(
                                            modifier =
                                                Modifier
                                                    .widthIn(min = HeartGuardComponentSize.TouchTarget)
                                                    .heightIn(min = HeartGuardComponentSize.TouchTarget)
                                                    .clickable(
                                                        role = Role.Button,
                                                        onClick = onNoticeRetry,
                                                    ).padding(horizontal = HeartGuardSpacing.Tight),
                                            contentAlignment = Alignment.TopCenter,
                                        ) {
                                            Text(
                                                text = weatherRetryLabel,
                                                color = MaterialTheme.colorScheme.primary,
                                                style = MaterialTheme.typography.bodySmall,
                                                maxLines = 1,
                                            )
                                        }
                                    }
                                }

                                Text(
                                    text = stringResource(R.string.home_data_records),
                                    modifier =
                                        Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = HeartGuardSpacing.SectionTitleHorizontal),
                                    color = MaterialTheme.colorScheme.onBackground,
                                    style = MaterialTheme.typography.labelMedium,
                                )
                            }
                        }
                    }

                    if (notice == null) {
                        item {
                            Text(
                                text = stringResource(R.string.home_data_records),
                                modifier =
                                    Modifier
                                        .fillMaxWidth()
                                        .padding(
                                            start = HeartGuardSpacing.SectionTitleHorizontal,
                                            top = HeartGuardSpacing.Section - HeartGuardSpacing.Compact,
                                            end = HeartGuardSpacing.SectionTitleHorizontal,
                                        ),
                                color = MaterialTheme.colorScheme.onBackground,
                                style = MaterialTheme.typography.labelMedium,
                            )
                        }
                    }

                    item {
                        HomeCheckTimeline(
                            title = stringResource(R.string.home_today_check_title),
                            nextCheckDescription = nextCheckDescription,
                            items = checkTimelineItems,
                            onClick = onChecklistClick,
                            modifier = Modifier.padding(horizontal = HeartGuardSpacing.HomeContentHorizontal),
                        )
                    }

                    item {
                        HomeContactCard(
                            managerTitle = stringResource(R.string.home_manager_call),
                            managerDescription = stringResource(R.string.home_manager_call_description),
                            emergencyTitle = stringResource(R.string.home_emergency_call),
                            emergencyDescription = stringResource(R.string.home_emergency_call_description),
                            onManagerClick = onManagerCallClick,
                            onEmergencyClick = onEmergencyClick,
                            modifier =
                                Modifier.padding(
                                    start = HeartGuardSpacing.HomeContentHorizontal,
                                    top = HeartGuardSpacing.Compact,
                                    end = HeartGuardSpacing.HomeContentHorizontal,
                                ),
                        )
                    }

                    item {
                        Text(
                            text = stringResource(R.string.home_additional_records),
                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .padding(
                                        start = HeartGuardSpacing.SectionTitleHorizontal,
                                        top = HeartGuardSpacing.Compact,
                                        end = HeartGuardSpacing.SectionTitleHorizontal,
                                    ),
                            color = MaterialTheme.colorScheme.onBackground,
                            style = MaterialTheme.typography.labelMedium,
                        )
                    }

                    item {
                        HomeAdditionalRecordCard(
                            title = stringResource(SharedR.string.home_field_photo),
                            description = stringResource(R.string.home_field_photo_description),
                            iconPainter = painterResource(R.drawable.ic_home_photo),
                            onClick = onFieldPhotoClick,
                            modifier = Modifier.padding(horizontal = HeartGuardSpacing.HomeContentHorizontal),
                        )
                    }

                    item {
                        HomeAdditionalRecordCard(
                            title = stringResource(R.string.home_record_history),
                            description = stringResource(R.string.home_record_history_description),
                            iconPainter = painterResource(R.drawable.ic_home_history),
                            onClick = onRecordHistoryClick,
                            modifier =
                                Modifier
                                    .padding(horizontal = HeartGuardSpacing.HomeContentHorizontal)
                                    .testTag(HOME_RECORD_HISTORY_CARD_TEST_TAG),
                        )
                    }
                }
            }
        }
    }
}

private const val HOME_RECORD_ACTION_TEST_TAG = "home-record-action"
private const val HOME_SCROLL_CONTENT_TEST_TAG = "home-scroll-content"
private const val HOME_RECORD_HISTORY_CARD_TEST_TAG = "home-record-history-card"
private val homeRecordActionContentGap = 10.dp

@Preview(showBackground = true, widthDp = 402, heightDp = 978)
@Composable
private fun HomeScreenPreview() {
    HeartGuardTheme {
        HomeScreen(
            currentTemperature = "47.5°C",
            feelsLikeTemperature = "40.5°C",
            humidity = "55%",
            temperatureDelta = "+3.2°C",
            isTemperatureIncreasing = true,
            isTemperatureDeltaZero = false,
            weatherValue = "맑음",
            weatherImageRes = R.drawable.weather_sunny,
            riskLabel = "폭염 주의 단계",
            nextCheckDescription = "다음 체크까지 57분 · 22:00 예정",
            checkTimelineItems =
                listOf(
                    CheckTimelineItem("08시", isCompleted = false),
                    CheckTimelineItem("10시", isCompleted = false),
                    CheckTimelineItem("12시", isCompleted = false, isCurrent = true),
                    CheckTimelineItem("14시", isCompleted = false),
                ),
            onMenuClick = {},
            onNotificationClick = {},
            onManagerCallClick = {},
            onEmergencyClick = {},
            onFieldPhotoClick = {},
            onRecordHistoryClick = {},
            onChecklistClick = {},
            onRecordClick = {},
        )
    }
}
