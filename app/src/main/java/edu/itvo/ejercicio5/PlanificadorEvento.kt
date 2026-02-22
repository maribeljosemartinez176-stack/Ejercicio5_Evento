package edu.itvo.ejercicio5

class PlanificadorEvento(private val actividadRepository: ActividadRepository) {
    private val actividadesPorEvento = mutableMapOf<Evento, MutableList<Actividad>>()

    fun agregarActividad(evento: Evento, actividad: Actividad) {
        val actividades = actividadesPorEvento.getOrPut(evento) { mutableListOf() }
        actividades.add(actividad)
        actividadRepository.save(actividad)
    }

    fun getActividades(evento: Evento): List<Actividad> =
        actividadesPorEvento[evento]?.toList() ?: emptyList()
}