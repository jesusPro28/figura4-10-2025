package com.example.triangulo4a.Presentador

import com.example.triangulo4a.Contratos.ContratoTrapecio
import com.example.triangulo4a.Modelo.TrapecioModelo

class TrapecioPresenter(private var vista: ContratoTrapecio.Vista?) : ContratoTrapecio.Presentador {

    override fun calcularAreaTrapecio(baseMayor: Double?, baseMenor: Double?, altura: Double?) {
        if (baseMayor == null || baseMenor == null || altura == null) {
            vista?.mostrarError("Valores inválidos")
            return
        }
        if (baseMayor <= 0 || baseMenor <= 0 || altura <= 0) {
            vista?.mostrarError("Todos los valores deben ser > 0")
            return
        }
        val res = TrapecioModelo.area(baseMayor, baseMenor, altura)
        vista?.mostrarAreaTrapecio(String.format("%.2f", res))
    }

    override fun calcularPerimetroTrapecio(baseMayor: Double?, baseMenor: Double?, lado1: Double?, lado2: Double?) {
        if (baseMayor == null || baseMenor == null || lado1 == null || lado2 == null) {
            vista?.mostrarError("Valores inválidos")
            return
        }
        if (baseMayor <= 0 || baseMenor <= 0 || lado1 <= 0 || lado2 <= 0) {
            vista?.mostrarError("Todos los valores deben ser > 0")
            return
        }
        val res = TrapecioModelo.perimetro(baseMayor, baseMenor, lado1, lado2)
        vista?.mostrarPerimetroTrapecio(String.format("%.2f", res))
    }

    override fun detach() {
        vista = null
    }
}
