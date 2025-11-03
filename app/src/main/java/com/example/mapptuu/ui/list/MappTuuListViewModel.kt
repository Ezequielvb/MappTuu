package com.example.mapptuu.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mapptuu.data.model.Activity
import com.example.mapptuu.data.repository.ActivityRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MappTuuListViewModel @Inject constructor(
    private val _repo: ActivityRepository
): ViewModel(){

    private val _uiState = MutableStateFlow<MappTuuListUiState>(MappTuuListUiState.Loading)

    val uiState: StateFlow<MappTuuListUiState>
        get() = _uiState.asStateFlow()

    init {
        loadActivity()
    }

    private fun loadActivity() {
        viewModelScope.launch {
            _uiState.value = MappTuuListUiState.Loading
            delay(1000) // Simulación de carga
            _repo.getAllActivities()
                .catch { exception ->
                    _uiState.value = MappTuuListUiState.Error(exception.message ?: "Error desconocido")
                }
                .collect { activityList ->
                    // Cuando la lista se recibe, se pasa al estado 'Loaded'
                    _uiState.value = MappTuuListUiState.Loaded(activityList)
                }
        }
    }

    fun onRefresh() {
        loadActivity()
    }
}

// La Sealed Class define todos los estados posibles de la UI
sealed class MappTuuListUiState(){
    // 1. Estado de Carga (antes 'New')
    object Loading: MappTuuListUiState()

    // 2. Estado de Error
    data class Error(val message : String): MappTuuListUiState()

    // 3. Estado de Éxito (con los datos)
    //    Cambiado 'pokemons' a 'activities' para que coincida
    data class Loaded(val activities: List<Activity> ) : MappTuuListUiState()
}
