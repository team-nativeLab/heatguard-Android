package com.nativelap.heartguard.view.component.feedback

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.PriorityHigh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nativelap.heartguard.ui.theme.HeartGuardBorderWidth
import com.nativelap.heartguard.ui.theme.HeartGuardComponentSize
import com.nativelap.heartguard.ui.theme.HeartGuardFontSize
import com.nativelap.heartguard.ui.theme.HeartGuardIconSize
import com.nativelap.heartguard.ui.theme.HeartGuardRadius
import com.nativelap.heartguard.ui.theme.HeartGuardSpacing
import com.nativelap.heartguard.ui.theme.HeartGuardTheme
import com.nativelap.heartguard.ui.theme.extraColors

/** 기록 저장 결과 화면의 상태별 아이콘, 제목, 설명을 표시한다.
 *  Figma 09_저장성공/10_저장실패 스펙: 흰 LargeCard 라운드 카드 위에
 *  성공/실패 색상의 원형 배지(배경 원 + 글리프 아이콘)를 겹쳐 그린다. */
@Composable
fun SaveResultMessage(
    title: String,
    description: String,
    isSuccess: Boolean,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier =
            modifier
                .border(
                    BorderStroke(HeartGuardBorderWidth.Divider, MaterialTheme.extraColors.cardBorder),
                    RoundedCornerShape(HeartGuardRadius.LargeCard),
                ).fillMaxWidth()
                .heightIn(min = HeartGuardComponentSize.ResultMessageHeight),
        shape = RoundedCornerShape(HeartGuardRadius.LargeCard),
        elevation =
            CardDefaults.cardElevation(
                defaultElevation = 0.dp,
                pressedElevation = 0.dp,
                focusedElevation = 0.dp,
                hoveredElevation = 0.dp,
                draggedElevation = 0.dp,
                disabledElevation = 0.dp,
            ),
        colors =
            CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
            ),
    ) {
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(
                        start = HeartGuardSpacing.Section,
                        end = HeartGuardSpacing.Section,
                        top = HeartGuardSpacing.ResultMessageTopBottom,
                        bottom = HeartGuardSpacing.ResultMessageTopBottom,
                    ),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier.size(HeartGuardIconSize.Result),
                contentAlignment = Alignment.Center,
            ) {
                // 결과 상태를 드러내는 원형 배경이다. 성공은 연두색, 실패는 연분홍 컨테이너 색상을 사용한다.
                Box(
                    modifier =
                        Modifier
                            .size(HeartGuardIconSize.Result)
                            .background(
                                color =
                                    if (isSuccess) {
                                        MaterialTheme.extraColors.successContainer
                                    } else {
                                        MaterialTheme.extraColors.alertContainer
                                    },
                                shape = CircleShape,
                            ),
                )
                // 아래 제목 텍스트가 이미 같은 의미를 전달하므로 아이콘은 장식용으로 처리한다.
                // 결과 아이콘은 이미지 에셋 대신 Material 아이콘을 성공/실패 색상으로 tint해 사용한다.
                Icon(
                    imageVector =
                        if (isSuccess) {
                            Icons.Filled.Check
                        } else {
                            Icons.Filled.PriorityHigh
                        },
                    contentDescription = null,
                    modifier =
                        Modifier.size(
                            if (isSuccess) {
                                HeartGuardIconSize.ResultSuccessGlyph
                            } else {
                                HeartGuardIconSize.ResultFailureGlyph
                            },
                        ),
                    tint =
                        if (isSuccess) {
                            MaterialTheme.extraColors.success
                        } else {
                            MaterialTheme.colorScheme.error
                        },
                )
            }

            Spacer(modifier = Modifier.height(HeartGuardSpacing.ResultMessageTitleGap))

            Text(
                text = title,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface,
                style =
                    MaterialTheme.typography.titleLarge.copy(
                        fontSize = HeartGuardFontSize.ResultMessageTitle,
                        lineHeight = HeartGuardFontSize.ResultMessageTitleLineHeight,
                        fontWeight = FontWeight.Bold,
                    ),
            )

            Spacer(modifier = Modifier.height(HeartGuardSpacing.ResultMessageDescriptionGap))

            Text(
                text = description,
                textAlign = TextAlign.Center,
                color = MaterialTheme.extraColors.disabledText,
                style =
                    MaterialTheme.typography.bodyMedium.copy(
                        fontSize = HeartGuardFontSize.ResultMessageDescription,
                        lineHeight = HeartGuardFontSize.ResultMessageDescriptionLineHeight,
                        fontWeight = FontWeight.SemiBold,
                    ),
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 402)
@Composable
private fun SaveResultMessagePreview() {
    HeartGuardTheme {
        SaveResultMessage(
            title = "저장되었습니다",
            description = "기록이 정상적으로 저장되었습니다",
            isSuccess = true,
        )
    }
}
