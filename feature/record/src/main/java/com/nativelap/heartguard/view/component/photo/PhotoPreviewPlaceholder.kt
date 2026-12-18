package com.nativelap.heartguard.view.component.photo

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.nativelap.heartguard.feature.record.R
import com.nativelap.heartguard.ui.theme.HeartGuardComponentSize
import com.nativelap.heartguard.ui.theme.HeartGuardIconSize
import com.nativelap.heartguard.ui.theme.HeartGuardRadius
import com.nativelap.heartguard.ui.theme.HeartGuardSpacing
import com.nativelap.heartguard.ui.theme.extraColors

/** 현장·작업·휴식 사진 화면의 촬영 진입 영역과 현장 사진 저장 오류 상태를 보여준다. */
@Composable
fun PhotoPreviewPlaceholder(
    message: String? = null,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    title: String? = null,
    description: String? = null,
    isEnabled: Boolean = true,
    shadowElevation: Dp = 0.dp,
) {
    val clickModifier =
        if (onClick == null) {
            Modifier
        } else {
            Modifier.clickable(
                enabled = isEnabled,
                role = Role.Button,
                onClick = onClick,
            )
        }

    Surface(
        modifier =
            modifier
                .fillMaxWidth()
                .height(HeartGuardComponentSize.PhotoPreviewHeight)
                .then(clickModifier),
        shape = RoundedCornerShape(HeartGuardRadius.LargeCard),
        shadowElevation = shadowElevation,
        color =
            if (isEnabled) {
                MaterialTheme.extraColors.photoContainer
            } else {
                MaterialTheme.colorScheme.surfaceVariant
            },
    ) {
        if (message != null) {
            Column(
                modifier =
                    Modifier
                        .fillMaxSize()
                        .padding(HeartGuardSpacing.Section),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement =
                    Arrangement.spacedBy(
                        space = HeartGuardSpacing.Item,
                        alignment = Alignment.CenterVertically,
                    ),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Cancel,
                    contentDescription = null,
                    modifier = Modifier.size(HeartGuardIconSize.PhotoError),
                    tint = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = message,
                    modifier =
                        Modifier.widthIn(
                            max = HeartGuardComponentSize.TemperatureErrorMessageMaxWidth,
                        ),
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    style =
                        MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                        ),
                )
            }
        } else {
            Column(
                modifier =
                    Modifier
                        .fillMaxSize()
                        .padding(HeartGuardSpacing.Section),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement =
                    Arrangement.spacedBy(
                        space = HeartGuardSpacing.Item,
                        alignment = Alignment.CenterVertically,
                    ),
            ) {
                Box(
                    modifier =
                        Modifier
                            .size(HeartGuardComponentSize.PhotoPlaceholderChip)
                            .background(color = MaterialTheme.colorScheme.surface, shape = CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Image(
                        painter = painterResource(R.drawable.record_camera),
                        contentDescription = stringResource(R.string.photo_capture),
                        modifier = Modifier.size(HeartGuardIconSize.CameraAction),
                        colorFilter =
                            ColorFilter.tint(
                                if (isEnabled) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.extraColors.disabledContent
                                },
                            ),
                    )
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(HeartGuardSpacing.Tight),
                ) {
                    Text(
                        text = title ?: stringResource(R.string.photo_field_placeholder_title),
                        color =
                            if (isEnabled) {
                                MaterialTheme.colorScheme.onSurface
                            } else {
                                MaterialTheme.extraColors.disabledText
                            },
                        textAlign = TextAlign.Center,
                        style =
                            MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                            ),
                    )
                    Text(
                        text = description ?: stringResource(R.string.photo_field_placeholder_description),
                        color =
                            if (isEnabled) {
                                MaterialTheme.extraColors.secondaryText
                            } else {
                                MaterialTheme.extraColors.disabledText
                            },
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
        }
    }
}
