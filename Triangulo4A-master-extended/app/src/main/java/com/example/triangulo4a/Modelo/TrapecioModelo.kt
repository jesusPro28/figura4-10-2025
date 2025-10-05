package com.example.triangulo4a.Modelo

object TrapecioModelo {
    fun area(baseMayor: Double, baseMenor: Double, altura: Double): Double =
        ((baseMayor + baseMenor) / 2.0) * altura

    fun perimetro(baseMayor: Double, baseMenor: Double, lado1: Double, lado2: Double): Double =
        baseMayor + baseMenor + lado1 + lado2
}
