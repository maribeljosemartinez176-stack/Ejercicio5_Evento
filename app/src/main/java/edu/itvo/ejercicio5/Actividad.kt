package edu.itvo.ejercicio5
import java.time.LocalTime
data class Actividad(
    val nombre: String,
    val ponente: String,
    val horaInicio: LocalTime,
    val horaFin: LocalTime,
    val cupoMaximo: Int
)