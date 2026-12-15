package cz.utb.pocasi

import kotlinx.serialization.Serializable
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
const val BASE_URL = "https://api.open-meteo.com/";

interface WeatherApi {
    @Headers("User-Agent: Pocasi/1.0 (Android; student project)")
    @GET("v1/forecast")
    suspend fun testForecastRequest(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double
    ): TestForecastResponse
}

private val json = Json { ignoreUnknownKeys = true }

fun createWeatherApi(): WeatherApi = Retrofit.Builder()
    .baseUrl(BASE_URL)
    .client(OkHttpClient.Builder().callTimeout(10, TimeUnit.SECONDS).build())
    .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
    .build()
    .create()

@Serializable
data class TestForecastResponse(
    val latitude: Double,
    val longitude: Double,
    val timezone: String,
    val elevation: Double,
)
