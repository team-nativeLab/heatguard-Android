package com.nativelap.heartguard.view.component.photo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.nativelap.heartguard.R
import com.nativelap.heartguard.core.component.overlay.ApplyDialogWindowBackgroundBlur
import com.nativelap.heartguard.ui.theme.HeartGuardOverlayBlur
import com.nativelap.heartguard.ui.theme.HeartGuardRadius
import com.nativelap.heartguard.ui.theme.HeartGuardSpacing
import com.nativelap.heartguard.view.component.HeartGuardTimeWheelPicker
import com.nativelap.heartguard.view.component.heartGuardCardShadow
import java.time.LocalTime
import java.time.ZoneId

@Composable
fun RestTimePickerDialog(
    title: String,
    selectedTime: LocalTime?,
    onConfirm: (LocalTime) -> Unit,
    onDismiss: () -> Unit,
) {
    val currentTime = LocalTime.now(ZoneId.of("Asia/Seoul"))
    var selectedHour by remember { mutableIntStateOf(selectedTime?.hour ?: currentTime.hour) }
    var selectedMinute by remember { mutableIntStateOf(selectedTime?.minute ?: currentTime.minute) }

    Dialog(onDismissRequest = onDismiss) {
        ApplyDialogWindowBackgroundBlur(
            blurRadius = HeartGuardOverlayBlur.FigmaBackdrop,
        )
        // 그림자가 Dialog 창 가장자리에서 잘리지 않도록 바깥에 여백을 둔다.
        Box(modifier = Modifier.padding(HeartGuardSpacing.Compact)) {
            Surface(
                modifier =
                    Modifier
                        .widthIn(max = 360.dp)
                        .heartGuardCardShadow(shape = RoundedCornerShape(HeartGuardRadius.Dialog)),
                shape = RoundedCornerShape(HeartGuardRadius.Dialog),
                color = MaterialTheme.colorScheme.surface,
            ) {
                Column(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState())
                            .padding(
                                start = HeartGuardSpacing.DialogHorizontal,
                                top = HeartGuardSpacing.DialogTop,
                                end = HeartGuardSpacing.DialogHorizontal,
                                bottom = HeartGuardSpacing.DialogBottom,
                            ),
                    verticalArrangement = Arrangement.spacedBy(HeartGuardSpacing.Item),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.align(Alignment.Start),
                    )
                    HeartGuardTimeWheelPicker(
                        hour = selectedHour,
                        minute = selectedMinute,
                        onHourSelected = { selectedHour = it },
                        onMinuteSelected = { selectedMinute = it },
                    )
                    Row(
                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .padding(top = HeartGuardSpacing.Compact),
                        horizontalArrangement = Arrangement.spacedBy(HeartGuardSpacing.Compact, Alignment.End),
                    ) {
                        TextButton(onClick = onDismiss) {
                            Text(stringResource(R.string.common_cancel))
                        }
                        TextButton(
                            onClick = {
                                onConfirm(LocalTime.of(selectedHour, selectedMinute))
                            },
                        ) {
                            Text(stringResource(R.string.common_confirm))
                        }
                    }
                }
            }
        }
    }
}
