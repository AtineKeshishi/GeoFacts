package com.example.geofacts.di

import com.example.geofacts.data.remote.api.CountryApiService
import com.example.geofacts.data.repository.DefaultCountryRepository
import com.example.geofacts.domain.repository.CountryRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.takeFrom
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideHttpClient(): HttpClient {
        return HttpClient(OkHttp) {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        isLenient = false
                    }
                )
            }

            install(HttpTimeout) {
                connectTimeoutMillis = 30_000
                requestTimeoutMillis = 30_000
                socketTimeoutMillis = 30_000
            }

            defaultRequest {
                url {
                    takeFrom("https://restcountries.com/v3.1/")
                }

                contentType(ContentType.Application.Json)
            }

            install(Logging) {
                logger = Logger.DEFAULT
                level = LogLevel.BODY
            }
        }
    }

    @Provides
    @Singleton
    fun provideCountryApiService(httpClient: HttpClient) = CountryApiService(httpClient)


    @Provides
    @Singleton
    fun provideDefaultCountryRepository(apiService: CountryApiService) = DefaultCountryRepository(apiService)


    @Provides
    @Singleton
    fun provideCountryRepository(defaultCountryRepository: DefaultCountryRepository): CountryRepository = defaultCountryRepository
}