import kotlin.random.Random

class EmpleadoBanio(nombre: String, turno: String) : Empleado(nombre, turno) {

    private val nombresMascotas = listOf("Luna", "Max", "Milo", "Nina", "Rocky", "Kira", "Coco", "Simba")
    private val tipos = listOf("perro", "gato")
    private val acciones = listOf(
        "está enjabonando a",
        "está enjuagando a",
        "está secando a",
        "está cepillando a",
        "le está cortando las uñas a",
        "está revisando pulgas en"
    )

    override fun realizarTarea() {
        try {
            for (i in 1..5) {
                val mascota = nombresMascotas.random()
                val tipo = tipos.random()
                val accion = acciones.random()

                println("$nombre ($turno) $accion $mascota, un $tipo.")

                Thread.sleep(Random.nextLong(800, 1500))
            }
        } catch (e: InterruptedException) {
            println("El hilo de $nombre fue interrumpido.")
        }
    }
}

