package com.example.geofacts.presentation.details

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.geofacts.R
import com.example.geofacts.presentation.MainViewModel
import com.example.geofacts.presentation.components.CountryHeader
import com.example.geofacts.presentation.components.RowItem
import com.example.geofacts.util.formatNumber
import com.example.geofacts.util.toYesNo


@Composable
fun CountryDetailsScreen(mainViewModel: MainViewModel) {

    val state by mainViewModel.state.collectAsState()

    Column(
        Modifier
            .padding(12.dp)
            .verticalScroll(rememberScrollState())
    ) {
        state.selectedCountry?.let { country ->

            CountryHeader(
                countryName = country.officialName,
                listOfContinents = country.continents,
                flagPath = country.flagPath,
                onCountryClick = {}
            )

            Spacer(Modifier.height(50.dp))

            Text(
                text = stringResource(R.string.country_details),
                fontWeight = FontWeight.Bold,
                style = TextStyle(
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 22.sp
                )
            )

            Spacer(Modifier.height(20.dp))

            RowItem(
                rowLabelResId = R.string.country_native_name,
                rowInfo = country.nativeOfficialName
            )

            RowItem(
                rowLabelResId = R.string.country_capital,
                rowInfo = country.capital.joinToString { it }
            )

            RowItem(
                rowLabelResId = R.string.country_region,
                rowInfo = country.region
            )

            RowItem(
                rowLabelResId = R.string.country_subregion,
                rowInfo = country.subregion
            )

            RowItem(
                rowLabelResId = R.string.country_currency,
                rowInfo = country.currencyName
            )

            RowItem(
                rowLabelResId = R.string.country_languages,
                rowInfo = country.languages.values.joinToString { it }
            )

            RowItem(
                rowLabelResId = R.string.country_area,
                rowInfo = formatNumber(country.area?.toLong(), true)
            )

            RowItem(
                rowLabelResId = R.string.country_population,
                rowInfo = formatNumber(country.population)
            )

            RowItem(
                rowLabelResId = R.string.country_borders,
                rowInfo = country.borders.joinToString { it }
            )

            RowItem(
                rowLabelResId = R.string.country_independent,
                rowInfo = country.independent?.toYesNo()
            )

            RowItem(
                rowLabelResId = R.string.country_unMember,
                rowInfo = country.unMember?.toYesNo()
            )
        }
    }
}