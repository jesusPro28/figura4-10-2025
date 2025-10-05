package com.example.triangulo4a.Modelo

object RomboModelo {
    fun area(diagonalMayor: Double, diagonalMenor: Double): Double =
        (diagonalMayor * diagonalMenor) / 2.0

    fun perimetro(lado: Double): Double = 4 * lado
}
