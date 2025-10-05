package com.example.skylens.utils

import com.example.skylens.data.model.WeatherData
import com.example.skylens.data.model.HistoricalDataPoint
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*

object DataExportUtils {
    
    fun exportToCSV(weatherData: WeatherData, historicalData: List<HistoricalDataPoint>): String {
        val csv = StringBuilder()
        
        // Header
        csv.appendLine("Data Type,Value,Unit,Date,Location,Confidence")
        
        // Weather data
        csv.appendLine("Weather Condition,${weatherData.condition.displayName},N/A,${weatherData.date},${weatherData.location.getDisplayName()},${weatherData.confidence}")
        csv.appendLine("Probability,${(weatherData.probability * 100).toInt()},%,${weatherData.date},${weatherData.location.getDisplayName()},${weatherData.confidence}")
        
        // Historical data
        historicalData.forEach { dataPoint ->
            csv.appendLine("Historical Probability,${(dataPoint.probability * 100).toInt()},%,${dataPoint.year},${weatherData.location.getDisplayName()},N/A")
        }
        
        // Metadata
        csv.appendLine("Data Source,NASA POWER API,N/A,${Date()},${weatherData.location.getDisplayName()},N/A")
        csv.appendLine("Export Date,${SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Date())},N/A,N/A,N/A,N/A")
        
        return csv.toString()
    }
    
    fun exportToJSON(weatherData: WeatherData, historicalData: List<HistoricalDataPoint>): String {
        val json = JSONObject()
        
        // Weather data
        val weatherJson = JSONObject().apply {
            put("condition", weatherData.condition.displayName)
            put("probability", weatherData.probability)
            put("confidence", weatherData.confidence)
            put("date", weatherData.date.toString())
            put("location", JSONObject().apply {
                put("name", weatherData.location.name)
                put("latitude", weatherData.location.latitude)
                put("longitude", weatherData.location.longitude)
                put("country", weatherData.location.country)
                put("state", weatherData.location.state)
            })
        }
        
        // Historical data
        val historicalJson = historicalData.map { dataPoint ->
            JSONObject().apply {
                put("year", dataPoint.year)
                put("probability", dataPoint.probability)
                put("temperature", dataPoint.temperature)
                put("humidity", dataPoint.humidity)
                put("windSpeed", dataPoint.windSpeed)
                put("precipitation", dataPoint.precipitation)
            }
        }
        
        // Metadata
        val metadataJson = JSONObject().apply {
            put("dataSource", "NASA POWER API")
            put("exportDate", SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Date()))
            put("appVersion", "1.0")
            put("nasaApiReference", "https://power.larc.nasa.gov/api/")
        }
        
        json.put("weatherData", weatherJson)
        json.put("historicalData", historicalJson)
        json.put("metadata", metadataJson)
        
        return json.toString(2) // Pretty print with 2 spaces
    }
}
