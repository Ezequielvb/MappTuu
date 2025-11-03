package com.example.mapptuu.ui.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mapptuu.data.model.Activity
import com.example.mapptuu.data.repository.ActivityRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MappTuuCreateViewModel @Inject constructor(
    private val _repo: ActivityRepository
): ViewModel(){

    private val _uiState = MutableStateFlow<MappTuuCreateUiState>(MappTuuCreateUiState.Idle)

    val uiState: StateFlow<MappTuuCreateUiState>
        get() = _uiState.asStateFlow()

    fun createActivity(name: String, image: Int) {
        if (name.isBlank()) {
            _uiState.value = MappTuuCreateUiState.Error("El nombre no puede estar vacío")
            return
        }

        viewModelScope.launch {
            try {
                _uiState.value = MappTuuCreateUiState.Saving
                delay(500) // Simulación de guardado

                val newId = _repo.getLastId() + 1
                val newActivity = Activity(
                    id = newId,
                    name = name.trim(),
                    image = image
                )

                _repo.addActivity(newActivity)
                _uiState.value = MappTuuCreateUiState.Success(newActivity)
            } catch (exception: Exception) {
                _uiState.value = MappTuuCreateUiState.Error(exception.message ?: "Error al crear la actividad")
            }
        }
    }

    fun resetState() {
        _uiState.value = MappTuuCreateUiState.Idle
    }
}

// La Sealed Class define todos los estados posibles de la UI
sealed class MappTuuCreateUiState(){
    // Estado inicial (sin acción)
    object Idle: MappTuuCreateUiState()

    // Estado de guardando
    object Saving: MappTuuCreateUiState()

    // Estado de Error
    data class Error(val message : String): MappTuuCreateUiState()

    // Estado de Éxito (con la actividad creada)
    data class Success(val activity: Activity) : MappTuuCreateUiState()
}