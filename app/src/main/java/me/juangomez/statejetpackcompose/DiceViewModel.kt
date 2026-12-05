package me.juangomez.statejetpackcompose

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class DiceUiState(
    val numero: Int = 1,
    val lanzamientos: Int = 0,
)

class DiceViewModel : ViewModel() {
    init {
        Log.i("my-app", "DiceViewModel CREADO id = ${hashCode()}")
    }

    var uiState by mutableStateOf(DiceUiState())
        private set

    fun onLanzarDado() {
        val nuevoNumero = (1..6).random()
        uiState = uiState.copy(
            numero = nuevoNumero,
            lanzamientos = uiState.lanzamientos + 1,
        )
    }
}
