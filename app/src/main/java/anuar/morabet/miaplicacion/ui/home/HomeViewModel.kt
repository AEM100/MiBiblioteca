package anuar.morabet.miaplicacion.ui.home

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import anuar.morabet.miaplicacion.data.BookDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel : ViewModel() {
    var autorEscrito by mutableStateOf("")
        private set
    var tituloSeleccionado by mutableStateOf("")
        private set
    var generoSeleccionado by mutableStateOf("")
        private set
    var anioMinSeleccionado by mutableStateOf("")
        private set
    private val _librosFavoritos = MutableStateFlow<List<BookDto>>(emptyList())
    val librosFavoritos: StateFlow<List<BookDto>> = _librosFavoritos.asStateFlow()

    var libroSeleccionado by mutableStateOf<BookDto?>(null)
        private set

    fun seleccionarLibro(libro: BookDto) {
        libroSeleccionado = libro
    }

    fun mutarFavorito(libro: BookDto) {
        val listaActual = _librosFavoritos.value
        _librosFavoritos.value = if (listaActual.contains(libro)) {
            listaActual - libro
        } else {
            listaActual + libro
        }
    }
    fun comprobarGenero(genero: String): Boolean = genero == generoSeleccionado

    fun onAction(action: HomeScreenAction) {
        when(action) {
            is HomeScreenAction.AutorChanged -> autorEscrito = action.autor
            is HomeScreenAction.TituloChanged -> tituloSeleccionado = action.titulo
            is HomeScreenAction.GeneroChanged -> generoSeleccionado = action.genero
            is HomeScreenAction.AnioChanged -> anioMinSeleccionado = action.anio
            is HomeScreenAction.ToggleFavorito -> mutarFavorito(action.libro)
        }
    }
}