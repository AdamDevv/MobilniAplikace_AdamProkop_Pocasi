package cz.utb.pocasi

import android.app.Application
import cz.utb.pocasi.data.remote.createWeatherApi
import cz.utb.pocasi.data.repository.WeatherRepository

class PocasiApplication : Application() {
    val weatherRepository by lazy { WeatherRepository(createWeatherApi()) }
}
