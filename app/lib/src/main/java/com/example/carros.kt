package com.example.poliformismo

abstract class Transporte(
    val fabricante: String,
    val velocidadTope: Int
) {

    abstract fun categoria(): String

    fun imprimirDatos() {
        println("${categoria()} -> Marca: $fabricante | Velocidad maxima: $velocidadTope km/h")
    }
}

class Carro(fabricante: String, vel: Int) : Transporte(fabricante, vel) {
    override fun categoria(): String {
        return "Auto"
    }
}

class Motocicleta(fabricante: String, vel: Int) : Transporte(fabricante, vel) {
    override fun categoria(): String {
        return "Moto"
    }
}

class Camioneta(fabricante: String, vel: Int) : Transporte(fabricante, vel) {
    override fun categoria(): String {
        return "Camion"
    }
}

fun main() {

    val listaTransportes = listOf(
        Carro("Toyota", 180),
        Motocicleta("Honda", 220),
        Camioneta("Volvo", 120)
    )

    listaTransportes.forEach {
        it.imprimirDatos()
    }

}

