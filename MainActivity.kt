
package garcia.victor.introduccion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import garcia.victor.introduccion.ui.theme.IntroduccionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            IntroduccionTheme {
                MenuPrincipal()
            }
        }
    }
}

@Composable
fun MenuPrincipal() {

    var pantalla by remember {
        mutableStateOf(0)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        when (pantalla) {
            0 -> {
                Text(
                    text = "Mis interfaces",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                Button(onClick = { pantalla = 1 }) {
                    Text("Perfil simple")
                }

                Button(onClick = { pantalla = 2 }) {
                    Text("Contador de cafes")
                }

                Button(onClick = { pantalla = 3 }) {
                    Text("Ficha de estudiante")
                }

                Button(onClick = { pantalla = 4 }) {
                    Text("Ficha de persona")
                }
            }

            1 -> PantallaPerfil()
            2 -> ContadorCafes()
            3 -> FichaEstudiante()
            4 -> FichaPersona()
        }

        if (pantalla != 0) {
            Button(
                onClick = { pantalla = 0 },
                modifier = Modifier.padding(top = 16.dp)
            ) {
                Text("Regresar al menu")
            }
        }
    }
}

@Composable
fun PantallaPerfil() {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.makima),
                contentDescription = "Foto de perfil",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(150.dp)
                    .clip(CircleShape)
            )
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Gerson Aminadab",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Button(onClick = {}) {
                    Text(text = "Este es un boton")
                }
            }
        }
    }
}
