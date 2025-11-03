package com.example.mapptuu.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.mapptuu.data.model.Activity
import com.example.mapptuu.data.repository.ActivityRepository
import com.example.mapptuu.navegation.Destination
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MappTuuDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val _repo: ActivityRepository
): ViewModel(){

    private val _uiState = MutableStateFlow<MappTuuDetailUiState>(MappTuuDetailUiState.Loading)

    val uiState: StateFlow<MappTuuDetailUiState>
        get() = _uiState.asStateFlow()

    init {
        // Obtener el ID de la ruta de navegación
        val route = savedStateHandle.toRoute<Destination.Detail>()
        val activityId = route.id
        loadActivity(activityId)
    }

    private fun loadActivity(activityId: Long) {
        viewModelScope.launch {
            _uiState.value = MappTuuDetailUiState.Loading
            delay(1000) // Simulación de carga
            _repo.getActivityID(activityId)
                .catch { exception ->
                    _uiState.value = MappTuuDetailUiState.Error(exception.message ?: "Error desconocido")
                }
                .collect { activity ->
                    if (activity != null) {
                        // Cuando la actividad se recibe, se pasa al estado 'Loaded'
                        _uiState.value = MappTuuDetailUiState.Loaded(activity)
                    } else {
                        // Si la actividad es null, significa que no se encontró
                        _uiState.value = MappTuuDetailUiState.Error("Actividad no encontrada")
                    }
                }
        }
    }
}

// La Sealed Class define todos los estados posibles de la UI
sealed class MappTuuDetailUiState(){
    // 1. Estado de Carga
    object Loading: MappTuuDetailUiState()

    // 2. Estado de Error
    data class Error(val message : String): MappTuuDetailUiState()

    // 3. Estado de Éxito (con los datos de la actividad)
    data class Loaded(val activity: Activity) : MappTuuDetailUiState()
}