package com.nativelap.heartguard.view.component

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.nativelap.heartguard.ui.theme.HeartGuardSpacing
import com.nativelap.heartguard.ui.theme.HeartGuardTheme

private const val HOURS_PER_DAY = 24
private const val MINUTES_PER_HOUR = 60
private const val TIME_SEPARATOR = ":"

/**
 * 시(0~23)와 분(0~59)을 두 개의 세로 휠로 고르는 24시간 시간 입력 컴포넌트다.
 * 가운데 선택 띠에 맞춰 스냅되며, 가운데 항목이 바뀔 때마다(스크롤 중에도) [onHourSelected]·[onMinuteSelected]를 호출한다.
 */
@Composable
fun HeartGuardTimeWheelPicker(
    hour: Int,
    minute: Int,
    onHourSelected: (Int) -> Unit,
    onMinuteSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        HeartGuardWheelColumn(
            itemCount = HOURS_PER_DAY,
            initialValue = hour,
            onValueSelected = onHourSelected,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = TIME_SEPARATOR,
            modifier = Modifier.padding(horizontal = HeartGuardSpacing.Compact),
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.titleLarge,
        )
        HeartGuardWheelColumn(
            itemCount = MINUTES_PER_HOUR,
            initialValue = minute,
            onValueSelected = onMinuteSelected,
            modifier = Modifier.weight(1f),
        )
    }
}

@Preview(name = "Light", showBackground = true, widthDp = 360)
@Preview(
    name = "Dark",
    showBackground = true,
    widthDp = 360,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Preview(name = "Font scale 2x", showBackground = true, widthDp = 360, fontScale = 2f)
@Composable
private fun HeartGuardTimeWheelPickerPreview() {
    HeartGuardTheme {
        HeartGuardTimeWheelPicker(
            hour = 9,
            minute = 30,
            onHourSelected = {},
            onMinuteSelected = {},
        )
    }
}
