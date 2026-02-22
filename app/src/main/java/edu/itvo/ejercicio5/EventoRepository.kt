package edu.itvo.ejercicio5

interface EventoRepository {
    fun save(evento: Evento)
    fun findByNombre(nombre: String): Evento?
}