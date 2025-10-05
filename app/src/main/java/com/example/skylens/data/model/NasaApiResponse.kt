package com.example.skylens.data.model

data class NasaApiResponse(
    val parameters: Map<String, ParameterData>,
    val geometry: Geometry,
    val properties: Map<String, Any>
)

data class ParameterData(
    val name: String,
    val units: String,
    val data: List<Double>,
    val dates: List<String>
)

data class Geometry(
    val type: String,
    val coordinates: List<Double>
)

data class NasaPowerResponse(
    val features: List<PowerFeature>
)

data class PowerFeature(
    val properties: PowerProperties,
    val geometry: PowerGeometry
)

data class PowerProperties(
    val parameter: Map<String, ParameterValue>
)

data class ParameterValue(
    val units: String,
    val data: List<Double>
)

data class PowerGeometry(
    val coordinates: List<Double>
)
