package cz.utb.pocasi.data.remote

import cz.utb.pocasi.data.DayForecast
import cz.utb.pocasi.data.Weather
import cz.utb.pocasi.data.convertWeatherCodeToDescription
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.time.LocalDate

@Serializable
data class CurrentDto(
    @SerialName("temperature_2m") val temperature: Double,
    @SerialName("wind_speed_10m") val windSpeed: Double,
    @SerialName("weather_code") val weatherCode: Int,
)

@Serializable
data class DailyDto(
    val time: List<String>,
    @SerialName("temperature_2m_max") val max: List<Double>,
    @SerialName("temperature_2m_min") val min: List<Double>,
    @SerialName("weather_code") val weatherCode: List<Int>,
)

@Serializable
data class ForecastDto(val current: CurrentDto, val daily: DailyDto) {
    fun toWeather(): Weather {
        val days = daily.time.indices.map { i ->
            DayForecast(LocalDate.parse(daily.time[i]), daily.max[i], daily.min[i], convertWeatherCodeToDescription(daily.weatherCode[i]))
        }
        return Weather(current.temperature, current.windSpeed, convertWeatherCodeToDescription(current.weatherCode), days)
    }
}
