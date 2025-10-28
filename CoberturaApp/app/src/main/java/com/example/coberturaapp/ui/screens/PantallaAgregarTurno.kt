package com.example.coberturaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.coberturaapp.data.repository.TurnoRepository
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaAgregarTurno(
    repo: TurnoRepository,
    onVolver: () -> Unit
) {
    // Inicializamos con la fecha de hoy
    val today = Calendar.getInstance()
    val year = today.get(Calendar.YEAR)
    val month = today.get(Calendar.MONTH) + 1 // Mes +1 porque Calendar es 0-index
    val day = today.get(Calendar.DAY_OF_MONTH)
    val fechaHoy = String.format("%04d-%02d-%02d", year, month, day)

    // Estado para fecha y tipo
    var fechaTexto by remember { mutableStateOf(fechaHoy) }
    var tipoSeleccionado by remember { mutableStateOf("") }

    val tipos = listOf("Mañana", "Tarde", "Noche")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("➕ Agregar Nuevo Turno", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(24.dp))

        // Campo de fecha editable
        OutlinedTextField(
            value = fechaTexto,
            onValueChange = { fechaTexto = it },
            label = { Text("Fecha (YYYY-MM-DD)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))
        Text("Seleccionar Tipo:", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            tipos.forEach { tipo ->
                Button(
                    onClick = { tipoSeleccionado = tipo },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (tipo == tipoSeleccionado) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = if (tipo == tipoSeleccionado) MaterialTheme.colorScheme.onPrimary
                        else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                ) {
                    Text(tipo)
                }
            }
        }

        Spacer(Modifier.height(32.dp))

        Button(
            onClick = {
                if (fechaTexto.isNotEmpty() && tipoSeleccionado.isNotEmpty()) {
                    repo.agregarTurno(fechaTexto, tipoSeleccionado)
                    onVolver()
                }
            },
            modifier = Modifier.align(Alignment.End),
            enabled = fechaTexto.isNotEmpty() && tipoSeleccionado.isNotEmpty()
        ) {
            Text("✅ Guardar Turno")
        }
    }
}
