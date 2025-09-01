package org.example.estacionamiento

fun construirParqueos() {
    val p1 = Parqueo()
    p1.mostrarInfo()

    val p2 = Parqueo(ancho = 250)
    p2.mostrarInfo()

    val p3 = Parqueo(alto = 300, largo = 600)
    p3.mostrarInfo()

    val circular = ParqueoCircular(diametro = 300, alto = 400)
    circular.mostrarInfo()
}

fun probarVehiculos() {
    val auto = Auto()
    val moto = Moto()

    println("Auto color: ${auto.color}")
    auto.estacionar()

    println("Moto color: ${moto.color}")
    moto.estacionar()
}

fun main() {
    construirParqueos()
    probarVehiculos()
}
