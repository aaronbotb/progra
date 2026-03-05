package com.example.mypoot2

class CuentaBancaria(private val titular: String) {

    private var saldo = 0   // ahora es Int automáticamente

    fun mostrarSaldo() {
        println("stado de la Cuenta")
        println("Cliente: $titular")
        println("Saldo actual: $saldo pesos\n")
    }

    fun depositar(monto: Int) {
        saldo += monto
    }

    fun retirar(monto: Int): Boolean {
        return if (saldo >= monto) {
            saldo -= monto
            true
        } else {
            false
        }
    }
}

fun main() {

    val miCuenta = CuentaBancaria("Aaron Medrano")

    miCuenta.depositar(1000)
    println("Se realizó un depósito de 1000 pesos.")

    val retiro1 = miCuenta.retirar(400)
    println(if (retiro1) "Retiro de 400 pesos exitoso." else "No se pudo retirar 400 pesos.")

    val retiro2 = miCuenta.retirar(800)
    println(if (retiro2) "Retiro de 800 pesos exitoso." else "No se pudo retirar 800 pesos.")

    miCuenta.mostrarSaldo()
}