package edu.itvo.ejercicio5

import android.os.Build
import androidx.annotation.RequiresApi

class GestorAsistentes(
    private val validadorCupo: ValidadorCupo,
    private val validadorConflicto: ValidadorConflicto
) {
    private val registroActividades = mutableMapOf<Actividad, MutableList<Asistente>>()
    private val registroAsistentes = mutableMapOf<Asistente, MutableList<Actividad>>()

    @RequiresApi(Build.VERSION_CODES.O)
    fun agregarAsistente(asistente: Asistente, actividad: Actividad) {
        val asistentes = registroActividades.getOrPut(actividad) { mutableListOf() }
        val actividades = registroAsistentes.getOrPut(asistente) { mutableListOf() }

        // Validaciones  y reglas de negocio
        validadorCupo.validarCupo(asistentes, actividad)
        if (actividades.any { validadorConflicto.hayConflicto(it, actividad) }) {
            throw IllegalStateException("Conflicto de horario para '${asistente.nombre}'")
        }

        asistentes.add(asistente)
        actividades.add(actividad)
    }

    fun getAsistentesDe(actividad: Actividad): List<Asistente> =
        registroActividades[actividad]?.toList() ?: emptyList()

    fun getActividadesDe(asistente: Asistente): List<Actividad> =
        registroAsistentes[asistente]?.toList() ?: emptyList()
}