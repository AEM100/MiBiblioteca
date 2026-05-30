package anuar.morabet.miaplicacion.ui.perfil

import anuar.morabet.miaplicacion.data.BookDto

sealed interface PerfilUiState {
    data object Loading : PerfilUiState
    data class Success(
        val nombreUsuario: String,
        val fotoPerfilUrl: String?,
        val librosGuardados: List<BookDto>,
    ) : PerfilUiState
    data class Error(val mensaje: String) : PerfilUiState
}