package com.nativelap.heartguard.view.component.emergency

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.nativelap.heartguard.ui.theme.HeartGuardBorderWidth
import com.nativelap.heartguard.ui.theme.HeartGuardComponentSize
import com.nativelap.heartguard.ui.theme.HeartGuardRadius
import com.nativelap.heartguard.ui.theme.HeartGuardSpacing

/** 아직 연결되지 않은 호출을 되돌리는 보조 동작 버튼이다. */
@Composable
fun CallCancelButton(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
) {
    val enabledContentColor = MaterialTheme.colorScheme.onSurface
    val disabledContentColor = enabledContentColor.copy(alpha = DISABLED_CONTENT_ALPHA)
    val contentColor = if (enabled) enabledContentColor else disabledContentColor

    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        modifier =
            modifier
                .fillMaxWidth()
                .heightIn(min = HeartGuardComponentSize.PrimaryButtonHeight),
        shape = RoundedCornerShape(HeartGuardRadius.PrimaryAction),
        border = BorderStroke(HeartGuardBorderWidth.Divider, contentColor),
        colors =
            ButtonDefaults.outlinedButtonColors(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = enabledContentColor,
                disabledContainerColor = MaterialTheme.colorScheme.surface,
                disabledContentColor = disabledContentColor,
            ),
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(HeartGuardComponentSize.ButtonLoadingIndicator),
                color = contentColor,
            )
            Spacer(modifier = Modifier.width(HeartGuardSpacing.Tight))
        }
        Text(
            text = title,
            color = contentColor,
            style =
                MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.SemiBold,
                ),
        )
    }
}

private const val DISABLED_CONTENT_ALPHA = 0.38f
