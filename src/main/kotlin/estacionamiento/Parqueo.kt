package org.example.estacionamiento

open class Parqueo(
    open var ancho: Int = 200,
    open var largo: Int = 500,
    open var alto: Int = 250
) {
    init {
        println("Parqueo creado")
    }

    open var capacidad: Int
        get() = (ancho * largo * alto) / 100000
        set(valor) {
            alto = (valor * 100000) / (ancho * largo)
        }

    open val forma = "rectangular"

    open var disponible: Double = 0.0
        get() = capacidad * 0.9

    fun mostrarInfo() {
        println("Forma: $forma")
        println("Dimensiones: ${ancho}cm x ${largo}cm x ${alto}cm")
        println("Capacidad: $capacidad vehiculos, disponibles: $disponible")
    }
}

class ParqueoCircular(
    override var alto: Int,
    var diametro: Int
) : Parqueo(ancho = diametro, largo = diametro, alto = alto) {
    override var capacidad: Int
        get() = ((ancho / 2.0) * (largo / 2.0) * alto / 100000.0 * Math.PI).toInt()
        set(valor) {
            alto = (((valor * 100000.0) / Math.PI) / ((ancho / 2.0) * (largo / 2.0))).toInt()
        }

    override var disponible: Double = 0.0
        get() = capacidad * 0.8

    override val forma = "circular"
}