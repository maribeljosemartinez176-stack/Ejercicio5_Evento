package edu.itvo.ejercicio5

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import java.time.LocalDate
import java.time.LocalTime

class SistemaEventosTest {

    private lateinit var actividad1: Actividad
    private lateinit var actividad2: Actividad
    private lateinit var asistente: Asistente
    private lateinit var asistente2: Asistente
    private lateinit var asistente3: Asistente
    private lateinit var validadorConflicto: ValidadorConflicto
    private lateinit var validadorCupo: ValidadorCupo
    private lateinit var gestorAsistentes: GestorAsistentes
    private lateinit var repoActividades: InMemoryActividadRepository
    private lateinit var repoAsistentes: InMemoryAsistenteRepository
    private lateinit var eventoService: EventoService

    @Before
    fun setup() {
        // Validadores y gestor
        validadorConflicto = ValidadorConflicto()
        validadorCupo = ValidadorCupo()
        gestorAsistentes = GestorAsistentes(validadorCupo, validadorConflicto)

        // Repositorios
        repoActividades = InMemoryActividadRepository()
        repoAsistentes = InMemoryAsistenteRepository()

        // Servicio
        eventoService = EventoService(repoActividades, repoAsistentes, gestorAsistentes)

        // Actividades
        actividad1 = Actividad("Kotlin Básico", "Juan", LocalTime.of(10,0), LocalTime.of(12,0), 2)
        actividad2 = Actividad("Android Avanzado", "Ana", LocalTime.of(11,0), LocalTime.of(13,0), 2)

        repoActividades.save(actividad1)
        repoActividades.save(actividad2)

        // Asistentes
        asistente = Asistente("Pedro", "pedro@mail.com")
        asistente2 = Asistente("Ana", "ana@mail.com")
        asistente3 = Asistente("Luis", "luis@mail.com")

        repoAsistentes.save(asistente)
        repoAsistentes.save(asistente2)
        repoAsistentes.save(asistente3)
    }

    @Test
    fun testRegistroAsistenteSinConflicto() {
        eventoService.registrarAsistente(asistente.email, actividad1.nombre)

        assertTrue(gestorAsistentes.getAsistentesDe(actividad1).contains(asistente))
        assertTrue(gestorAsistentes.getActividadesDe(asistente).contains(actividad1))
    }

    @Test(expected = IllegalStateException::class)
    fun testRegistroAsistenteConConflicto() {
        eventoService.registrarAsistente(asistente.email, actividad1.nombre)
        // Intentamos registrar la segunda actividad con solapamiento de horarios
        eventoService.registrarAsistente(asistente.email, actividad2.nombre)
    }

    @Test
    fun testValidarCupoMaximo() {
        // Registramos 2 asistentes (cupo max 2)
        eventoService.registrarAsistente(asistente.email, actividad1.nombre)
        eventoService.registrarAsistente(asistente2.email, actividad1.nombre)

        // Intentar registrar un tercer asistente debe lanzar excepción
        try {
            eventoService.registrarAsistente(asistente3.email, actividad1.nombre)
            fail("Debería lanzar IllegalStateException por cupo lleno")
        } catch (e: IllegalStateException) {
            assertEquals("Cupo lleno para 'Kotlin Básico'", e.message)
        }
    }

    @Test
    fun testCronogramaPorAsistente() {
        eventoService.registrarAsistente(asistente.email, actividad1.nombre)
        val actividades = gestorAsistentes.getActividadesDe(asistente)
        assertEquals(1, actividades.size)
        assertEquals("Kotlin Básico", actividades[0].nombre)
    }

    @Test
    fun testCronogramaPorActividad() {
        eventoService.registrarAsistente(asistente.email, actividad1.nombre)
        val asistentes = gestorAsistentes.getAsistentesDe(actividad1)
        assertEquals(1, asistentes.size)
        assertEquals("Pedro", asistentes[0].nombre)
    }
}