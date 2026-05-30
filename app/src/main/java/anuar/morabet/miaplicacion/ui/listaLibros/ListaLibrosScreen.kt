package anuar.morabet.miaplicacion.ui.listaLibros

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import anuar.morabet.miaplicacion.data.BookDto

@Composable
fun pantallaEstadoLibros(
    uiState: ListaLibrosUiState,
    librosFavoritos: List<BookDto>,
    onFavoritoClick: (BookDto) -> Unit,
    onLibroClick: (BookDto) -> Unit, // <-- NUEVO
){
    when (uiState) {
        is ListaLibrosUiState.Error -> pantallaError(uiState.mensaje)
        ListaLibrosUiState.Loading -> pantallaCarga()
        is ListaLibrosUiState.Success -> {
            pantallaListaLibros(
                libros = uiState.libros,
                librosFavoritos = librosFavoritos,
                onFavoritoClick = onFavoritoClick,
                onLibroClick = onLibroClick // <-- Se lo pasamos aquí
            )
        }
    }
}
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
fun pantallaListaLibros(
    libros: List<BookDto>,
    librosFavoritos: List<BookDto>,
    onFavoritoClick: (BookDto) -> Unit,
    onLibroClick: (BookDto) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        if (libros.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No se encontraron libros con esos filtros.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 16.sp)
            }
        } else {
            Text(
                text = "Se han encontrado ${libros.size} libros:",
                modifier = Modifier.padding(bottom = 12.dp),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(libros.size) { index ->
                    val libro = libros[index]
                    val esFav = librosFavoritos.contains(libro)

                    LibroCard(
                        libro = libro,
                        esFavorito = esFav,
                        onFavoritoClick = { onFavoritoClick(libro) },
                        onClick = { onLibroClick(libro) }
                    )
                }
            }
        }
    }
}
@Composable
fun LibroCard(
    libro: BookDto,
    esFavorito: Boolean,
    onFavoritoClick: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically // Centra verticalmente el botón con el texto
        ) {

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = libro.title,
                    fontSize = 20.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))

                val autores = libro.author_name?.joinToString(", ") ?: "Autor desconocido"
                val anio = libro.first_publish_year?.toString() ?: "N/A"

                Text(
                    text = "Autor: $autores   Año: $anio",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(onClick = onFavoritoClick) {
                Icon(
                    imageVector = if (esFavorito) Icons.Default.Star else Icons.Outlined.ShoppingCart,
                    contentDescription = "Favorito",
                    tint = if (esFavorito)
                        MaterialTheme.colorScheme.primary
                    else
                        MaterialTheme.colorScheme.outline
                )
            }
        }
    }
}
