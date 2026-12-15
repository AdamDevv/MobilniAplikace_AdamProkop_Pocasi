package cz.utb.pocasi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import cz.utb.pocasi.data.cities
import cz.utb.pocasi.ui.detail.DetailRoute
import cz.utb.pocasi.ui.list.ListScreen
import kotlinx.serialization.Serializable

@Serializable
object ListDestination

@Serializable
data class DetailDestination(val name: String, val latitude: Double, val longitude: Double)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize().safeDrawingPadding()) {
                    val navController = rememberNavController()
                    NavHost(navController, startDestination = ListDestination) {
                        composable<ListDestination> {
                            ListScreen(cities) { city ->
                                navController.navigate(DetailDestination(city.name, city.latitude, city.longitude))
                            }
                        }
                        composable<DetailDestination> { entry ->
                            val detail = entry.toRoute<DetailDestination>()
                            DetailRoute(detail.name, detail.latitude, detail.longitude, onBack = { navController.popBackStack() })
                        }
                    }
                }
            }
        }
    }
}
