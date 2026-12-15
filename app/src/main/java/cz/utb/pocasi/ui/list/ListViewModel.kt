package cz.utb.pocasi.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.utb.pocasi.data.City
import cz.utb.pocasi.data.repository.LocationRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ListUiState(
    val locating: Boolean = false,
    val error: String? = null,
    val myLocation: City? = null,
)

class ListViewModel(private val locationRepository: LocationRepository) : ViewModel() {
    private val mutableUi = MutableStateFlow(ListUiState())
    val ui = mutableUi.asStateFlow()

    fun locate() {
        mutableUi.value = ListUiState(locating = true)
        viewModelScope.launch {
            mutableUi.value = try {
                val city = locationRepository.currentLocation()
                if (city == null) ListUiState(error = "Could not get your location. Is location turned on?")
                else ListUiState(myLocation = city)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                ListUiState(error = "Could not get your location.")
            }
        }
    }

    fun permissionDenied() { mutableUi.value = ListUiState(error = "Location permission was denied.") }
    fun locationOpened() { mutableUi.update { it.copy(myLocation = null) } }
}
