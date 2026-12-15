package cz.utb.pocasi.data.remote

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

private const val BASE_URL = "https://api.open-meteo.com/"

interface WeatherApi {
    @Headers("User-Agent: Pocasi/1.0 (Android; student project)")
    @GET("v1/forecast")
    suspend fun forecast(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String = "temperature_2m,wind_speed_10m,weather_code",
        @Query("daily") daily: String = "temperature_2m_max,temperature_2m_min,weather_code",
        @Query("timezone") timezone: String = "auto",
        @Query("forecast_days") days: Int = 5,
    ): ForecastDto
}

private val json = Json { ignoreUnknownKeys = true }

fun createWeatherApi(): WeatherApi = Retrofit.Builder()
    .baseUrl(BASE_URL)
    .client(OkHttpClient.Builder().callTimeout(10, TimeUnit.SECONDS).build())
    .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
    .build()
    .create()
