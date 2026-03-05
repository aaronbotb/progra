package com.example.formas

interface Forma {
    fun obtenerArea(): Double
    fun obtenerPerimetro(): Double
}

class Cuadrado(val lado: Double) : Forma {

    override fun obtenerArea(): Double {
        return lado * lado
    }

    override fun obtenerPerimetro(): Double {
        return 4 * lado
    }
}

class Circunferencia(val radio: Double) : Forma {

    override fun obtenerArea(): Double {
        return Math.PI * radio * radio
    }

    override fun obtenerPerimetro(): Double {
        return 2 * Math.PI * radio
    }
}

fun main() {

    val forma1: Forma = Cuadrado(5.0)
    val forma2: Forma = Circunferencia(3.0)

    println("Cuadrado")
    println("area: %.2f".format(forma1.obtenerArea()))
    println("Prímetro: %.2f".format(forma1.obtenerPerimetro()))
    println("-------------------")

    println("Circunferencia")
    println("area: %.2f".format(forma2.obtenerArea()))
    println("Perímetro: %.2f".format(forma2.obtenerPerimetro()))
}