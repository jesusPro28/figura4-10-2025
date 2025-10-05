package com.example.triangulo4a.Contratos

interface ContratoRombo {
    interface Vista {
        fun mostrarAreaRombo(resultado: String)
        fun mostrarPerimetroRombo(resultado: String)
        fun mostrarError(mensaje: String)
    }

    interface Presentador {
        fun calcularAreaRombo(diagonalMayor: Double?, diagonalMenor: Double?)
        fun calcularPerimetroRombo(lado: Double?)
        fun detach()
    }
}
