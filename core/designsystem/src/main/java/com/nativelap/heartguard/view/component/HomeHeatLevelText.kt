package com.nativelap.heartguard.view.component

import com.nativelap.heartguard.designsystem.R
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.res.stringResource

/** 폭염 단계(0 주의보 없음·1 주의·2 경고·3 위험) 라벨이다. 값이 없거나 범위를 벗어나면 "관측값 없음"이다. */
@Composable
@ReadOnlyComposable
fun heatLevelLabelText(heatLevel: Int?): String =
    when (heatLevel) {
        0 -> stringResource(R.string.home_heat_level_interest)
        1 -> stringResource(R.string.home_heat_caution)
        2 -> stringResource(R.string.home_heat_level_warning)
        3 -> stringResource(R.string.home_heat_level_danger)
        else -> stringResource(R.string.home_heat_level_unknown)
    }
