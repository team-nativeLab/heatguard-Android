package com.nativelap.heartguard.view.component

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.res.stringResource
import com.nativelap.heartguard.designsystem.R

@Composable
@ReadOnlyComposable
fun emptyValueText(): String = stringResource(R.string.common_empty_value)

@Composable
@ReadOnlyComposable
fun valueOrEmptyText(value: String?): String = value ?: emptyValueText()

@Composable
@ReadOnlyComposable
fun temperatureValueText(temperature: String?): String =
    if (temperature == null) {
        emptyValueText()
    } else {
        stringResource(R.string.common_temperature_value_format, temperature)
    }

@Composable
@ReadOnlyComposable
fun humidityValueText(humidity: String?): String =
    if (humidity == null) {
        emptyValueText()
    } else {
        stringResource(R.string.home_humidity_value_format, humidity)
    }
