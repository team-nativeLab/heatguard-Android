package com.nativelap.heartguard.view.component.photo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nativelap.heartguard.R
import com.nativelap.heartguard.core.component.overlay.ApplyDialogWindowBackgroundBlur
import com.nativelap.heartguard.ui.theme.HeartGuardComponentSize
import com.nativelap.heartguard.ui.theme.HeartGuardFontSize
import com.nativelap.heartguard.ui.theme.HeartGuardOverlayBlur
import com.nativelap.heartguard.ui.theme.HeartGuardSpacing
import com.nativelap.heartguard.ui.theme.extraColors

/** 시스템 카메라와 시스템 사진 선택기 진입을 제공한다. 두 선택지는 카드로 보이고, 하단에 취소 텍스트 버튼을 둔다. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun PhotoSourceBottomSheet(
    onDismissRequest: () -> Unit,
    onCameraClick: () -> Unit,
    onGalleryClick: () -> Unit,
    errorMessage: String?,
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 0.dp,
    ) {
        ApplyDialogWindowBackgroundBlur(
            blurRadius = HeartGuardOverlayBlur.FigmaBackdrop,
        )

        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = HeartGuardSpacing.Section)
                    .padding(bottom = HeartGuardSpacing.Section),
            verticalArrangement = Arrangement.spacedBy(HeartGuardSpacing.Card),
        ) {
            Text(
                text = stringResource(R.string.photo_source_title),
                color = MaterialTheme.colorScheme.onSurface,
                style =
                    MaterialTheme.typography.titleLarge.copy(
                        fontSize = HeartGuardFontSize.PageTitle,
                        fontWeight = FontWeight.Bold,
                    ),
            )

            errorMessage?.let { message ->
                Text(
                    text = message,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(HeartGuardSpacing.Item),
            ) {
                PhotoSourceOptionCard(
                    title = stringResource(R.string.photo_source_camera),
                    icon = Icons.Outlined.CameraAlt,
                    onClick = onCameraClick,
                )

                PhotoSourceOptionCard(
                    title = stringResource(R.string.photo_source_gallery),
                    icon = Icons.Outlined.PhotoLibrary,
                    onClick = onGalleryClick,
                )
            }

            TextButton(
                onClick = onDismissRequest,
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .heightIn(min = HeartGuardComponentSize.TouchTarget),
                colors =
                    ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.extraColors.secondaryText,
                    ),
            ) {
                Text(
                    text = stringResource(R.string.common_cancel),
                    style =
                        MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.Medium,
                        ),
                )
            }
        }
    }
}
