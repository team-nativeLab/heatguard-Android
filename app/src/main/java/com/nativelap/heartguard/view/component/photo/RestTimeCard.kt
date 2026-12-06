package com.nativelap.heartguard.view.component.photo

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.nativelap.heartguard.ui.theme.HeartGuardBorderWidth
import com.nativelap.heartguard.ui.theme.HeartGuardComponentSize
import com.nativelap.heartguard.ui.theme.HeartGuardRadius
import com.nativelap.heartguard.ui.theme.HeartGuardSpacing
import com.nativelap.heartguard.ui.theme.HeartGuardTheme
import com.nativelap.heartguard.ui.theme.extraColors

/** 휴식 사진 기록에서 휴식 시간을 보여주는 라벨과 값 박스다. [onClick]이 null이면 선택할 수 없는 표시 전용이다. */
@Composable
fun RestTimeCard(
    title: String,
    selectedTime: String,
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    contentHorizontalPadding: Dp = 0.dp,
    errorMessage: String? = null,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title,
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.titleMedium,
        )

        Surface(
            modifier =
                Modifier
                    .padding(top = HeartGuardSpacing.Compact)
                    .padding(horizontal = contentHorizontalPadding)
                    .fillMaxWidth()
                    .heightIn(min = HeartGuardComponentSize.TouchTarget)
                    .clickable(
                        enabled = onClick != null,
                        role = Role.Button,
                        onClick = {
                            onClick?.invoke()
                        },
                    ),
            shape = RoundedCornerShape(HeartGuardRadius.Card),
            border =
                BorderStroke(
                    HeartGuardBorderWidth.Divider,
                    MaterialTheme.extraColors.cardBorder,
                ),
            color = MaterialTheme.colorScheme.surface,
        ) {
            Box(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(HeartGuardSpacing.Item),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = selectedTime,
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                )
            }
        }
        if (errorMessage != null) {
            Text(
                text = errorMessage,
                modifier = Modifier.padding(top = HeartGuardSpacing.Compact),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 402)
@Composable
private fun RestTimeCardPreview() {
    HeartGuardTheme {
        RestTimeCard(title = "휴식 시간", selectedTime = "13 : 00 ~ 13 : 30 (중간 휴식)", onClick = {})
    }
}
