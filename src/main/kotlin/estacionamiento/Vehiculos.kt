package org.example.estacionamiento

abstract class Vehiculo {
    abstract val color: String
}

interface AccionVehiculo {
    fun estacionar()
}

class Auto : Vehiculo(), AccionVehiculo {
    override val color: String = "rojo"
    override fun estacionar() {
        println("El auto se estaciona en un espacio estándar.")
    }
}

class Moto : Vehiculo(), AccionVehiculo {
    override val color: String = "negro"
    override fun estacionar() {
        println("La moto se estaciona en un espacio reducido.")
    }
}