package cz.utb.pocasi.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.utb.pocasi.data.Weather
import cz.utb.pocasi.data.repository.WeatherRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(val weather: Weather) : DetailUiState
    data class Error(val message: String) : DetailUiState
}

class DetailViewModel(
    private val repository: WeatherRepository,
    private val latitude: Double,
    private val longitude: Double,
) : ViewModel() {
    private val mutableUi = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val ui = mutableUi.asStateFlow()

    init { load() }

    fun load() {
        mutableUi.value = DetailUiState.Loading
        viewModelScope.launch {
            mutableUi.value = try {
                DetailUiState.Success(repository.forecast(latitude, longitude))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                DetailUiState.Error("Could not load the weather. Check your internet connection.")
            }
        }
    }
}
