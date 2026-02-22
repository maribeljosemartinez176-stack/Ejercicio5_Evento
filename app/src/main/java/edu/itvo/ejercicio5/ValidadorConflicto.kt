package edu.itvo.ejercicio5
import android.os.Build
import androidx.annotation.RequiresApi
import org.threeten.bp.LocalTime

class ValidadorConflicto {
    @RequiresApi(Build.VERSION_CODES.O)
    fun hayConflicto(a1: Actividad, a2: Actividad): Boolean =
        a1.horaInicio.isBefore(a2.horaFin) && a1.horaFin.isAfter(a2.horaInicio)
}