package edu.itvo.ejercicio5

class ValidadorCupo {
    fun validarCupo(asistentes: List<Asistente>, actividad: Actividad) {
        if (asistentes.size >= actividad.cupoMaximo) {
            throw IllegalStateException("Cupo lleno para '${actividad.nombre}'")
        }
    }
}