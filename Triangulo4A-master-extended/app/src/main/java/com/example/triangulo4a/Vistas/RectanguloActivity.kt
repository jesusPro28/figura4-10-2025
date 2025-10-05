package com.example.triangulo4a.Vistas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.triangulo4a.Contratos.ContratoRectangulo
import com.example.triangulo4a.Presentador.RectanguloPresenter
import com.example.triangulo4a.R

class RectanguloActivity : AppCompatActivity(), ContratoRectangulo.Vista {

    private lateinit var presenter: RectanguloPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rectangulo)
        supportActionBar?.title = "Rectángulo"

        presenter = RectanguloPresenter(this)

        val etBase = findViewById<EditText>(R.id.etBaseRect)
        val etAltura = findViewById<EditText>(R.id.etAlturaRect)
        val btnArea = findViewById<Button>(R.id.btnAreaRect)
        val btnPerimetro = findViewById<Button>(R.id.btnPerimetroRect)

        btnArea.setOnClickListener {
            val b = etBase.text.toString().toDoubleOrNull()
            val h = etAltura.text.toString().toDoubleOrNull()
            presenter.calcularAreaRectangulo(b, h)
        }
        btnPerimetro.setOnClickListener {
            val b = etBase.text.toString().toDoubleOrNull()
            val h = etAltura.text.toString().toDoubleOrNull()
            presenter.calcularPerimetroRectangulo(b, h)
        }
    }

    override fun mostrarAreaRectangulo(resultado: String) {
        findViewById<TextView>(R.id.tvResultadoRect).text = "Área: $resultado"
    }

    override fun mostrarPerimetroRectangulo(resultado: String) {
        findViewById<TextView>(R.id.tvResultadoRect).text = "Perímetro: $resultado"
    }

    override fun mostrarError(mensaje: String) {
        findViewById<TextView>(R.id.tvResultadoRect).text = "Error: $mensaje"
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.detach()
    }
}
