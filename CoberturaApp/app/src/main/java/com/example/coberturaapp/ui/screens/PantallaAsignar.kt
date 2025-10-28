package com.example.coberturaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// Eliminamos NavController y lo reemplazamos por onVolver
import com.example.coberturaapp.data.model.Turno // Necesitamos importar el modelo
import com.example.coberturaapp.data.repository.TurnoRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaAsignar(
    repo: TurnoRepository,
    turno: Turno?, // ¡Recibimos el objeto Turno completo (puede ser nulo)!
    onVolver: () -> Unit // Usamos el callback de vuelta
) {
    // Si el turno es nulo, no debería pasar, pero manejamos el caso por seguridad
    if (turno == null) {
        Text("Error: No se encontró el turno.", Modifier.padding(16.dp))
        return
    }

    // Estado para el nombre del responsable
    var responsable by remember { mutableStateOf(turno.responsable ?: "") }

    // Usamos el estado del scaffold para mostrar un mensaje si la asignación es exitosa (opcional)
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("📝 Asignar Responsable", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))

        // Mostrar detalles del turno
        Text("Turno para la fecha: ${turno.fecha} (${turno.tipo})", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(16.dp))

        // Campo de texto para el responsable
        OutlinedTextField(
            value = responsable,
            onValueChange = { responsable = it },
            label = { Text("Nombre del responsable") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))

        // Botón Guardar
        Button(
            onClick = {
                if (responsable.isNotBlank()) {
                    // Llamamos a la función del repositorio usando el ID del turno
                    repo.asignarResponsable(turno.id, responsable)

                    // Volver a la pantalla anterior
                    onVolver()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = responsable.isNotBlank() // Habilita solo si hay un nombre
        ) {
            Text("✅ Guardar Asignación")
        }
    }
}