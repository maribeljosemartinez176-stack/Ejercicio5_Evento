package edu.itvo.ejercicio5

class InMemoryAsistenteRepository : AsistenteRepository {
    private val asistentes = mutableListOf<Asistente>()

    override fun save(asistente: Asistente) {
        asistentes.removeIf { it.email == asistente.email }
        asistentes.add(asistente)
    }

    override fun findByEmail(email: String): Asistente? =
        asistentes.find { it.email == email }

    override fun findAll(): List<Asistente> = asistentes.toList()
}