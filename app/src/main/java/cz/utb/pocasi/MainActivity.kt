package cz.utb.pocasi

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import cz.utb.pocasi.ui.theme.PocasiTheme
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PocasiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        val repository = (application as PocasiApplication).weatherRepository
        lifecycleScope.launch {
            try {
                val latitude = 49.2265
                val longitude = 17.6707
                val weather = repository.forecast(latitude, longitude)
                Log.d("Pocasi", """
                    REQUEST:
                    latitude: $latitude
                    longitude: $longitude

                    RESPONSE:
                    now: ${weather.temperature} °C, wind ${weather.windSpeed} km/h, ${weather.description}
                    days: ${weather.days.joinToString("\n") { "${it.date}: ${it.min} až ${it.max} °C, ${it.description}" }}
                """.trimIndent())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("Pocasi", "Volání API selhalo", e)
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PocasiTheme {
        Greeting("Android")
    }
}