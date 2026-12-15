package cz.utb.pocasi.ui.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import cz.utb.pocasi.PocasiApplication
import cz.utb.pocasi.data.DayForecast
import cz.utb.pocasi.data.Weather
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun DetailRoute(name: String, latitude: Double, longitude: Double, onBack: () -> Unit) {
    val app = LocalContext.current.applicationContext as PocasiApplication
    val model: DetailViewModel = viewModel(factory = viewModelFactory {
        initializer { DetailViewModel(app.weatherRepository, latitude, longitude) }
    })
    val ui by model.ui.collectAsStateWithLifecycle()
    DetailScreen(name, ui, model::load, onBack)
}

@Composable
fun DetailScreen(name: String, ui: DetailUiState, onRetry: () -> Unit, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        TextButton(onClick = onBack, contentPadding = PaddingValues(0.dp)) { Text("← Back") }
        Text(name, style = MaterialTheme.typography.headlineMedium)
        when (ui) {
            is DetailUiState.Loading -> CircularProgressIndicator()
            is DetailUiState.Error -> {
                Text(ui.message, color = MaterialTheme.colorScheme.error)
                Button(onClick = onRetry) { Text("Try again") }
            }
            is DetailUiState.Success -> WeatherContent(ui.weather)
        }
    }
}

@Composable
private fun WeatherContent(weather: Weather) {
    Text("${weather.temperature} °C", style = MaterialTheme.typography.displayMedium)
    Text(weather.description, style = MaterialTheme.typography.titleMedium)
    Text("Wind: ${weather.windSpeed} km/h")
    Text("5-day forecast", style = MaterialTheme.typography.titleMedium)
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(weather.days) { day -> DayRow(day) }
    }
}

private val dayFormat = DateTimeFormatter.ofPattern("EEE, MMM d", Locale.ENGLISH)

@Composable
private fun DayRow(day: DayForecast) {
    Card(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(day.date.format(dayFormat), style = MaterialTheme.typography.titleSmall)
                Text(day.description)
            }
            Text("${day.min} / ${day.max} °C")
        }
    }
}
