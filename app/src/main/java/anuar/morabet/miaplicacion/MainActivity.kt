package anuar.morabet.miaplicacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import anuar.morabet.miaplicacion.ui.theme.TemaAppLibros


class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val sistemaEstaEnOscuro = isSystemInDarkTheme()

            // 2. Creamos la variable de estado "mágica" que controlará toda la app
            var esModoOscuro by remember { mutableStateOf(sistemaEstaEnOscuro) }

            // 3. Le pasamos la variable a TU tema personalizado
            TemaAppLibros(darkTheme = esModoOscuro) {
                val windowSizeClass = calculateWindowSizeClass(this)
                val widthSizeClass = windowSizeClass.widthSizeClass

                // 4. Le pasamos el control a la navegación
                Navegacion(
                    widthSize = widthSizeClass,
                    isDarkMode = esModoOscuro,
                    onDarkModeChange = { nuevoValor -> esModoOscuro = nuevoValor }
                )
            }
        }
    }
}

sealed class ListaPantallas(val direccion: String) {
    object Principal : ListaPantallas("PantallaPrincipal")
    object ListaLibros : ListaPantallas("PantallaListadoLibros")
    object  Perfil : ListaPantallas("perfil")
    object Detalle : ListaPantallas("PantallaDetalle")
}



