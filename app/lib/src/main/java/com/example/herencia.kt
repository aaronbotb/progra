package com.example.herencia

open class SerVivo(
    val nombreAnimal: String,
    val aniosVida: Int
) {

    open fun emitirSonido() {
        println("Sonido común.")
    }

    fun presentarse() {
        println("Me llamo $nombreAnimal y tengo $aniosVida anos de edad.")
    }
}

class Canino(nombreAnimal: String, aniosVida: Int)
    : SerVivo(nombreAnimal, aniosVida) {

    override fun emitirSonido() {
        println("Guau guau")
    }
}

class Felino(nombreAnimal: String, aniosVida: Int)
    : SerVivo(nombreAnimal, aniosVida) {

    override fun emitirSonido() {
        println("Miau miau")
    }
}

class vaca(nombreAnimal: String, aniosVida: Int)
    : SerVivo(nombreAnimal, aniosVida) {

    override fun emitirSonido() {
        println("Muuu")
    }
}

fun main() {

    val animales = listOf(
        Canino("bolt", 4),
        Felino("gorrito", 2),
        vaca("lola", 6)
    )

    for (animal in animales) {
        animal.presentarse()
        animal.emitirSonido()
        println("----------------------")
    }
}