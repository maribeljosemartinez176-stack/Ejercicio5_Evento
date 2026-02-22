package edu.itvo.ejercicio5

interface ActividadRepository {
    fun save(actividad: Actividad)
    fun findByNombre(nombre: String): Actividad?
    fun findAll(): List<Actividad>
}
