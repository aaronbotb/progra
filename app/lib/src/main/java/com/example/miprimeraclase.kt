package com.example.clase

class Ciudadano(
    val nombreCompleto: String,
    val anios: Int,
    val lugarOrigen: String
) {

    fun mostrarSaludo() {
        println("Que tal, soy $nombreCompleto y tengo $anios anos")
    }

    fun verificarMayorEdad(): Boolean {
        return anios >= 18
    }
}

fun main() {

    val c1 = Ciudadano("pepito", 22, "Monterrey")
    val c2 = Ciudadano("roberta", 16, "mexicali")
    val c3 = Ciudadano("arnulfo", 45, "cdmx")

    val listaPersonas = listOf(c1, c2, c3)

    for (persona in listaPersonas) {
        persona.mostrarSaludo()
        println("Es mayor de edad? ${persona.verificarMayorEdad()}")
        println()
    }
}

