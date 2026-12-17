package com.nativelap.heartguard.view.component.history

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.res.stringResource
import com.nativelap.heartguard.domain.record.model.FieldRecordType
import com.nativelap.heartguard.feature.history.R
import com.nativelap.heartguard.viewmodel.history.RecordHistoryFilter
import com.nativelap.heartguard.feature.record.R as RecordR

// 기록 내역·상세 화면이 공통으로 쓰는 기록 유형 표시 규칙이다. 앱이 모르는 유형(null)은 "기타 기록"으로 보여준다.

@Composable
@ReadOnlyComposable
fun recordTypeTitleText(recordType: FieldRecordType?): String =
    when (recordType) {
        FieldRecordType.THERMOMETER -> stringResource(R.string.history_type_thermometer)
        FieldRecordType.WORK -> stringResource(R.string.history_type_work)
        FieldRecordType.REST -> stringResource(R.string.history_type_rest)
        null -> stringResource(R.string.history_type_unknown)
    }

@Composable
@ReadOnlyComposable
fun recordHistoryFilterText(filter: RecordHistoryFilter): String =
    when (filter) {
        RecordHistoryFilter.ALL -> stringResource(R.string.history_filter_all)
        RecordHistoryFilter.THERMOMETER -> stringResource(R.string.history_filter_temperature)
        RecordHistoryFilter.WORK -> stringResource(R.string.history_filter_work_photo)
        RecordHistoryFilter.REST -> stringResource(R.string.history_filter_rest_photo)
    }

@DrawableRes
fun recordTypeIconRes(recordType: FieldRecordType?): Int =
    when (recordType) {
        FieldRecordType.WORK -> RecordR.drawable.record_work_photo

        FieldRecordType.REST -> RecordR.drawable.record_rest_photo

        FieldRecordType.THERMOMETER,
        null,
        -> RecordR.drawable.record_type_thermometer
    }
