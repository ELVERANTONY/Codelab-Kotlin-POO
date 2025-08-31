package codelab

import kotlin.random.Random

// Clase del codelab: representa un dado
class Dado(val numCaras: Int) {
    fun lanzar(): Int {
        return Random.nextInt(1, numCaras + 1)
    }
}

// Demostración básica
fun demoDado() {
    val dado = Dado(6)
    println("Tirando el dado de ${dado.numCaras} caras: ${dado.lanzar()}")
}

// Desafío del codelab: simulación de tiradas múltiples
fun demoDadoSimulacion() {
    val dado = Dado(6)
    val resultados = mutableMapOf<Int, Int>()

    repeat(100) {
        val tirada = dado.lanzar()
        resultados[tirada] = resultados.getOrDefault(tirada, 0) + 1
    }

    println("Simulación de 100 tiradas (cara: frecuencia):")
    for (cara in 1..dado.numCaras) {
        println("  Cara $cara: ${resultados.getOrDefault(cara, 0)} veces")
    }
}
