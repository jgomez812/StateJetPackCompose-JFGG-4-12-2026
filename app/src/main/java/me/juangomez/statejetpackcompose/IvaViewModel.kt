package me.juangomez.statejetpackcompose

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlin.math.round

data class IvaUiState(
    val valorInput: String = "",
    val porcentajeInput: String = "",
    val redondear: Boolean = false,
    val valor: Double = 0.0,
    val porcentaje: Double = 0.0,
    val total: Double = 0.0,
)

class IvaViewModel : ViewModel() {
    init {
        Log.i("my-app","IvaViewModel CREADO id = ${hashCode()}")
    }

    var uiState by mutableStateOf(IvaUiState())
        private set

    fun onValorChange(nuevo: String) {
        uiState = recalcularEstado(uiState.copy(valorInput = nuevo))
    }

    fun onPorcentajeChange(nuevo: String) {
        uiState = recalcularEstado(uiState.copy(porcentajeInput = nuevo))
    }

    fun onRedondearChange(nuevo: Boolean) {
        uiState = recalcularEstado(uiState.copy(redondear = nuevo))
    }

    private fun recalcularEstado(nuevoEstado: IvaUiState): IvaUiState {
        val valor = nuevoEstado.valorInput.toDoubleOrNull() ?: 0.0
        val porcentaje = nuevoEstado.porcentajeInput.toDoubleOrNull() ?: 0.0
        var total = valor + (valor * porcentaje) / 100
        if (nuevoEstado.redondear) {
            total = round(total)
        }
        return nuevoEstado.copy(
            valor = valor,
            porcentaje = porcentaje,
            total = total,
        )
    }
}