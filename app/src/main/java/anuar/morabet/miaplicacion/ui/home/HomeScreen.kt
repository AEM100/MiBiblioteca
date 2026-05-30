package anuar.morabet.miaplicacion.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import anuar.morabet.miaplicacion.ListaPantallas

@Composable
fun HomeScreen(
    controler: NavHostController,
    principalViewModel: HomeViewModel,
    modifier: Modifier = Modifier
) {
    PantallaContenido(
        autor = principalViewModel.autorEscrito,
        titulo = principalViewModel.tituloSeleccionado,
        generoSeleccionado = principalViewModel.generoSeleccionado,
        anioMin = principalViewModel.anioMinSeleccionado,
        modifier = modifier.fillMaxSize(),
        onAction = { action ->
            principalViewModel.onAction(action)
        },
        onBuscarClick = {
            controler.navigate(ListaPantallas.ListaLibros.direccion)
        }
    )
}

@Composable
fun PantallaContenido(
    autor: String,
    titulo: String,
    generoSeleccionado: String,
    anioMin: String,
    modifier: Modifier = Modifier,
    onAction: (HomeScreenAction) -> Unit,
    onBuscarClick: () -> Unit
) {
    // EL ORDEN AQUÍ ES CRÍTICO:
    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text("Escribe las características del libro que buscas", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(10.dp))

        Text("Autor")
        TextField(
            value = autor,
            onValueChange = { onAction(HomeScreenAction.AutorChanged(it)) },
            label = { Text("Autor del libro") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(10.dp))

        Text("Título")
        TextField(
            value = titulo,
            onValueChange = { onAction(HomeScreenAction.TituloChanged(it)) },
            label = { Text("Título del libro") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(10.dp))

        Text("Género")
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            CheckboxConTextoArriba(
                texto = "Fantasía",
                checked = generoSeleccionado == "Fantasia",
                onCheck = { onAction(HomeScreenAction.GeneroChanged("Fantasia")) }
            )
            CheckboxConTextoArriba(
                texto = "Terror",
                checked = generoSeleccionado == "Terror",
                onCheck = { onAction(HomeScreenAction.GeneroChanged("Terror")) }
            )
            CheckboxConTextoArriba(
                texto = "Ciencia Ficción",
                checked = generoSeleccionado == "Ciencia Ficcion",
                onCheck = { onAction(HomeScreenAction.GeneroChanged("Ciencia Ficcion")) }
            )
        }
        Spacer(modifier = Modifier.height(10.dp))

        Text("Año mínimo de publicación")
        TextField(
            value = anioMin,
            onValueChange = { onAction(HomeScreenAction.AnioChanged(it)) },
            label = { Text("Año mínimo") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onBuscarClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buscar")
        }
    }
}
@Composable
fun CheckboxConTextoArriba(
    texto: String,
    checked: Boolean,
    onCheck: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(5.dp)
    ) {
        Text(texto)
        Checkbox(
            checked = checked,
            onCheckedChange = { onCheck() }
        )
    }
}
@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun PreviewPantalla() {

    val navController = rememberNavController()

    val viewModel: HomeViewModel = viewModel()
    HomeScreen(
        modifier = Modifier.fillMaxSize(),
        controler = navController,
        principalViewModel = viewModel
    )
}

