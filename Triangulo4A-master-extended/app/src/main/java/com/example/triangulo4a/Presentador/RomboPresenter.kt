package com.example.triangulo4a.Presentador

import com.example.triangulo4a.Contratos.ContratoRombo
import com.example.triangulo4a.Modelo.RomboModelo

class RomboPresenter(private var vista: ContratoRombo.Vista?) : ContratoRombo.Presentador {

    override fun calcularAreaRombo(diagonalMayor: Double?, diagonalMenor: Double?) {
        if (diagonalMayor == null || diagonalMenor == null) {
            vista?.mostrarError("Valores inválidos")
            return
        }
        if (diagonalMayor <= 0 || diagonalMenor <= 0) {
            vista?.mostrarError("Diagonales deben ser > 0")
            return
        }
        val res = RomboModelo.area(diagonalMayor, diagonalMenor)
        vista?.mostrarAreaRombo(String.format("%.2f", res))
    }

    override fun calcularPerimetroRombo(lado: Double?) {
        if (lado == null) {
            vista?.mostrarError("Valor inválido")
            return
        }
        if (lado <= 0) {
            vista?.mostrarError("Lado debe ser > 0")
            return
        }
        val res = RomboModelo.perimetro(lado)
        vista?.mostrarPerimetroRombo(String.format("%.2f", res))
    }

    override fun detach() {
        vista = null
    }
}
