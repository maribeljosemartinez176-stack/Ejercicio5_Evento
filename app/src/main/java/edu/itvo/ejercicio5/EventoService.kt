package edu.itvo.ejercicio5

class EventoService(
    private val actividadRepository: ActividadRepository,
    private val asistenteRepository: AsistenteRepository,
    private val gestorAsistentes: GestorAsistentes
) {
    fun registrarAsistente(email: String, nombreActividad: String) {
        val asistente = asistenteRepository.findByEmail(email)
            ?: throw IllegalArgumentException("Asistente no encontrado")

        val actividad = actividadRepository.findByNombre(nombreActividad)
            ?: throw IllegalArgumentException("Actividad no encontrada")

        gestorAsistentes.agregarAsistente(asistente, actividad)
    }
}