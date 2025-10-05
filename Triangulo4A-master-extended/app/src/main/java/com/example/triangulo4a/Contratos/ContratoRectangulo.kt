package com.example.triangulo4a.Contratos

interface ContratoRectangulo {
    interface Vista {
        fun mostrarAreaRectangulo(resultado: String)
        fun mostrarPerimetroRectangulo(resultado: String)
        fun mostrarError(mensaje: String)
    }

    interface Presentador {
        fun calcularAreaRectangulo(base: Double?, altura: Double?)
        fun calcularPerimetroRectangulo(base: Double?, altura: Double?)
        fun detach()
    }
}
