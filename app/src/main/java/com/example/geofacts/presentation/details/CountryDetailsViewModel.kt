package com.example.geofacts.presentation.details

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
class CountryDetailsViewModel @Inject constructor(private val countryRepository: CountryRepository): ViewModel() {

    private val _state = MutableStateFlow(CountryState())
    val state: StateFlow<CountryState> = _state.asStateFlow()


    fun onAction(action: CountryAction) {
        when (action) {
            is CountryAction.Search -> searchCountryByName(action.query)
            is CountryAction.ClearCountry -> clearCountryStat()
        }
    }


    private fun searchCountryByName(name: String) {
        viewModelScope.launch {
            try {
                updateLoadingState()
                countryRepository.getCountryByName(name).updateCountryState()
            } catch (exception: Exception) {
                Log.e("findingSolution", "Exception -> $exception")
                updateErrorState(exception)


            }
        }
    }

    private fun updateLoadingState() {
        _state.update { it.copy(isLoading = true, isError = null) }
    }


    private fun Country.updateCountryState() {
        _state.update { countryState ->
            countryState.copy(isLoading = false, country = this, isError = null)

        }
    }

    private fun clearCountryStat() {
        _state.update { countryState ->
            countryState.copy(isLoading = false, country = null, isError = null)
        }
    }

    private fun updateErrorState(exception: Exception) {
        _state.update { it.copy(isLoading = false, isError = exception) }
    }

}