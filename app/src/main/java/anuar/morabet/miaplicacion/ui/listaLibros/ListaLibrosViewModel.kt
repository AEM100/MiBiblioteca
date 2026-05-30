package anuar.morabet.miaplicacion.ui.listaLibros

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import anuar.morabet.miaplicacion.data.BookDto
import anuar.morabet.miaplicacion.data.BookResponse
import anuar.morabet.miaplicacion.data.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ListadoViewModel : ViewModel() {
    var listaDeLibros by mutableStateOf<List<BookDto>>(emptyList())
    var estaCargando by mutableStateOf(false)
    private val _uiState = MutableStateFlow<ListaLibrosUiState>(ListaLibrosUiState.Loading)

    val uiState: StateFlow<ListaLibrosUiState> = _uiState.asStateFlow()
    fun buscarLibros(autor: String, titulo: String, genero: String, anioMin: Int?) {
        _uiState.value = ListaLibrosUiState.Loading
        viewModelScope.launch {
            estaCargando = true
            try {
                val respuesta: BookResponse = RetrofitClient.service.getBooks(
                    author = autor.ifBlank { null },
                    title = titulo.ifBlank { null },
                    subject = genero.ifBlank { null }
                )

                val librosObtenidos = respuesta.docs ?: emptyList()

                val librosFiltrados = if (anioMin != null) {
                    librosObtenidos.filter { libro ->
                        libro.first_publish_year != null && libro.first_publish_year >= anioMin
                    }
                } else {
                    librosObtenidos
                }

                listaDeLibros = librosFiltrados
                _uiState.value = ListaLibrosUiState.Success(librosFiltrados)

            } catch (e: Exception) {
                e.printStackTrace()
                listaDeLibros = emptyList()
                _uiState.value = ListaLibrosUiState.Error("Error al conectar")
            } finally {
                estaCargando = false
            }
        }
    }
}