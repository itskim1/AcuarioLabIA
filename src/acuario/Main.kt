package acuario

fun crearPeces() {
    val tiburon = Tiburon()
    val pezPayaso = PezPayaso()

    println("Color del Tiburón: ${tiburon.color}")
    println("Color del Pez Payaso: ${pezPayaso.color}")
}

fun main() {
    val acuario = Acuario()
    println("RECTANGULO")
    println("Ancho: ${acuario.ancho} cm de largo: ${acuario.largo} cm Alto: ${acuario.alto} cm")
    println("Volumen: ${acuario.volumen} l agua: ${acuario.agua} l (90% lleno)")

    crearPeces()
}
