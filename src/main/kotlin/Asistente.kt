import java.time.LocalTime
import java.time.format.DateTimeFormatter

class Asistente(nombre: String, turno: String) : Empleado(nombre, turno) {

    private val nombresMascotas = listOf("Max", "Hachiko", "Chelsea", "Titan", "Rockye", "Marlo", "Gnar", "Jayce", "Clara", "Chochinta")
    private var horaActual = LocalTime.of(14, 0)
    private val formatter = DateTimeFormatter.ofPattern("HH:mm")

    override fun realizarTarea() {
        for (i in 1..5) {
            val mascota = nombresMascotas.random()
            println("[${horaActual.format(formatter)}] Asistente $nombre recibe a $mascota")
            Thread.sleep(1000)
            horaActual = horaActual.plusMinutes((5..15).random().toLong())
        }
    }
}