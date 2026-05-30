package anuar.morabet.miaplicacion.ui.caracteristicas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import anuar.morabet.miaplicacion.data.BookDto
import coil.compose.AsyncImage
import coil.request.ImageRequest
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CaracteristicasScreen(
    libro: BookDto?,
    esFavorito: Boolean,
    widthSizeClass: WindowWidthSizeClass,
    onFavoritoClick: () -> Unit,
    onVolverClick: () -> Unit
) {
    if (libro == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(
                text = "No se han podido cargar los detalles del libro.",
                // 🔄 CAMBIO: Color de texto secundario del tema
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    val esPantallaAncha = widthSizeClass != WindowWidthSizeClass.Compact

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle del Libro", fontWeight = FontWeight.Bold) },
                windowInsets = WindowInsets(0.dp),
                navigationIcon = {
                    IconButton(onClick = onVolverClick) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                },
                actions = {
                    IconButton(onClick = onFavoritoClick) {
                        Icon(
                            imageVector = if (esFavorito) Icons.Default.FavoriteBorder else Icons.Outlined.Favorite,
                            contentDescription = "Favorito",
                            // 🔄 CAMBIO: Si es favorito, usa el color primario de tu tema (Azul)
                            tint = if (esFavorito) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        if (esPantallaAncha) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                horizontalArrangement = Arrangement.spacedBy(32.dp),
                verticalAlignment = Alignment.Top
            ) {
                DetallePortada(libro = libro)

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = libro.title,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 34.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    val autores = libro.author_name?.joinToString(", ") ?: "Autor desconocido"
                    Text(
                        text = "por $autores",
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.secondary
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    DetalleTarjetaTecnica(libro = libro)
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                DetallePortada(libro = libro)

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = libro.title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    lineHeight = 30.sp
                )
                Spacer(modifier = Modifier.height(6.dp))

                val autores = libro.author_name?.joinToString(", ") ?: "Autor desconocido"
                Text(
                    text = "por $autores",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                DetalleTarjetaTecnica(libro = libro)
            }
        }
    }
}

@Composable
fun DetallePortada(libro: BookDto) {
    if (libro.cover_i != null) {
        val urlPortada = "https://covers.openlibrary.org/b/id/${libro.cover_i}-L.jpg"

        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(urlPortada)
                .crossfade(true)
                .build(),
            contentDescription = "Portada de ${libro.title}",
            modifier = Modifier
                .width(160.dp)
                .height(240.dp)
                .clip(RoundedCornerShape(16.dp))
                // 🔄 CAMBIO: Fondo neutral que cambia con el Modo Oscuro
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentScale = ContentScale.Crop
        )
    } else {
        Box(
            modifier = Modifier
                .width(160.dp)
                .height(240.dp)
                .clip(RoundedCornerShape(16.dp))
                // 🔄 CAMBIO: Fondo neutral para el marcador de posición
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                    // 🔄 CAMBIO: Icono secundario adaptado al tema
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Sin Portada",
                    fontSize = 12.sp,
                    // 🔄 CAMBIO: Texto secundario adaptado al tema
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun DetalleTarjetaTecnica(libro: BookDto) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            // Nota: Aquí ya lo tenías genial usando Material 3 de forma correcta
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Información Adicional",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            FilaDato(etiqueta = "Año de publicación", valor = libro.first_publish_year?.toString() ?: "Desconocido")
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            FilaDato(etiqueta = "Idiomas", valor = libro.language?.joinToString(", ")?.uppercase() ?: "N/A")
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            FilaDato(etiqueta = "Páginas (Media)", valor = libro.number_of_pages_median?.toString() ?: "No especificado")
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            val temas = libro.subject?.take(4)?.joinToString(", ") ?: "No hay categorías asociadas"
            FilaDato(etiqueta = "Temas", valor = temas)
        }
    }
}

@Composable
fun FilaDato(etiqueta: String, valor: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = etiqueta,
            fontSize = 14.sp,
            // 🔄 CAMBIO: Las etiquetas técnicas ahora son color secundario del tema
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(0.4f)
        )
        Text(
            text = valor,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(0.6f)
        )
    }
}