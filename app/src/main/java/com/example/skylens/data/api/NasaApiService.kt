package com.example.skylens.data.api

import com.example.skylens.data.model.NasaPowerResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface NasaApiService {
    
    // NASA POWER API - Primary weather data source
    @GET("power/v1/query")
    suspend fun getPowerData(
        @Query("parameters") parameters: String = "T2M,PRECTOT,WS2M,RH2M",
        @Query("community") community: String = "RE",
        @Query("longitude") longitude: Double,
        @Query("latitude") latitude: Double,
        @Query("start") startDate: String,
        @Query("end") endDate: String,
        @Query("format") format: String = "json"
    ): Response<NasaPowerResponse>
    
    // GES DISC OPeNDAP - Advanced climate data
    @GET("opendap/hyrax/data/")
    suspend fun getGesDiscData(
        @Query("dataset") dataset: String,
        @Query("variables") variables: String,
        @Query("longitude") longitude: Double,
        @Query("latitude") latitude: Double,
        @Query("start") startDate: String,
        @Query("end") endDate: String
    ): Response<String>
    
    // Giovanni - Multi-variable datasets
    @GET("giovanni/")
    suspend fun getGiovanniData(
        @Query("service") service: String = "Giovanni",
        @Query("starttime") startTime: String,
        @Query("endtime") endTime: String,
        @Query("bbox") bbox: String, // "westLon,southLat,eastLon,northLat"
        @Query("data") data: String,
        @Query("format") format: String = "json"
    ): Response<String>
    
    // Data Rods for Hydrology
    @GET("datarods/")
    suspend fun getHydrologyData(
        @Query("location") location: String, // "lat,lon"
        @Query("variable") variable: String,
        @Query("start") startDate: String,
        @Query("end") endDate: String
    ): Response<String>
    
    // Earthdata Search
    @GET("search/")
    suspend fun searchEarthdata(
        @Query("q") query: String,
        @Query("page") page: Int = 1,
        @Query("page_size") pageSize: Int = 20
    ): Response<String>
}

object NasaApiConstants {
    // Primary data sources
    const val POWER_BASE_URL = "https://power.larc.nasa.gov/api/"
    const val GIOVANNI_BASE_URL = "https://giovanni.gsfc.nasa.gov/giovanni/"
    const val GES_DISC_BASE_URL = "https://gpm1.gesdisc.eosdis.nasa.gov/opendap/"
    const val WORLDVIEW_BASE_URL = "https://worldview.earthdata.nasa.gov/"
    const val EARTHDATA_SEARCH_URL = "https://search.earthdata.nasa.gov/"
    const val DATA_RODS_URL = "https://hydro1.gesdisc.eosdis.nasa.gov/datarods/"
    
    // CPTEC/INPE (Brazilian partner)
    const val CPTEC_BASE_URL = "https://www.cptec.inpe.br/"
    
    // Data access tutorials
    const val TUTORIALS_URL = "https://github.com/nasa/earthdata-search-tutorials"
    
    // Common parameters for different data sources
    object Parameters {
        const val TEMPERATURE = "T2M"
        const val PRECIPITATION = "PRECTOT"
        const val WIND_SPEED = "WS2M"
        const val HUMIDITY = "RH2M"
        const val PRESSURE = "PS"
        const val SOLAR_RADIATION = "ALLSKY_SFC_SW_DWN"
    }
    
    // GES DISC datasets
    object GesDiscDatasets {
        const val GPM_IMERG = "GPM_3IMERGHH"
        const val MERRA2 = "MERRA2_400"
        const val MODIS = "MODIS_006_MOD11A1"
        const val TRMM = "TRMM_3B42"
    }
    
    // Giovanni services
    object GiovanniServices {
        const val TIME_SERIES = "Giovanni"
        const val MAP = "GiovanniMap"
        const val ANIMATION = "GiovanniAnimation"
    }
}
