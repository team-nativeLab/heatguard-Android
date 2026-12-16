package com.nativelap.heartguard.core.component.overlay

import android.view.WindowManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.window.DialogWindowProvider
import com.nativelap.heartguard.ui.theme.HeartGuardOverlayBlur
import kotlin.math.roundToInt

/**
 * Dialog 또는 ModalBottomSheet 내용 안에서 호출해 Window 배경을 블러한다.
 * 호출 위치가 Dialog 창 밖(화면 레벨)이면 DialogWindowProvider를 찾지 못해 아무 일도 하지 않는다.
 * 기기가 교차 창 블러를 끄고 있으면(isCrossWindowBlurEnabled == false) 블러 대신 창 뒤 딤(scrim)을 진하게 한다.
 * 다이얼로그가 닫히면 블러 플래그·반경·딤 값을 원래대로 되돌린다.
 */
@Composable
fun ApplyDialogWindowBackgroundBlur(blurRadius: Dp) {
    val dialogWindow = (LocalView.current.parent as? DialogWindowProvider)?.window
    val blurRadiusPx =
        with(LocalDensity.current) {
            blurRadius.toPx().roundToInt()
        }
    val isBlurSupported =
        dialogWindow
            ?.context
            ?.getSystemService(WindowManager::class.java)
            ?.isCrossWindowBlurEnabled == true

    DisposableEffect(dialogWindow, blurRadiusPx, isBlurSupported) {
        val previousDimAmount = dialogWindow?.attributes?.dimAmount ?: 0f

        if (dialogWindow != null && isBlurSupported) {
            dialogWindow.addFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
            dialogWindow.attributes =
                dialogWindow.attributes.apply {
                    this.blurBehindRadius = blurRadiusPx
                }
        } else if (dialogWindow != null) {
            dialogWindow.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND)
            dialogWindow.setDimAmount(HeartGuardOverlayBlur.FallbackScrimAmount)
        }

        onDispose {
            if (dialogWindow != null && isBlurSupported) {
                dialogWindow.clearFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
                dialogWindow.attributes =
                    dialogWindow.attributes.apply {
                        this.blurBehindRadius = 0
                    }
            } else if (dialogWindow != null) {
                dialogWindow.setDimAmount(previousDimAmount)
            }
        }
    }
}
