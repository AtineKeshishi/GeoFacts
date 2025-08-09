package com.example.geofacts.presentation.home

sealed class CountryAction() {
    data class Search(val query: String) : CountryAction()
    data class SelectCountry(val countryName: String) : CountryAction()

    object ClearCountry: CountryAction()
}