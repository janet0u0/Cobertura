package com.example.coberturaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.coberturaapp.data.model.Turno
import com.example.coberturaapp.data.repository.TurnoRepository
import com.example.coberturaapp.ui.screens.PantallaAgregarTurno
import com.example.coberturaapp.ui.screens.PantallaAsignar
import com.example.coberturaapp.ui.screens.PantallaListaTurnos
import com.example.coberturaapp.ui.theme.CoberturaAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TurnosApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TurnosApp() {
    val repo = remember { TurnoRepository() }
    var pantalla by remember { mutableStateOf("principal") }
    var turnoSeleccionado by remember { mutableStateOf<Turno?>(null) }

    CoberturaAppTheme {
        Scaffold(
            topBar = { TopAppBar(title = { Text("Gestión de Turnos") }) }
        ) { innerPadding ->
            Column(modifier = Modifier.padding(innerPadding)) {
                when (pantalla) {
                    "principal" -> PantallaPrincipal(
                        onIrALista = { pantalla = "lista" },
                        onAgregarTurno = { pantalla = "agregar" }
                    )
                    "lista" -> PantallaListaTurnos(
                        repo = repo,
                        onVolver = { pantalla = "principal" },
                        onAsignarResponsable = { turno ->
                            turnoSeleccionado = turno
                            pantalla = "asignar"
                        }
                    )
                    "agregar" -> PantallaAgregarTurno(
                        repo = repo,
                        onVolver = { pantalla = "principal" }
                    )
                    "asignar" -> PantallaAsignar(
                        repo = repo,
                        turno = turnoSeleccionado,
                        onVolver = { pantalla = "lista" }
                    )
                }
            }
        }
    }
}

@Composable
fun PantallaPrincipal(
    onIrALista: () -> Unit,
    onAgregarTurno: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("📅 Calendario de Turnos", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onIrALista, modifier = Modifier.fillMaxWidth()) {
            Text("Ver Lista de Turnos")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onAgregarTurno, modifier = Modifier.fillMaxWidth()) {
            Text("Agregar Turno")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TurnosAppPreview() {
    TurnosApp()
}
