package com.example.coberturaapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
// Eliminamos el import de NavController, ya no lo necesitamos
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun PantallaCalendario( // 🚨 ¡Renombrada para coincidir con MainActivity!
    onIrALista: () -> Unit,      // Callback para ir a la lista de turnos
    onAgregarTurno: () -> Unit   // Callback para ir a la pantalla de agregar
) {
    val calendar = Calendar.getInstance()
    val hoyDia = calendar.get(Calendar.DAY_OF_MONTH)
    val mes = calendar.get(Calendar.MONTH)
    val anio = calendar.get(Calendar.YEAR)

    // Usaremos esta fecha formateada para el título o la lógica interna si fuera necesario
    val nombreMes = SimpleDateFormat("MMMM", Locale("es", "ES")).format(calendar.time)
    val diasMes = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Calendario ${nombreMes.replaceFirstChar { it.uppercase() }} $anio",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        // **AÑADIR LOS BOTONES DE NAVEGACIÓN GLOBAL**
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            // Este botón usa el callback para ir a la lista
            Button(onClick = onIrALista) {
                Text("Ver Lista de Turnos")
            }
            // Este botón usa el callback para agregar
            Button(onClick = onAgregarTurno) {
                Text("Agregar Turno")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Aquí iría el LazyColumn o el listado de días (simplificado con un for-loop)
        // NOTA: Para un listado más largo, se recomienda usar LazyColumn
        for (dia in 1..diasMes) {
            val esHoy = dia == hoyDia

            // 🚨 ADVERTENCIA DE LÓGICA: El formato de fecha debe ser consistente.
            // Para la mayoría de los repositorios y bases de datos, 'YYYY-MM-DD' es el estándar.
            // Asegúrate de que tu Month es de dos dígitos si lo necesita (mes + 1)

            // Formateo del día y mes a dos dígitos:
            val diaStr = String.format("%02d", dia)
            // Kotlin usa meses 0-indexados, así que sumamos 1.
            val mesStr = String.format("%02d", mes + 1)

            val fechaFormateada = "$anio-$mesStr-$diaStr"

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .background(
                        color = if (esHoy) MaterialTheme.colorScheme.secondaryContainer
                        else MaterialTheme.colorScheme.surfaceVariant
                    )
                    .clickable {
                        // En la navegación de cambio de estado que estás usando,
                        // **no puedes pasar la fecha fácilmente a PantallaListaTurnos**
                        // por lo que este clickable deberá usar el callback onIrALista:

                        onIrALista() // Simplemente navega a la lista general

                        // Si quisieras que el click filtrara la lista, necesitarías
                        // pasar la fecha al estado de MainActivity (e.g., var fechaFiltro: String)
                    }
                    .padding(12.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = "Día $diaStr",
                    color = if (esHoy) MaterialTheme.colorScheme.onSecondaryContainer
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}