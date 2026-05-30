package anuar.morabet.miaplicacion.ui.listaLibros

import anuar.morabet.miaplicacion.data.BookDto

sealed interface ListaLibrosUiState {
    object Loading : ListaLibrosUiState
    data class Success(val libros: List<BookDto>) : ListaLibrosUiState
    data class Error(val mensaje: String) : ListaLibrosUiState
}
