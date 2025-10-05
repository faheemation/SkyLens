package com.example.skylens.data.model

data class Location(
    val latitude: Double,
    val longitude: Double,
    val name: String,
    val country: String? = null,
    val state: String? = null
) {
    fun getDisplayName(): String {
        return when {
            state != null && country != null -> "$name, $state, $country"
            country != null -> "$name, $country"
            else -> name
        }
    }
}
