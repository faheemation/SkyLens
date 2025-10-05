package com.example.skylens.data.model

enum class WeatherCondition(
    val displayName: String,
    val icon: String,
    val color: androidx.compose.ui.graphics.Color
) {
    VERY_HOT("Very Hot", "☀️", androidx.compose.ui.graphics.Color(0xFFE53E3E)),
    VERY_COLD("Very Cold", "❄️", androidx.compose.ui.graphics.Color(0xFF3182CE)),
    VERY_WINDY("Very Windy", "💨", androidx.compose.ui.graphics.Color(0xFFD69E2E)),
    VERY_WET("Very Wet", "💧", androidx.compose.ui.graphics.Color(0xFF2B6CB0)),
    VERY_UNCOMFORTABLE("Very Uncomfortable", "😰", androidx.compose.ui.graphics.Color(0xFFDD6B20))
}
