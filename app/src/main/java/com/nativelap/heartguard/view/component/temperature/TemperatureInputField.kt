package com.nativelap.heartguard.view.component.temperature

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import com.nativelap.heartguard.ui.theme.HeartGuardComponentSize
import com.nativelap.heartguard.ui.theme.HeartGuardRadius
import com.nativelap.heartguard.ui.theme.HeartGuardSpacing
import com.nativelap.heartguard.ui.theme.HeartGuardTheme
import com.nativelap.heartguard.ui.theme.extraColors
import com.nativelap.heartguard.view.component.heartGuardCardShadow
import com.nativelap.heartguard.view.component.input.keyboardInputBounds

/** 온도 카드 안에서 숫자와 자동 계산값을 동일한 입력 박스 스타일로 보여준다. */
@Composable
fun TemperatureInputField(
    label: String,
    temperatureText: String,
    unitLabel: String,
    onTemperatureChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    placeholderText: String = "",
) {
    // OutlinedTextField의 기본 상하 여백(16dp)이 칸 높이를 키우므로, BasicTextField로 높이와 여백을 직접 정한다.
    val interactionSource = remember { MutableInteractionSource() }
    val fieldShape = RoundedCornerShape(HeartGuardRadius.InputBox)
    val textColor =
        if (isEnabled) {
            MaterialTheme.colorScheme.onSurface
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        }
    val fieldColors =
        OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            disabledContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedBorderColor = MaterialTheme.extraColors.inputBorder,
            focusedBorderColor = MaterialTheme.extraColors.authPrimary,
            disabledBorderColor = MaterialTheme.colorScheme.outlineVariant,
        )

    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = label,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.labelSmall,
        )
        BasicTextField(
            value = temperatureText,
            onValueChange = onTemperatureChange,
            enabled = isEnabled,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(top = HeartGuardSpacing.Tight)
                    .height(HeartGuardComponentSize.TextFieldHeight)
                    .heartGuardCardShadow(shape = fieldShape)
                    .keyboardInputBounds(),
            textStyle = MaterialTheme.typography.bodySmall.copy(color = textColor),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            interactionSource = interactionSource,
            decorationBox = { innerTextField ->
                OutlinedTextFieldDefaults.DecorationBox(
                    value = temperatureText,
                    innerTextField = innerTextField,
                    enabled = isEnabled,
                    singleLine = true,
                    visualTransformation = VisualTransformation.None,
                    interactionSource = interactionSource,
                    isError = false,
                    placeholder = {
                        Text(
                            text = placeholderText,
                            style = MaterialTheme.typography.bodySmall,
                        )
                    },
                    trailingIcon =
                        if (unitLabel.isNotEmpty()) {
                            {
                                Text(
                                    text = unitLabel,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    style = MaterialTheme.typography.bodySmall,
                                )
                            }
                        } else {
                            null
                        },
                    colors = fieldColors,
                    contentPadding = PaddingValues(horizontal = HeartGuardSpacing.Item),
                    container = {
                        OutlinedTextFieldDefaults.Container(
                            enabled = isEnabled,
                            isError = false,
                            interactionSource = interactionSource,
                            colors = fieldColors,
                            shape = fieldShape,
                        )
                    },
                )
            },
        )
    }
}

@Preview(showBackground = true, widthDp = 402)
@Composable
private fun TemperatureInputFieldPreview() {
    HeartGuardTheme {
        TemperatureInputField(
            label = "온도 (°C)",
            temperatureText = "",
            unitLabel = "",
            onTemperatureChange = {},
            placeholderText = "예: 47.5",
        )
    }
}
