package anuar.morabet.miaplicacion.ui.home

import anuar.morabet.miaplicacion.data.BookDto

sealed class HomeScreenAction {

    data class AutorChanged(val autor: String) : HomeScreenAction()

    data class TituloChanged(val titulo: String) : HomeScreenAction()

    data class GeneroChanged(val genero: String) : HomeScreenAction()

    data class AnioChanged(val anio: String) : HomeScreenAction()
    data class ToggleFavorito(val libro: BookDto) : HomeScreenAction()


}