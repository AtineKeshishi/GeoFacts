package com.example.geofacts.data.mapper

import com.example.geofacts.data.remote.dto.CountryDto
import com.example.geofacts.domain.model.Country


fun CountryDto.toCountry() = Country(
    commonName = name?.common,
    officialName = name?.official,
    nativeCommonName = name?.nativeName?.values?.firstOrNull()?.common,
    nativeOfficialName = name?.nativeName?.values?.firstOrNull()?.official,
    independent = independent,
    status = status,
    unMember = unMember,
    currencySymbol = currencies.values.firstOrNull()?.symbol,
    currencyName = currencies.values.firstOrNull()?.name,
    capital = capital,
    region = region,
    subregion = subregion,
    languages = languages,
    borders = borders,
    area = area,
    googleMaps = maps?.googleMaps,
    population = population,
    timezones = timezones,
    continents = continents,
    flagPath = flags?.png,
    flagDescription = flags?.alt

)