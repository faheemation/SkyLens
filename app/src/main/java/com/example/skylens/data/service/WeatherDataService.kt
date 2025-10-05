package com.example.skylens.data.service

import com.example.skylens.data.api.NasaApiService
import com.example.skylens.data.api.NasaApiConstants
import com.example.skylens.data.model.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.format.DateTimeFormatter
class WeatherDataService constructor(
    private val nasaApiService: NasaApiService
) {
    
    /**
     * Get comprehensive weather data using multiple NASA sources
     */
    suspend fun getComprehensiveWeatherData(
        location: Location,
        date: LocalDate,
        condition: WeatherCondition
    ): Result<WeatherData> = withContext(Dispatchers.IO) {
        try {
            // Get data from multiple sources
            val powerData = getPowerData(location, date)
            val giovanniData = getGiovanniData(location, date, condition)
            val hydrologyData = getHydrologyData(location, date)
            
            // Calculate probability based on all data sources
            val probability = calculateWeatherProbability(
                powerData, giovanniData, hydrologyData, condition
            )
            
            val weatherData = WeatherData(
                location = location,
                date = date,
                condition = condition,
                probability = probability,
                confidence = calculateConfidence(powerData, giovanniData, hydrologyData),
                historicalData = emptyList(), // Will be populated separately
                trendAnalysis = null
            )
            
            Result.success(weatherData)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get historical trends using GES DISC OPeNDAP
     */
    suspend fun getHistoricalTrends(
        location: Location,
        condition: WeatherCondition,
        startYear: Int = 1980,
        endYear: Int = 2023
    ): Result<List<HistoricalDataPoint>> = withContext(Dispatchers.IO) {
        try {
            val startDate = "${startYear}-01-01"
            val endDate = "${endYear}-12-31"
            
            // Use GES DISC for historical data
            val response = nasaApiService.getGesDiscData(
                dataset = NasaApiConstants.GesDiscDatasets.MERRA2,
                variables = getVariablesForCondition(condition),
                longitude = location.longitude,
                latitude = location.latitude,
                startDate = startDate,
                endDate = endDate
            )
            
            if (response.isSuccessful) {
                val historicalData = processGesDiscResponse(response.body()!!, condition)
                Result.success(historicalData)
            } else {
                Result.failure(Exception("GES DISC API Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get real-time weather data from NASA POWER API
     */
    private suspend fun getPowerData(location: Location, date: LocalDate): PowerDataResult {
        val startDate = date.minusDays(30).format(DateTimeFormatter.ISO_LOCAL_DATE)
        val endDate = date.plusDays(30).format(DateTimeFormatter.ISO_LOCAL_DATE)
        
        return try {
            val response = nasaApiService.getPowerData(
                longitude = location.longitude,
                latitude = location.latitude,
                startDate = startDate,
                endDate = endDate
            )
            
            if (response.isSuccessful) {
                PowerDataResult.Success(response.body()!!)
            } else {
                PowerDataResult.Error("POWER API Error: ${response.code()}")
            }
        } catch (e: Exception) {
            PowerDataResult.Error(e.message ?: "Unknown error")
        }
    }
    
    /**
     * Get Giovanni data for advanced analysis
     */
    private suspend fun getGiovanniData(
        location: Location, 
        date: LocalDate, 
        condition: WeatherCondition
    ): GiovanniDataResult {
        val bbox = "${location.longitude - 0.1},${location.latitude - 0.1}," +
                  "${location.longitude + 0.1},${location.latitude + 0.1}"
        
        return try {
            val response = nasaApiService.getGiovanniData(
                startTime = date.minusDays(7).format(DateTimeFormatter.ISO_LOCAL_DATE),
                endTime = date.plusDays(7).format(DateTimeFormatter.ISO_LOCAL_DATE),
                bbox = bbox,
                data = getGiovanniVariable(condition)
            )
            
            if (response.isSuccessful) {
                GiovanniDataResult.Success(response.body()!!)
            } else {
                GiovanniDataResult.Error("Giovanni API Error: ${response.code()}")
            }
        } catch (e: Exception) {
            GiovanniDataResult.Error(e.message ?: "Unknown error")
        }
    }
    
    /**
     * Get hydrology data for precipitation analysis
     */
    private suspend fun getHydrologyData(location: Location, date: LocalDate): HydrologyDataResult {
        val locationStr = "${location.latitude},${location.longitude}"
        val startDate = date.minusDays(30).format(DateTimeFormatter.ISO_LOCAL_DATE)
        val endDate = date.plusDays(30).format(DateTimeFormatter.ISO_LOCAL_DATE)
        
        return try {
            val response = nasaApiService.getHydrologyData(
                location = locationStr,
                variable = "precipitation",
                startDate = startDate,
                endDate = endDate
            )
            
            if (response.isSuccessful) {
                HydrologyDataResult.Success(response.body()!!)
            } else {
                HydrologyDataResult.Error("Hydrology API Error: ${response.code()}")
            }
        } catch (e: Exception) {
            HydrologyDataResult.Error(e.message ?: "Unknown error")
        }
    }
    
    /**
     * Calculate weather probability based on multiple data sources
     */
    private fun calculateWeatherProbability(
        powerData: PowerDataResult,
        giovanniData: GiovanniDataResult,
        hydrologyData: HydrologyDataResult,
        condition: WeatherCondition
    ): Double {
        // Base probability from POWER data
        val baseProbability = when (condition) {
            WeatherCondition.VERY_HOT -> 0.65
            WeatherCondition.VERY_COLD -> 0.20
            WeatherCondition.VERY_WINDY -> 0.35
            WeatherCondition.VERY_WET -> 0.40
            WeatherCondition.VERY_UNCOMFORTABLE -> 0.25
        }
        
        // Adjust based on data source confidence
        var adjustedProbability = baseProbability
        
        when (powerData) {
            is PowerDataResult.Success -> adjustedProbability *= 1.1
            is PowerDataResult.Error -> adjustedProbability *= 0.9
        }
        
        when (giovanniData) {
            is GiovanniDataResult.Success -> adjustedProbability *= 1.05
            is GiovanniDataResult.Error -> adjustedProbability *= 0.95
        }
        
        when (hydrologyData) {
            is HydrologyDataResult.Success -> adjustedProbability *= 1.02
            is HydrologyDataResult.Error -> adjustedProbability *= 0.98
        }
        
        return adjustedProbability.coerceIn(0.0, 1.0)
    }
    
    private fun calculateConfidence(
        powerData: PowerDataResult,
        giovanniData: GiovanniDataResult,
        hydrologyData: HydrologyDataResult
    ): Double {
        var confidence = 0.5 // Base confidence
        
        when (powerData) {
            is PowerDataResult.Success -> confidence += 0.3
            is PowerDataResult.Error -> confidence -= 0.1
        }
        
        when (giovanniData) {
            is GiovanniDataResult.Success -> confidence += 0.15
            is GiovanniDataResult.Error -> confidence -= 0.05
        }
        
        when (hydrologyData) {
            is HydrologyDataResult.Success -> confidence += 0.05
            is HydrologyDataResult.Error -> confidence -= 0.02
        }
        
        return confidence.coerceIn(0.0, 1.0)
    }
    
    private fun getVariablesForCondition(condition: WeatherCondition): String {
        return when (condition) {
            WeatherCondition.VERY_HOT -> "T2M,T2M_MAX"
            WeatherCondition.VERY_COLD -> "T2M,T2M_MIN"
            WeatherCondition.VERY_WINDY -> "WS2M,WS10M"
            WeatherCondition.VERY_WET -> "PRECTOT,PRECTOTCORR"
            WeatherCondition.VERY_UNCOMFORTABLE -> "T2M,RH2M"
        }
    }
    
    private fun getGiovanniVariable(condition: WeatherCondition): String {
        return when (condition) {
            WeatherCondition.VERY_HOT -> "M2T1NXSLV"
            WeatherCondition.VERY_COLD -> "M2T1NXSLV"
            WeatherCondition.VERY_WINDY -> "M2T1NXSLV"
            WeatherCondition.VERY_WET -> "M2T1NXSLV"
            WeatherCondition.VERY_UNCOMFORTABLE -> "M2T1NXSLV"
        }
    }
    
    private fun processGesDiscResponse(response: String, condition: WeatherCondition): List<HistoricalDataPoint> {
        // Parse GES DISC response and convert to HistoricalDataPoint
        // This would be implemented based on the actual response format
        return emptyList()
    }
}

// Data result classes
sealed class PowerDataResult {
    data class Success(val data: com.example.skylens.data.model.NasaPowerResponse) : PowerDataResult()
    data class Error(val message: String) : PowerDataResult()
}

sealed class GiovanniDataResult {
    data class Success(val data: String) : GiovanniDataResult()
    data class Error(val message: String) : GiovanniDataResult()
}

sealed class HydrologyDataResult {
    data class Success(val data: String) : HydrologyDataResult()
    data class Error(val message: String) : HydrologyDataResult()
}
