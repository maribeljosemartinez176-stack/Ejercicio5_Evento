package edu.itvo.ejercicio5

class InMemoryActividadRepository : ActividadRepository {
    private val actividades = mutableListOf<Actividad>()

    override fun save(actividad: Actividad) {
        actividades.removeIf { it.nombre == actividad.nombre }
        actividades.add(actividad)
    }

    override fun findByNombre(nombre: String): Actividad? =
        actividades.find { it.nombre == nombre }

    override fun findAll(): List<Actividad> = actividades.toList()
}
