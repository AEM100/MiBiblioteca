package anuar.morabet.miaplicacion.ui.perfil

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PerfilViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<PerfilUiState>(PerfilUiState.Loading)
    val uiState: StateFlow<PerfilUiState> = _uiState.asStateFlow()

    init {
        cargarDatosPerfil()
    }

    fun cargarDatosPerfil() {
        viewModelScope.launch {
            _uiState.value = PerfilUiState.Loading
            try {
                _uiState.value = PerfilUiState.Success(
                    nombreUsuario = "Juan Pérez",
                    fotoPerfilUrl = null,
                    librosGuardados = emptyList()
                )
            } catch (e: Exception) {
                _uiState.value = PerfilUiState.Error("No se pudo cargar el perfil: ${e.localizedMessage}")
            }
        }
    }
}