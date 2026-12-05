package me.juangomez.statejetpackcompose

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.round
import me.juangomez.statejetpackcompose.ui.theme.StateJetPackComposeTheme
import org.w3c.dom.Text

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculadoraIVA(modifier: Modifier = Modifier) {

    Log.i("my-app","Creo CalculadoraIVA")
    var valorInput by rememberSaveable() {mutableStateOf("")}
    var porcentajeInput by rememberSaveable() {mutableStateOf("")}
    var redondear by rememberSaveable() { mutableStateOf(false) }

    var valor=valorInput.toDoubleOrNull() ?: 0.0
    var porcentaje=porcentajeInput.toDoubleOrNull() ?: 0.0

    var total =valor+(valor*porcentaje)/100
    if (redondear) {
        total = round(total)
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = "Etapa 3 · Calculadora IVA") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                ),
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top,
        ) {
            CampoNumerico(
                value = valorInput,
                onValueChange = {valorInput=it},
                label = "Valor del producto",
                prefijo = "$ ",
                isError = valorInput.isBlank(),
            )
            Spacer(modifier = Modifier.height(12.dp))
            CampoNumerico(
                value = porcentajeInput,
                onValueChange = {porcentajeInput=it},
                label = "Porcentaje de IVA",
                prefijo = "% ",
                isError = porcentajeInput.isBlank(),
                supportingText = {
                    Text(text = "Ponga algo")
                }
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "Redondear IVA")
                Switch(
                    checked = redondear,
                    onCheckedChange = {redondear=it},
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                ),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                ) {
                    Text(text = "Valor de producto: $$valor")
                    Text(text = "IVA: $ $porcentaje")
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Total a pagar: $ $total",
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
    }
}


@Composable
fun CampoNumerico(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    prefijo: String,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    supportingText: @Composable (() -> Unit)? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label) },
        prefix = { Text(text = prefijo) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = modifier.fillMaxWidth(),
        isError = isError,
        supportingText = supportingText
    )
}


@Preview(showBackground = true)
@Composable
fun CalculadoraIVAPreview() {
    StateJetPackComposeTheme() {
        CalculadoraIVA()
    }
}