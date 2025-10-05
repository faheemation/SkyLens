package com.example.skylens.data.model

import java.time.LocalDate

data class WeatherData(
    val location: Location,
    val date: LocalDate,
    val condition: WeatherCondition,
    val probability: Double, // 0.0 to 1.0
    val confidence: Double, // 0.0 to 1.0
    val historicalData: List<HistoricalDataPoint> = emptyList(),
    val trendAnalysis: TrendAnalysis? = null
)

data class HistoricalDataPoint(
    val year: Int,
    val probability: Double,
    val temperature: Double? = null,
    val humidity: Double? = null,
    val windSpeed: Double? = null,
    val precipitation: Double? = null
)

data class TrendAnalysis(
    val trendDirection: TrendDirection,
    val changeRate: Double, // percentage change per decade
    val confidence: Double,
    val description: String
)

enum class TrendDirection {
    INCREASING,
    DECREASING,
    STABLE,
    VARIABLE
}

data class WeatherInsight(
    val summary: String,
    val recommendations: List<String>,
    val riskLevel: RiskLevel,
    val dataSource: String
)

enum class RiskLevel {
    LOW,
    MODERATE,
    HIGH,
    EXTREME
}
