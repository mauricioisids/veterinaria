import java.time.LocalTime
import java.time.format.DateTimeFormatter

class Veterinario(nombre: String, turno: String) : Empleado(nombre, turno) {

    private var horaActual = LocalTime.of(14, 0)
    private val formatter = DateTimeFormatter.ofPattern("HH:mm")

    override fun realizarTarea() {
        val mascotas = generarMascotas()

        for (mascota in mascotas) {
            atenderMascota(mascota)
        }
    }

    private fun generarMascotas(): List<Mascota> {
        val nombres = listOf("Max", "Hachiko", "Chelsea", "Titan", "Rockye", "Marlo", "Gnar", "Jayce", "Clara", "Chochinta")
        val enfermedades = mapOf(
            "Parvovirus" to "Suero antiparvo",
            "Moquillo" to "Antibiótico + vitaminas",
            "Sarna" to "Ivermectina",
            "Gastritis" to "Omeprazol"
        )

        val mascotas = mutableListOf<Mascota>()
        for (nombre in nombres) {
            val enfermedad = enfermedades.keys.random()
            mascotas.add(Mascota(nombre, "Perro", enfermedad, enfermedades[enfermedad]!!))
        }
        return mascotas
    }

    private fun atenderMascota(mascota: Mascota) {
        println("[${horaActual.format(formatter)}] Veterinario atiende a ${mascota.nombre}")
        Thread.sleep(1200)
        horaActual = horaActual.plusMinutes((1..5).random().toLong())

        println("[${horaActual.format(formatter)}] Se medica a ${mascota.nombre} con ${mascota.medicamento}")
        Thread.sleep(400)
        horaActual = horaActual.plusMinutes((1..3).random().toLong())

        println("[${horaActual.format(formatter)}] Se da de alta a ${mascota.nombre}")
        Thread.sleep(1800)
        horaActual = horaActual.plusMinutes(30)
    }
}