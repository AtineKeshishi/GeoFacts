package com.example.geofacts.data.repository

import com.example.geofacts.data.remote.api.CountryApiService
import com.example.geofacts.domain.repository.CountryRepository
import javax.inject.Inject

class DefaultCountryRepository @Inject constructor(private val countryApiService: CountryApiService) :
    CountryRepository {

    override suspend fun getCountryByName(countryName: String) = countryApiService.getCountryByName(countryName)


}