fun main() {

    println("--- VETERINARIA 'PATITAS FELICES' ABRE ÁREA DE BAÑO (9:00 a.m. - 3:00 p.m.) ---\n")

    val emp1 = EmpleadoBanio("María", "Turno 1")
    val emp2 = EmpleadoBanio("José", "Turno 1")

    val emp3 = EmpleadoBanio("Lucía", "Turno 2")
    val emp4 = EmpleadoBanio("Pedro", "Turno 2")

    val hilo1 = Thread(emp1)
    val hilo2 = Thread(emp2)
    val hilo3 = Thread(emp3)
    val hilo4 = Thread(emp4)

    println("== Inicia turno 1 (9am - 12pm) ==")
    hilo1.start()
    hilo2.start()

    hilo1.join()
    hilo2.join()

    println("\n== Inicia turno 2 (12pm - 3pm) ==")
    hilo3.start()
    hilo4.start()

    hilo3.join()
    hilo4.join()

    println("\n--- ÁREA DE BAÑO CIERRA (3:00 p.m.). TURNO FINALIZADO. ---")

    println("\n--- ABRE ÁREA DE VETERINARIA (2:00 p.m. - 7:00 p.m.) ---\n")

    val veterinario = Veterinario("Dr. García", "Turno Tarde")
    val asistente = Asistente("Ana", "Turno Tarde")

    val hiloVet = Thread(veterinario)
    val hiloAsis = Thread(asistente)

    hiloVet.start()
    hiloAsis.start()

    hiloVet.join()
    hiloAsis.join()

    println("\n--- ÁREA DE VETERINARIA CIERRA (7:00 p.m.). ---")
}