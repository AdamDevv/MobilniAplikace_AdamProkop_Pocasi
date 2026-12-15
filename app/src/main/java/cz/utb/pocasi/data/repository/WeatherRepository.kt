package cz.utb.pocasi.data.repository

import cz.utb.pocasi.data.Weather
import cz.utb.pocasi.data.remote.WeatherApi

class WeatherRepository(private val api: WeatherApi) {
    suspend fun forecast(latitude: Double, longitude: Double): Weather =
        api.forecast(latitude, longitude).toWeather()
}
