abstract class Empleado(val nombre: String, val turno: String) : Runnable {
    abstract fun realizarTarea()

    override fun run() {
        realizarTarea()
    }
}

