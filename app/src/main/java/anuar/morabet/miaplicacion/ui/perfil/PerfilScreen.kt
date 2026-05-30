package anuar.morabet.miaplicacion.ui.perfil

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import anuar.morabet.miaplicacion.data.BookDto
import anuar.morabet.miaplicacion.ui.listaLibros.LibroCard

import androidx.compose.material3.Switch
import androidx.compose.ui.draw.scale

@Composable
fun pantallaError(mensaje: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = mensaje,
            color = MaterialTheme.colorScheme.error,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun pantallaCarga() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun pantallaPerfil(
    librosGuardados: List<BookDto>,
    nombreUsuario: String,
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    onFavoritoClick: (BookDto) -> Unit,
    onLibroClick: (BookDto) -> Unit,
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        // 🔄 ACTUALIZADO: Color adaptativo para el fondo del avatar
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        imageVector = Icons.Default.AccountCircle,
                        contentDescription = "Foto de perfil",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop,
                        colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(MaterialTheme.colorScheme.onSurfaceVariant)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Text(
                    text = nombreUsuario,
                    fontSize = 24.sp,
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.weight(1f))
                Switch(
                    checked = isDarkMode,
                    onCheckedChange = onDarkModeChange,
                    modifier = Modifier.scale(0.75f)
                )
            }
        }

        item {
            HorizontalDivider(modifier = Modifier.padding(bottom = 16.dp))
        }

        item {
            Text(
                text = "Mis Libros Guardados",
                fontSize = 18.sp,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 12.dp)
            )
        }

        if (librosGuardados.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Aún no tienes libros guardados.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            items(librosGuardados) { libro ->
                LibroCard(
                    libro = libro,
                    esFavorito = true,
                    onFavoritoClick = { onFavoritoClick(libro) },
                    onClick = { onLibroClick(libro) }
                )
            }
        }
    }
}

@Composable
fun PerfilScreenContent(
    uiState: PerfilUiState,
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    onFavoritoClick: (BookDto) -> Unit,
    onLibroClick: (BookDto) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        when (uiState) {
            is PerfilUiState.Loading -> {
                pantallaCarga()
            }

            is PerfilUiState.Error -> {
                pantallaError(uiState.mensaje)
            }

            is PerfilUiState.Success -> {
                pantallaPerfil(
                    librosGuardados = uiState.librosGuardados,
                    nombreUsuario = uiState.nombreUsuario,
                    isDarkMode = isDarkMode,             // 🆕 Pasamos el dato
                    onDarkModeChange = onDarkModeChange, // 🆕 Pasamos el evento
                    onFavoritoClick = onFavoritoClick,
                    onLibroClick = onLibroClick
                )
            }
        }
    }
}