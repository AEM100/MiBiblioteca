package anuar.morabet.miaplicacion

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import anuar.morabet.miaplicacion.ui.caracteristicas.CaracteristicasScreen
import anuar.morabet.miaplicacion.ui.home.HomeScreen
import anuar.morabet.miaplicacion.ui.home.HomeScreenAction
import anuar.morabet.miaplicacion.ui.home.HomeViewModel
import anuar.morabet.miaplicacion.ui.listaLibros.ListadoViewModel
import anuar.morabet.miaplicacion.ui.listaLibros.pantallaEstadoLibros
import anuar.morabet.miaplicacion.ui.perfil.PerfilScreenContent
import anuar.morabet.miaplicacion.ui.perfil.PerfilUiState

@Composable
fun Navegacion(
    widthSize: WindowWidthSizeClass,
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit
) {
    val controlador = rememberNavController()
    val homeViewModel: HomeViewModel = viewModel()
    val navBackStackEntry by controlador.currentBackStackEntryAsState()
    val rutaActual = navBackStackEntry?.destination?.route

    val esMovilVertical = widthSize == WindowWidthSizeClass.Compact

    Row(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.displayCutout)
    ) {

        if (!esMovilVertical) {
            NavigationRail(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Spacer(modifier = Modifier.weight(1f))

                NavigationRailItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Buscar") },
                    label = { Text("Buscar") },
                    selected = rutaActual == ListaPantallas.Principal.direccion,
                    onClick = {
                        if (rutaActual != ListaPantallas.Principal.direccion) {
                            controlador.navigate(ListaPantallas.Principal.direccion) {
                                popUpTo(controlador.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )

                Spacer(modifier = Modifier.height(12.dp))

                NavigationRailItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
                    label = { Text("Perfil") },
                    selected = rutaActual == ListaPantallas.Perfil.direccion,
                    onClick = {
                        if (rutaActual != ListaPantallas.Perfil.direccion) {
                            controlador.navigate(ListaPantallas.Perfil.direccion) {
                                popUpTo(controlador.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )

                Spacer(modifier = Modifier.weight(1f))
            }
        }
        Scaffold(
            modifier = Modifier.weight(1f),
            bottomBar = {
                // Solo pintamos la barra inferior si está en vertical
                if (esMovilVertical) {
                    NavigationBar(modifier = Modifier.fillMaxWidth()) {
                        NavigationBarItem(
                            icon = { Icon(Icons.Default.Home, contentDescription = "Buscar") },
                            label = { Text("Buscar") },
                            selected = rutaActual == ListaPantallas.Principal.direccion,
                            onClick = {
                                if (rutaActual != ListaPantallas.Principal.direccion) {
                                    controlador.navigate(ListaPantallas.Principal.direccion) {
                                        popUpTo(controlador.graph.startDestinationId) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            }
                        )

                        NavigationBarItem(
                            icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
                            label = { Text("Perfil") },
                            selected = rutaActual == ListaPantallas.Perfil.direccion,
                            onClick = {
                                if (rutaActual != ListaPantallas.Perfil.direccion) {
                                    controlador.navigate(ListaPantallas.Perfil.direccion) {
                                        popUpTo(controlador.graph.startDestinationId) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            }
                        )
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = controlador,
                startDestination = ListaPantallas.Principal.direccion,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(ListaPantallas.Principal.direccion) {
                    HomeScreen(controler = controlador, principalViewModel = homeViewModel)
                }

                composable(ListaPantallas.ListaLibros.direccion) {
                    val listadoVM: ListadoViewModel = viewModel()
                    val estadoRecogido by listadoVM.uiState.collectAsStateWithLifecycle()
                    val favoritosRecogidos by homeViewModel.librosFavoritos.collectAsStateWithLifecycle()

                    LaunchedEffect(key1 = true) {
                        listadoVM.buscarLibros(
                            autor = homeViewModel.autorEscrito,
                            titulo = homeViewModel.tituloSeleccionado,
                            genero = homeViewModel.generoSeleccionado,
                            anioMin = homeViewModel.anioMinSeleccionado.toIntOrNull()
                        )
                    }

                    pantallaEstadoLibros(
                        uiState = estadoRecogido,
                        librosFavoritos = favoritosRecogidos,
                        onFavoritoClick = { libro ->
                            homeViewModel.onAction(HomeScreenAction.ToggleFavorito(libro))
                        },
                        onLibroClick = { libro ->
                            homeViewModel.seleccionarLibro(libro)
                            controlador.navigate(ListaPantallas.Detalle.direccion)
                        }
                    )
                }

                composable(ListaPantallas.Perfil.direccion) {
                    val favoritosRecogidos by homeViewModel.librosFavoritos.collectAsStateWithLifecycle()

                    val estadoPerfil = PerfilUiState.Success(
                        nombreUsuario = "Juan Pérez",
                        fotoPerfilUrl = null,
                        librosGuardados = favoritosRecogidos
                    )

                    PerfilScreenContent(
                        uiState = estadoPerfil,
                        isDarkMode = isDarkMode,             // 🆕 Se lo inyectamos al contenido
                        onDarkModeChange = onDarkModeChange, // 🆕 Se lo inyectamos al contenido
                        onFavoritoClick = { libro -> /* tu lógica */ },
                        onLibroClick = { libro -> /* tu lógica */ }
                    )
                }


                composable(ListaPantallas.Detalle.direccion) {
                    val favoritosRecogidos by homeViewModel.librosFavoritos.collectAsStateWithLifecycle()
                    val libroSeleccionado = homeViewModel.libroSeleccionado
                    val esFav = favoritosRecogidos.contains(libroSeleccionado)

                    CaracteristicasScreen(
                        libro = libroSeleccionado,
                        esFavorito = esFav,
                        widthSizeClass = widthSize,
                        onFavoritoClick = {
                            libroSeleccionado?.let { libro ->
                                homeViewModel.onAction(HomeScreenAction.ToggleFavorito(libro))
                            }
                        },
                        onVolverClick = {
                            controlador.popBackStack()
                        }
                    )
                }
            }
        }
    }
}