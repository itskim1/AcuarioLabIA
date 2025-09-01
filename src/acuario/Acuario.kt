package acuario

open class Acuario(open var largo: Int = 25, open var ancho: Int = 25, open var alto: Int = 40) {
    open val volumen: Int
        get() = largo * ancho * alto / 1000  // Volumen en litros

    open var agua: Double = volumen * 0.9 // 90% lleno
}
