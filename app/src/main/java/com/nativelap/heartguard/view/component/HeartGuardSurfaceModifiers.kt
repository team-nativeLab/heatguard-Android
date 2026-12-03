package com.nativelap.heartguard.view.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import com.nativelap.heartguard.ui.theme.HeartGuardElevation
import com.nativelap.heartguard.ui.theme.extraColors

/**
 * 기본 상태 카드·입력 칸·그룹 행에 그림자를 준다. 외곽선을 둘지는 호출부가 정한다.
 * 그림자는 배경 밖으로 그려지므로(clip = false) 부모 스크롤 영역의 가장자리에서는 contentPadding으로 여백을 준다.
 * shape는 그림자와 면(background)이 같은 모양을 가리키도록 호출부의 카드 shape와 같은 값을 넘긴다.
 */
@Composable
fun Modifier.heartGuardCardShadow(
    elevation: Dp = HeartGuardElevation.Card,
    shape: Shape,
): Modifier {
    val extraColors = MaterialTheme.extraColors
    return this.shadow(
        elevation = elevation,
        shape = shape,
        clip = false,
        ambientColor = extraColors.cardShadowAmbient,
        spotColor = extraColors.cardShadowSpot,
    )
}
