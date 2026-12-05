package me.juangomez.statejetpackcompose

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun DiceScreen(modifier: Modifier = Modifier, myViewModel: DiceViewModel = viewModel()) {
    Log.i("my-app", "Creo DiceScreen")

    val estado = myViewModel.uiState

    val caras = listOf(
        R.drawable.dice_1,
        R.drawable.dice_2,
        R.drawable.dice_3,
        R.drawable.dice_4,
        R.drawable.dice_5,
        R.drawable.dice_6,
    )

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text = "Lanzamientos: ${estado.lanzamientos}")

        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(id = caras[estado.numero - 1]),
            contentDescription = "Dado con valor ${estado.numero}",
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { myViewModel.onLanzarDado() }) {
            Text(text = "Lanza el dado!!!!")
        }
    }
}
