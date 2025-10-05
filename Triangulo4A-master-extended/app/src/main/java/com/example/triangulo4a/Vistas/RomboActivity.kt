package com.example.triangulo4a.Vistas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.triangulo4a.Contratos.ContratoRombo
import com.example.triangulo4a.Presentador.RomboPresenter
import com.example.triangulo4a.R

class RomboActivity : AppCompatActivity(), ContratoRombo.Vista {

    private lateinit var presenter: RomboPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rombo)
        supportActionBar?.title = "Rombo"

        presenter = RomboPresenter(this)

        val etD1 = findViewById<EditText>(R.id.etD1)
        val etD2 = findViewById<EditText>(R.id.etD2)
        val etLado = findViewById<EditText>(R.id.etLadoRombo)
        val btnArea = findViewById<Button>(R.id.btnAreaRombo)
        val btnPer = findViewById<Button>(R.id.btnPerRombo)

        btnArea.setOnClickListener {
            val d1 = etD1.text.toString().toDoubleOrNull()
            val d2 = etD2.text.toString().toDoubleOrNull()
            presenter.calcularAreaRombo(d1, d2)
        }
        btnPer.setOnClickListener {
            val lado = etLado.text.toString().toDoubleOrNull()
            presenter.calcularPerimetroRombo(lado)
        }
    }

    override fun mostrarAreaRombo(resultado: String) {
        findViewById<TextView>(R.id.tvResultadoRombo).text = "Área: $resultado"
    }

    override fun mostrarPerimetroRombo(resultado: String) {
        findViewById<TextView>(R.id.tvResultadoRombo).text = "Perímetro: $resultado"
    }

    override fun mostrarError(mensaje: String) {
        findViewById<TextView>(R.id.tvResultadoRombo).text = "Error: $mensaje"
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.detach()
    }
}
