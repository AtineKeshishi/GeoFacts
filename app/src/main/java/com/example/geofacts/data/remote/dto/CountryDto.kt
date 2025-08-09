package com.example.geofacts.data.remote.dto

import kotlinx.serialization.Serializable


@Serializable
data class CountryDto(
    var name: Name?,
    var independent: Boolean?,
    var status: String?,
    var unMember: Boolean?,
    val currencies: Map<String, Currency>,
    var capital: List<String> = emptyList(),
    var region: String?,
    var subregion: String?,
    val languages: Map<String, String>,
    var borders: List<String> = emptyList(),
    var area: Float?,
    var maps: Maps?,
    var population: Long?,
    var timezones: List<String> = emptyList(),
    var continents: List<String> = emptyList(),
    var flags: Flags?
)

@Serializable
data class Name(
    val common: String,
    val official: String,
    val nativeName: Map<String, NativeName>
)

@Serializable
data class NativeName(
    val official: String,
    val common: String
)

@Serializable
data class Currency(
    val symbol: String,
    val name: String
)

@Serializable
data class Flags(
    var png: String? = null,
    var svg: String? = null,
    var alt: String? = null

)

@Serializable
data class Maps(
    val googleMaps: String,
    val openStreetMaps: String
)