package com.example.coberturaapp.data.repository

import androidx.compose.runtime.mutableStateListOf
import com.example.coberturaapp.data.model.Turno
import com.example.coberturaapp.data.model.EstadoTurno

class TurnoRepository {
    // 🔹 Lista observable de turnos para Compose
    private val _turnos = mutableStateListOf<Turno>()
    val turnos: List<Turno> get() = _turnos  // Exposición inmutable

    // Contador para IDs únicos
    private var contador = 1

    /** Agrega un nuevo turno y lo devuelve */
    fun agregarTurno(fecha: String, tipo: String): Turno {
        val turno = Turno(contador++, fecha, tipo, null, EstadoTurno.DISPONIBLE)
        _turnos.add(turno)
        return turno
    }

    /** Elimina un turno */
    fun eliminarTurno(turno: Turno) {
        _turnos.remove(turno)
    }

    /** Asigna un responsable a un turno existente */
    fun asignarResponsable(turnoId: Int, responsable: String) {
        _turnos.find { it.id == turnoId }?.apply {
            this.responsable = responsable
            this.estado = EstadoTurno.ANOTADO
        }
    }

    /** Reemplaza un turno: elimina el original y crea uno nuevo con el nuevo responsable */
    fun reemplazarTurno(turnoId: Int, nuevoResponsable: String): Turno? {
        val turnoExistente = _turnos.find { it.id == turnoId } ?: return null

        val nuevoTurno = Turno(
            id = contador++,
            fecha = turnoExistente.fecha,
            tipo = turnoExistente.tipo,
            responsable = nuevoResponsable,
            estado = EstadoTurno.ANOTADO
        )

        _turnos.remove(turnoExistente)
        _turnos.add(nuevoTurno)

        return nuevoTurno
    }

    /** Devuelve todos los turnos */
    fun obtenerTurnos(): List<Turno> = _turnos
}
