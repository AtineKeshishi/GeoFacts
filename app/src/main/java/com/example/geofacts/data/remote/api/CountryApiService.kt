package com.example.geofacts.data.remote.api

import com.example.geofacts.data.mapper.toCountry
import com.example.geofacts.data.remote.dto.CountryDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import javax.inject.Inject


class CountryApiService @Inject constructor(private val httpClient: HttpClient) {

    suspend fun getCountryByName(countryName: String) =
         httpClient.get("name/$countryName").body<List<CountryDto>>().map { it.toCountry() }

}