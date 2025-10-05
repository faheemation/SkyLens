package com.example.skylens.data.model

import java.time.LocalDate

data class WeatherUiState(
    val selectedLocation: Location? = null,
    val selectedDate: LocalDate? = null,
    val selectedCondition: WeatherCondition? = null,
    val probabilityData: WeatherProbabilityData? = null,
    val trendData: List<Pair<Float, Float>>? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)