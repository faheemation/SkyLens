package com.example.skylens.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skylens.data.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeout
import kotlin.math.absoluteValue
import kotlinx.coroutines.TimeoutCancellationException
import kotlin.random.Random

class WeatherViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()
    
    fun updateLocation(location: Location?) {
        _uiState.value = _uiState.value.copy(
            selectedLocation = location,
            probabilityData = if (location != null) generateProbabilityData() else null,
            trendData = if (location != null) generateTrendData() else null
        )
    }
    
    fun updateDate(date: LocalDate) {
        val today = LocalDate.now()
        val maxFutureDate = today.plusYears(2)
        
        when {
            date.isAfter(maxFutureDate) -> {
                _uiState.value = _uiState.value.copy(
                    error = "Cannot predict weather beyond ${maxFutureDate.year}"
                )
            }
            date.isBefore(today) -> {
                _uiState.value = _uiState.value.copy(
                    error = "Please select a current or future date"
                )
            }
            else -> {
                _uiState.value = _uiState.value.copy(
                    selectedDate = date,
                    probabilityData = generateProbabilityData(),
                    error = null
                )
            }
        }
    }
    
    fun updateWeatherCondition(condition: WeatherCondition) {
        _uiState.value = _uiState.value.copy(
            selectedCondition = condition,
            probabilityData = generateProbabilityData()
        )
    }
    
    // Only keep one loadWeatherData implementation (the one with location, date, and condition check)
    
    // Only keep one loadHistoricalTrends implementation (the one with location and condition check)
    
    private fun generateProbabilityData(): WeatherProbabilityData {
        val condition = _uiState.value.selectedCondition
        val location = _uiState.value.selectedLocation
        val date = _uiState.value.selectedDate
        
        // Base probability depends on the condition and season
        val baseProbability = when (condition) {
            WeatherCondition.VERY_HOT -> {
                val summerBoost = if (date?.monthValue in 6..8) 0.3 else 0.0
                val latitudeEffect = ((location?.latitude?.absoluteValue ?: 0.0) / 90.0) * -0.4
                (0.4 + summerBoost + latitudeEffect).coerceIn(0.1, 0.9)
            }
            WeatherCondition.VERY_COLD -> {
                val winterBoost = if (date?.monthValue in 12..2 || date?.monthValue == 1) 0.3 else 0.0
                val latitudeEffect = ((location?.latitude?.absoluteValue ?: 0.0) / 90.0) * 0.4
                (0.3 + winterBoost + latitudeEffect).coerceIn(0.1, 0.9)
            }
            WeatherCondition.VERY_WINDY -> {
                val springBoost = if (date?.monthValue in 3..5) 0.2 else 0.0
                (0.35 + springBoost + Random.nextDouble(-0.1, 0.1)).coerceIn(0.1, 0.8)
            }
            WeatherCondition.VERY_WET -> {
                val monsoonEffect = if (date?.monthValue in 7..9) 0.3 else 0.0
                (0.4 + monsoonEffect + Random.nextDouble(-0.1, 0.1)).coerceIn(0.1, 0.9)
            }
            WeatherCondition.VERY_UNCOMFORTABLE -> {
                val summerEffect = if (date?.monthValue in 6..8) 0.2 else 0.0
                val winterEffect = if (date?.monthValue in 12..2) 0.2 else 0.0
                (0.25 + summerEffect + winterEffect + Random.nextDouble(-0.1, 0.1)).coerceIn(0.1, 0.8)
            }
            else -> 0.5
        }
        
        return WeatherProbabilityData(
            probability = baseProbability,
            mean = (baseProbability.toFloat() - 0.5f) * 2,
            standardDeviation = 0.5f + (1 - baseProbability.toFloat()) * 0.3f
        )
    }
    
    private fun generateTrendData(): List<Pair<Float, Float>> {
        val points = mutableListOf<Pair<Float, Float>>()
        var value = Random.nextFloat() * 0.3f + 0.2f
        
        for (i in 0..19) {
            points.add(Pair(i.toFloat(), value))
            value = (value + Random.nextFloat() * 0.1f - 0.05f).coerceIn(0f, 1f)
        }
        
        return points
    }
    
    fun loadWeatherData() {
        val currentState = _uiState.value
        val location = currentState.selectedLocation
        val date = currentState.selectedDate
        val condition = currentState.selectedCondition
        
        if (location != null && date != null && condition != null) {
            _uiState.value = currentState.copy(isLoading = true, error = null)
            
            viewModelScope.launch {
                // Simulate API call delay
                kotlinx.coroutines.delay(2000)
                
                // Mock weather data
                val mockWeatherData = WeatherData(
                    location = location,
                    date = date,
                    condition = condition,
                    probability = when (condition) {
                        WeatherCondition.VERY_HOT -> 0.65
                        WeatherCondition.VERY_COLD -> 0.20
                        WeatherCondition.VERY_WINDY -> 0.35
                        WeatherCondition.VERY_WET -> 0.40
                        WeatherCondition.VERY_UNCOMFORTABLE -> 0.25
                    },
                    confidence = 0.85
                )
                
                _uiState.value = currentState.copy(
                    isLoading = false,
                    weatherData = mockWeatherData,
                    error = null
                )
            }
        }
    }
    
    fun loadHistoricalTrends() {
        val currentState = _uiState.value
        val location = currentState.selectedLocation
        val condition = currentState.selectedCondition
        
        if (location != null && condition != null) {
            viewModelScope.launch {
                // Mock historical data
                val mockHistoricalData = (1980..2020 step 5).map { year ->
                    HistoricalDataPoint(
                        year = year,
                        probability = when (condition) {
                            WeatherCondition.VERY_HOT -> (0.3 + (year - 1980) * 0.01).coerceAtMost(0.8)
                            WeatherCondition.VERY_COLD -> (0.4 - (year - 1980) * 0.005).coerceAtLeast(0.1)
                            WeatherCondition.VERY_WINDY -> 0.3 + (year % 10) * 0.02
                            WeatherCondition.VERY_WET -> 0.4 + (year % 7) * 0.01
                            WeatherCondition.VERY_UNCOMFORTABLE -> (0.2 + (year - 1980) * 0.008).coerceAtMost(0.6)
                        }
                    )
                }
                
                _uiState.value = currentState.copy(historicalData = mockHistoricalData)
            }
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

data class WeatherUiState(
    val selectedLocation: Location? = null,
    val selectedDate: LocalDate? = null,
    val selectedCondition: WeatherCondition? = null,
    val probabilityData: WeatherProbabilityData? = null,
    val weatherData: WeatherData? = null,
    val trendData: List<Pair<Float, Float>>? = null,
    val historicalData: List<HistoricalDataPoint> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
