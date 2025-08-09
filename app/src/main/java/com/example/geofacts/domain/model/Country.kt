package com.example.geofacts.domain.model

import kotlin.String

data class Country(
    var commonName: String?,
    var officialName: String?,
    var nativeCommonName: String?,
    var nativeOfficialName: String?,
    var independent: Boolean?,
    var status: String?,
    var unMember: Boolean?,
    val currencySymbol: String?,
    val currencyName: String?,
    var capital: List<String> = emptyList(),
    var region: String?,
    var subregion: String?,
    val languages: Map<String, String>,
    var borders: List<String> = emptyList(),
    var area: Float?,
    var googleMaps: String?,
    var population: Long?,
    var timezones: List<String> = emptyList(),
    var continents: List<String> = emptyList(),
    var flagPath: String?,
    var flagDescription: String?,
)


fun dummyList(): List<Country> {
    val dummyList = mutableListOf<Country>()

    (1..20).forEach {
        dummyList.add(
            Country(
                commonName = "commonName $it",
                officialName = "officialName $it",
                nativeCommonName = "nativeCommonName $it",
                nativeOfficialName= "nativeOfficialName $it",
                independent= true,
                status= null,
                unMember= true,
                currencySymbol= null,
                currencyName= "currencyName $it",
                capital= listOf("capital $it"),
                region= "region $it",
                subregion= "subregion $it",
                languages= mapOf("$it" to "languages $it"),
                borders =emptyList(),
                area= null,
                googleMaps= null,
                population= null,
                timezones= emptyList(),
                continents= listOf("continents $it"),
                flagPath= null,
                flagDescription= null
            )
        )

    }

    return dummyList
}
