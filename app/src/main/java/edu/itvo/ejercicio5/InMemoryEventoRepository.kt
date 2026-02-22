package edu.itvo.ejercicio5

class InMemoryEventoRepository : EventoRepository {
    private var evento: Evento? = null

    override fun save(evento: Evento) {
        this.evento = evento
    }

    override fun findByNombre(nombre: String): Evento? =
        evento?.takeIf { it.nombre == nombre }
}