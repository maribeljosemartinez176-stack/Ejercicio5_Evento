package edu.itvo.ejercicio5

interface AsistenteRepository {
    fun save(asistente: Asistente)
    fun findByEmail(email: String): Asistente?
    fun findAll(): List<Asistente>
}