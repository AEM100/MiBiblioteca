package anuar.morabet.miaplicacion.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val AzulPrimario = Color(0xFF2196F3)
val GrisFondo = Color(0xFFF5F5F5)
val SuperficieTarjeta = Color(0xFFE0E0E0)

private val PaletaClara = lightColorScheme(
    primary = AzulPrimario,
    background = GrisFondo,
    surface = SuperficieTarjeta,
    onPrimary = Color.White
)

private val PaletaOscura = darkColorScheme(
    primary = Color(0xFF90CAF9),
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onPrimary = Color.Black
)

@Composable
fun TemaAppLibros(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val esquemaColores = if (darkTheme) PaletaOscura else PaletaClara

    MaterialTheme(
        colorScheme = esquemaColores,
        content = content
    )
}