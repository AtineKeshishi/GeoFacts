package com.example.geofacts.domain.repository

import com.example.geofacts.domain.model.Country

interface CountryRepository {

    suspend fun getCountryByName(countryName: String): List<Country>

}