package cz.utb.pocasi.ui.list

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import cz.utb.pocasi.PocasiApplication
import cz.utb.pocasi.data.City

@Composable
fun ListRoute(cities: List<City>, onCityClick: (City) -> Unit) {
    val app = LocalContext.current.applicationContext as PocasiApplication
    val model: ListViewModel = viewModel(factory = viewModelFactory {
        initializer { ListViewModel(app.locationRepository) }
    })
    val ui by model.ui.collectAsStateWithLifecycle()

    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { result ->
        if (result.values.any { it }) model.locate() else model.permissionDenied()
    }

    LaunchedEffect(ui.myLocation) {
        ui.myLocation?.let {
            model.locationOpened()
            onCityClick(it)
        }
    }

    ListScreen(cities, ui, onCityClick, onMyLocationClick = {
        permissionLauncher.launch(arrayOf(Manifest.permission.ACCESS_COARSE_LOCATION, Manifest.permission.ACCESS_FINE_LOCATION))
    })
}

@Composable
fun ListScreen(cities: List<City>, ui: ListUiState, onCityClick: (City) -> Unit, onMyLocationClick: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Weather", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = onMyLocationClick, enabled = !ui.locating, modifier = Modifier.fillMaxWidth()) {
            Text(if (ui.locating) "Finding your location…" else "Weather at my location")
        }
        ui.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(cities, key = { it.name }) { city ->
                Card(onClick = { onCityClick(city) }, modifier = Modifier.fillMaxWidth()) {
                    Text(city.name, Modifier.padding(16.dp), style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}
