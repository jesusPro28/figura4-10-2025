package com.example.triangulo4a.Contratos

interface ContratoTrapecio {
    interface Vista {
        fun mostrarAreaTrapecio(resultado: String)
        fun mostrarPerimetroTrapecio(resultado: String)
        fun mostrarError(mensaje: String)
    }

    interface Presentador {
        fun calcularAreaTrapecio(baseMayor: Double?, baseMenor: Double?, altura: Double?)
        fun calcularPerimetroTrapecio(baseMayor: Double?, baseMenor: Double?, lado1: Double?, lado2: Double?)
        fun detach()
    }
}
