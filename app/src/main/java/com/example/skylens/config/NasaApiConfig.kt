package com.example.skylens.config

object NasaApiConfig {
    
    // API Configuration
    const val REQUEST_TIMEOUT_SECONDS = 30L
    const val MAX_RETRY_ATTEMPTS = 3
    const val CACHE_DURATION_HOURS = 24L
    
    // Data Source Priorities (1 = highest priority)
    object DataSourcePriority {
        const val POWER_API = 1
        const val GES_DISC = 2
        const val GIOVANNI = 3
        const val DATA_RODS = 4
        const val EARTHDATA_SEARCH = 5
    }
    
    // Weather condition thresholds
    object WeatherThresholds {
        // Temperature thresholds (Celsius)
        const val VERY_HOT_TEMP = 35.0
        const val VERY_COLD_TEMP = 0.0
        
        // Wind speed thresholds (m/s)
        const val VERY_WINDY_SPEED = 10.0
        
        // Precipitation thresholds (mm/day)
        const val VERY_WET_PRECIPITATION = 20.0
        
        // Humidity thresholds (%)
        const val UNCOMFORTABLE_HUMIDITY = 80.0
        const val UNCOMFORTABLE_TEMP_HUMIDITY = 30.0
    }
    
    // Brazilian CPTEC/INPE Configuration
    object CptecConfig {
        const val BASE_URL = "https://www.cptec.inpe.br/"
        const val FORECAST_ENDPOINT = "previsao-tempo"
        const val CLIMATE_ENDPOINT = "clima"
        const val ALERTS_ENDPOINT = "alertas"
        
        // Supported regions
        val SUPPORTED_REGIONS = listOf(
            "Norte", "Nordeste", "Centro-Oeste", 
            "Sudeste", "Sul", "Brasil"
        )
    }
    
    // Data access tutorials and documentation
    object Documentation {
        const val TUTORIALS_BASE_URL = "https://github.com/nasa/earthdata-search-tutorials"
        const val POWER_API_DOCS = "https://power.larc.nasa.gov/docs/"
        const val GES_DISC_DOCS = "https://disc.gsfc.nasa.gov/information/documents"
        const val GIOVANNI_DOCS = "https://giovanni.gsfc.nasa.gov/giovanni/"
        const val WORLDVIEW_DOCS = "https://worldview.earthdata.nasa.gov/"
    }
    
    // Error messages
    object ErrorMessages {
        const val NETWORK_ERROR = "Network connection error. Please check your internet connection."
        const val API_ERROR = "NASA API error. Please try again later."
        const val DATA_NOT_FOUND = "Weather data not found for the selected location and date."
        const val INVALID_LOCATION = "Invalid location. Please select a valid location."
        const val INVALID_DATE = "Invalid date. Please select a valid date."
        const val RATE_LIMIT_EXCEEDED = "API rate limit exceeded. Please try again later."
    }
    
    // Success messages
    object SuccessMessages {
        const val DATA_LOADED = "Weather data loaded successfully"
        const val EXPORT_SUCCESS = "Data exported successfully"
        const val CACHE_UPDATED = "Data cache updated"
    }
}
