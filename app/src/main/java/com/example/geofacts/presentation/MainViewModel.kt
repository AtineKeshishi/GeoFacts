package com.example.geofacts.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.geofacts.domain.model.Country
import com.example.geofacts.domain.repository.CountryRepository
import com.example.geofacts.presentation.home.CountryAction
import com.example.geofacts.presentation.home.CountryState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(private val countryRepository: CountryRepository): ViewModel() {

    private val _state = MutableStateFlow(CountryState())
    val state: StateFlow<CountryState> = _state.asStateFlow()


    fun onAction(action: CountryAction) {
        when (action) {
            is CountryAction.Search -> searchCountryByName(action.query)
            is CountryAction.SelectCountry -> updateSelectedCountry(action.countryName)
            is CountryAction.ClearCountry -> clearCountryList()
        }
    }


    private fun searchCountryByName(name: String) {
        viewModelScope.launch {
            try {
                updateLoadingState()
                countryRepository.getCountryByName(name).updateCountryState()
            } catch (exception: Exception) {
                updateErrorState(exception)
                Log.e(::searchCountryByName.name, "Exception -> $exception")
            }
        }
    }

    private fun updateLoadingState() {
        _state.update { it.copy(isLoading = true, isError = null) }
    }


    private fun List<Country>.updateCountryState() {
        _state.update { countryState ->
            countryState.copy(isLoading = false, countries = this, isError = null)

        }
    }

    private fun clearCountryList() {
        _state.update { countryState ->
            countryState.copy(isLoading = false, countries = null, isError = null)
        }
    }

    private fun updateSelectedCountry(selectedCountryName: String) {
        val selectedCountry = _state.value.countries?.find { it.officialName ==  selectedCountryName}
        _state.update { countryState ->
            countryState.copy(isLoading = false, selectedCountry = selectedCountry, isError = null)
        }
    }

    private fun updateErrorState(exception: Exception) {
        _state.update { it.copy(isLoading = false, isError = exception) }
    }

}