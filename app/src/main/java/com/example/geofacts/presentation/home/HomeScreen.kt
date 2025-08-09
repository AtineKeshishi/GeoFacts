package com.example.geofacts.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import com.example.geofacts.presentation.MainViewModel
import com.example.geofacts.presentation.components.CircularLoadingIndicator
import com.example.geofacts.presentation.components.CountryHeader
import com.example.geofacts.presentation.components.EmptyScreen
import com.example.geofacts.presentation.components.SearchBox

@Composable
fun HomeScreen(
    mainViewModel: MainViewModel,
    onNavigateToDetails: (String?) -> Unit
) {


    val state by mainViewModel.state.collectAsState()
    val keyboardController = LocalSoftwareKeyboardController.current

    Column(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(12.dp)
    ) {
        SearchBox(
            onSearch = {
                mainViewModel.onAction(CountryAction.Search(it))
                keyboardController?.hide()
            },
            onClose = {
                mainViewModel.onAction(CountryAction.ClearCountry)
            }

        )

        CircularLoadingIndicator(
            isLoading = state.isLoading,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        EmptyScreen(
            error = state.isError,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(Modifier.height(30.dp))



        state.countries?.let { countries ->
            LazyColumn(
                modifier = Modifier.fillMaxWidth().weight(1f),
                state = rememberLazyListState()
            ) {
                items(
                    countries.size
                ) { index ->
                    CountryHeader(
                        countryName = countries[index].officialName,
                        listOfContinents = countries[index].continents,
                        flagPath = countries[index].flagPath,
                        onCountryClick = {
                            countries[index].officialName?.let { mainViewModel.onAction(CountryAction.SelectCountry(it)) }
                            onNavigateToDetails(countries[index].officialName)
                        }
                    )
                }
            }
        }
    }
}