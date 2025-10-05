package com.example.triangulo4a.Presentador

import com.example.triangulo4a.Contratos.ContratoRectangulo
import com.example.triangulo4a.Modelo.RectanguloModelo

class RectanguloPresenter(private var vista: ContratoRectangulo.Vista?) : ContratoRectangulo.Presentador {

    override fun calcularAreaRectangulo(base: Double?, altura: Double?) {
        if (base == null || altura == null) {
            vista?.mostrarError("Valores inválidos")
            return
        }
        if (base <= 0 || altura <= 0) {
            vista?.mostrarError("Base y altura deben ser > 0")
            return
        }
        val res = RectanguloModelo.area(base, altura)
        vista?.mostrarAreaRectangulo(String.format("%.2f", res))
    }

    override fun calcularPerimetroRectangulo(base: Double?, altura: Double?) {
        if (base == null || altura == null) {
            vista?.mostrarError("Valores inválidos")
            return
        }
        if (base <= 0 || altura <= 0) {
            vista?.mostrarError("Base y altura deben ser > 0")
            return
        }
        val res = RectanguloModelo.perimetro(base, altura)
        vista?.mostrarPerimetroRectangulo(String.format("%.2f", res))
    }

    override fun detach() {
        vista = null
    }
}
