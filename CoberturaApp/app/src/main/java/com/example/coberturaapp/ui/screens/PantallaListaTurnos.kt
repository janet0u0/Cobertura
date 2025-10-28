package com.example.coberturaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.coberturaapp.data.model.Turno
import com.example.coberturaapp.data.model.EstadoTurno
import com.example.coberturaapp.data.repository.TurnoRepository

@Composable
fun PantallaListaTurnos(
    repo: TurnoRepository,
    onVolver: () -> Unit,
    onAsignarResponsable: (Turno) -> Unit
) {
    // 🔹 Usamos la lista observable del repository
    val turnosState: SnapshotStateList<Turno> = remember { repo.turnos as SnapshotStateList<Turno> }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "📋 Lista de Turnos",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(16.dp))

        // Botón Volver
        Button(onClick = onVolver, modifier = Modifier.align(Alignment.Start)) {
            Text("⬅️ Volver")
        }

        Spacer(Modifier.height(16.dp))

        if (turnosState.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No hay turnos disponibles.", style = MaterialTheme.typography.bodyLarge)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(turnosState, key = { it.id }) { turno ->
                    TurnoCard(
                        turno = turno,
                        onEliminar = {
                            repo.eliminarTurno(turno) // Esto también actualiza turnosState
                        },
                        onAsignar = { onAsignarResponsable(turno) }
                    )
                }
            }
        }
    }
}

@Composable
fun TurnoCard(turno: Turno, onEliminar: () -> Unit, onAsignar: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = when (turno.estado) {
                EstadoTurno.DISPONIBLE -> Color(0xFFC8E6C9)
                EstadoTurno.ANOTADO -> Color(0xFFFFF59D)
                EstadoTurno.FERIADO -> Color(0xFFFFCDD2)
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "📅 ${turno.fecha} — ${turno.tipo}",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Responsable: ${turno.responsable ?: "DISPONIBLE"}",
                color = if (turno.responsable == null)
                    MaterialTheme.colorScheme.error
                else
                    MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(Modifier.height(8.dp))
            HorizontalDivider() // Reemplazamos Divider() por HorizontalDivider()
            Spacer(Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onEliminar) { Text("🗑️ Eliminar") }
                Spacer(Modifier.width(8.dp))
                TextButton(onClick = onAsignar) { Text("✍️ Asignar") }
            }
        }
    }
}
