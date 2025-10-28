package com.example.coberturaapp.data.model

data class Turno(
    // Identificador único del turno.
    val id: Int,

    // Fecha del turno (ej: "2025-10-25"). Se usa String por simplicidad,
    // aunque un tipo 'LocalDate' de Java/Kotlin sería mejor para fechas reales.
    val fecha: String,

    // Tipo de turno (ej: "Mañana", "Tarde", "Noche").
    val tipo: String,

    // Nombre de la persona asignada. Puede ser nulo (null) si aún no hay responsable.
    var responsable: String? = null,

    // Estado actual del turno (DISPONIBLE, ANOTADO, FERIADO).
    // Por defecto, es DISPONIBLE.
    var estado: EstadoTurno = EstadoTurno.DISPONIBLE
)

enum class EstadoTurno {
    DISPONIBLE, // Listo para ser asignado.
    ANOTADO,    // Ya tiene un responsable asignado.
    FERIADO     // Turno en un día festivo (ej: no requiere asignación).
}