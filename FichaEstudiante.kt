
package garcia.victor.introduccion

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FichaEstudiante() {

    var nombre by remember { mutableStateOf("Gerson Aminadab") }
    var carrera by remember { mutableStateOf("Ingenieria") }
    var semestre by remember { mutableStateOf("6") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Mi Ficha")
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            TarjetaEstudiante(
                nombre = nombre,
                carrera = carrera,
                semestre = semestre
            )
        }
    }
}

@Composable
fun TarjetaEstudiante(
    nombre: String,
    carrera: String,
    semestre: String
) {

    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier.padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                val inicial = nombre.firstOrNull()?.toString() ?: "?"

                Text(text = inicial.uppercase())
            }

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = if (nombre.isEmpty()) "Sin nombre" else nombre
                )

                Text(text = carrera)

                Text(text = "Semestre: $semestre")
            }
        }
    }
}
