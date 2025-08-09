package com.example.geofacts.presentation.home

import com.example.geofacts.domain.model.Country

data class CountryState(
    val isLoading: Boolean = false,
    val countries: List<Country>? = null,
    val selectedCountry: Country? = null,
    val isError: Exception? = null
)
