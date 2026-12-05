package me.juangomez.statejetpackcompose

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import me.juangomez.statejetpackcompose.ui.theme.StateJetPackComposeTheme

// Composable principal de la pantalla.
// Se mantiene sin estado (stateless) porque por ahora solo define la estructura visual
// y recibe un Modifier opcional para que el padre pueda adaptar su tamaño o márgenes.
@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    // Column organiza sus elementos hijos uno debajo del otro en eje vertical.
    // Se centra horizontal y verticalmente ocupando el espacio completo de la pantalla
    var contador1=0
    var contador2 by rememberSaveable() { mutableStateOf(0) }
    // para que el texto y el botón queden bien ubicados en el centro.
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Muestra el texto fijo "Contador=1".
        // Por ahora es un valor estático porque todavía no se conecta a un estado dinámico.
        Text(text = "Contador=$contador2")

        // Agrega un espacio vertical de 16 dp entre el texto y el botón
        // para mejorar la legibilidad y evitar que los componentes queden pegados.
        Spacer(modifier = Modifier.height(16.dp))

        // Botón de Material 3 con acción vacía por el momento.
        // Se deja sin lógica en onClick porque aún no manejamos estado en esta pantalla.
        Button(onClick = {
            contador2++
            Log.i("Info","Click $contador2")
        }) {
            // Texto visible dentro del botón para indicar su futura acción.
            Text(text = "Incrementar")
        }
    }
}

// Vista previa de MainScreen para el editor de Android Studio.
// Permite visualizar el diseño sin necesidad de compilar y ejecutar en un dispositivo.
@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    // Aplica el tema de la app para que los colores y tipografía coincidan con la ejecución real.
    StateJetPackComposeTheme {
        MainScreen()
    }
}
