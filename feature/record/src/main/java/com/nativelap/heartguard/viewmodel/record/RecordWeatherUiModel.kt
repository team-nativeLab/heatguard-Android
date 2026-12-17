package com.nativelap.heartguard.viewmodel.record

data class RecordWeatherUiModel(
    val temperature: String?,
    val humidity: String?,
    val apparentTemperature: String?,
    val recordTemperature: Double?,
    val recordHumidity: Double?,
)
