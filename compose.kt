
package garcia.victor.introduccion

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp

@Composable
fun ContadorCafes() {

    var contador by remember {
        mutableStateOf(0)
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Llevas $contador cafes",
            fontSize = 28.sp
        )

        Row(
            horizontalArrangement = Arrangement.Center
        ) {

            Button(
                onClick = {
                    contador--
                }
            ) {
                Text(text = "Restar")
            }

            Button(
                onClick = {
                    contador++
                }
            ) {
                Text(text = "Agregar cafe")
            }
        }
    }
}
