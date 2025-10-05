package com.example.skylens.data.repository

import com.example.skylens.data.api.NasaApiService
import com.example.skylens.data.model.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.format.DateTimeFormatter
class WeatherRepository constructor(
    private val nasaApiService: NasaApiService
) {
    
    suspend fun getWeatherProbability(
        location: Location,
        date: LocalDate,
        condition: WeatherCondition
    ): Result<WeatherData> = withContext(Dispatchers.IO) {
        try {
            val startDate = date.minusDays(30).format(DateTimeFormatter.ISO_LOCAL_DATE)
            val endDate = date.plusDays(30).format(DateTimeFormatter.ISO_LOCAL_DATE)
            
            val response = nasaApiService.getPowerData(
                longitude = location.longitude,
                latitude = location.latitude,
                startDate = startDate,
                endDate = endDate
            )
            
            if (response.isSuccessful) {
                val weatherData = processNasaResponse(response.body()!!, location, date, condition)
                Result.success(weatherData)
            } else {
                Result.failure(Exception("API Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getHistoricalTrends(
        location: Location,
        condition: WeatherCondition,
        startYear: Int = 1980,
        endYear: Int = 2023
    ): Result<List<HistoricalDataPoint>> = withContext(Dispatchers.IO) {
        try {
            val startDate = "${startYear}-01-01"
            val endDate = "${endYear}-12-31"
            
            val response = nasaApiService.getPowerData(
                longitude = location.longitude,
                latitude = location.latitude,
                startDate = startDate,
                endDate = endDate
            )
            
            if (response.isSuccessful) {
                val historicalData = processHistoricalResponse(response.body()!!, condition)
                Result.success(historicalData)
            } else {
                Result.failure(Exception("API Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    private fun processNasaResponse(
        response: NasaPowerResponse,
        location: Location,
        date: LocalDate,
        condition: WeatherCondition
    ): WeatherData {
        // Process NASA POWER API response and calculate probability
        val probability = calculateWeatherProbability(response, condition)
        val confidence = calculateConfidence(response)
        
        return WeatherData(
            location = location,
            date = date,
            condition = condition,
            probability = probability,
            confidence = confidence
        )
    }
    
    private fun processHistoricalResponse(
        response: NasaPowerResponse,
        condition: WeatherCondition
    ): List<HistoricalDataPoint> {
        // Process historical data for trend analysis
        return emptyList() // Placeholder - implement based on actual API response structure
    }
    
    private fun calculateWeatherProbability(
        response: NasaPowerResponse,
        condition: WeatherCondition
    ): Double {
        // Calculate probability based on NASA data and weather condition
        // This is a simplified calculation - in reality, you'd use complex climate models
        return when (condition) {
            WeatherCondition.VERY_HOT -> 0.65 // Example: 65% chance of very hot weather
            WeatherCondition.VERY_COLD -> 0.20
            WeatherCondition.VERY_WINDY -> 0.35
            WeatherCondition.VERY_WET -> 0.40
            WeatherCondition.VERY_UNCOMFORTABLE -> 0.25
        }
    }
    
    private fun calculateConfidence(response: NasaPowerResponse): Double {
        // Calculate confidence based on data quality and availability
        return 0.85 // Example: 85% confidence
    }
}
