package com.nativelap.heartguard.view.component.history

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nativelap.heartguard.domain.record.model.FieldRecordType
import com.nativelap.heartguard.domain.record.model.RecordHistoryEntry
import com.nativelap.heartguard.ui.theme.HeartGuardBorderWidth
import com.nativelap.heartguard.ui.theme.HeartGuardRadius
import com.nativelap.heartguard.ui.theme.HeartGuardTheme
import com.nativelap.heartguard.ui.theme.extraColors
import com.nativelap.heartguard.view.component.RecordType
import com.nativelap.heartguard.view.component.heartGuardCardShadow
import java.time.OffsetDateTime

/**
 * 같은 날 기록 한 행을 그린다(Figma 20). 묶음의 첫 행과 마지막 행만 그림자를 주고, 가운데 행은 면만 그린다.
 * 행은 LazyColumn 항목 하나씩이므로 목록 항목 수를 바꾸지 않아 끝 근처 추가 로딩 판정이 그대로 유지된다.
 */
@Composable
fun RecordHistoryDayCard(
    recordEntries: List<RecordHistoryEntry>,
    onRecordClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    temporaryDraftType: RecordType? = null,
    temporaryDraftSavedAt: OffsetDateTime? = null,
    onTemporaryDraftClick: () -> Unit = {},
    isFirst: Boolean = true,
    isLast: Boolean = true,
) {
    val groupShape =
        RoundedCornerShape(
            topStart = if (isFirst) HeartGuardRadius.Card else 0.dp,
            topEnd = if (isFirst) HeartGuardRadius.Card else 0.dp,
            bottomStart = if (isLast) HeartGuardRadius.Card else 0.dp,
            bottomEnd = if (isLast) HeartGuardRadius.Card else 0.dp,
        )
    // 가운데 행에 그림자를 주면 위아래 행 사이에 어두운 띠가 생기므로 그림자는 첫 행과 마지막 행에만 준다.
    val rowModifier =
        if (isFirst || isLast) {
            modifier.heartGuardCardShadow(shape = groupShape)
        } else {
            modifier
        }
    Surface(
        modifier = rowModifier.fillMaxWidth(),
        shape = groupShape,
        color = MaterialTheme.colorScheme.surface,
    ) {
        Column {
            if (!isFirst) {
                HorizontalDivider(
                    modifier = Modifier.fillMaxWidth(),
                    thickness = HeartGuardBorderWidth.Divider,
                    color = MaterialTheme.extraColors.cardBorder,
                )
            }
            if (temporaryDraftType != null) {
                RecordHistoryTemporaryDraftRow(
                    recordType = temporaryDraftType,
                    savedAt = temporaryDraftSavedAt,
                    onClick = onTemporaryDraftClick,
                )
            }
            recordEntries.forEachIndexed { entryIndex, recordEntry ->
                if (entryIndex > 0 || temporaryDraftType != null) {
                    HorizontalDivider(
                        modifier = Modifier.fillMaxWidth(),
                        thickness = HeartGuardBorderWidth.Divider,
                        color = MaterialTheme.extraColors.cardBorder,
                    )
                }
                RecordHistoryRow(
                    recordEntry = recordEntry,
                    onClick = { onRecordClick(recordEntry.recordId) },
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun RecordHistoryDayCardPreview() {
    HeartGuardTheme {
        RecordHistoryDayCard(
            recordEntries =
                listOf(
                    RecordHistoryEntry(
                        recordId = "rec_01",
                        type = FieldRecordType.WORK,
                        temperature = null,
                        humidity = null,
                        apparentTemperature = null,
                        heatLevel = null,
                        photoCount = 2,
                        photoUrls = emptyList(),
                        memo = null,
                        measuredAt = OffsetDateTime.parse("2026-09-27T10:30:00+09:00"),
                    ),
                ),
            onRecordClick = {},
        )
    }
}
