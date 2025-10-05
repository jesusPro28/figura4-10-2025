package com.example.triangulo4a.Vistas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.triangulo4a.Contratos.ContratoTrapecio
import com.example.triangulo4a.Presentador.TrapecioPresenter
import com.example.triangulo4a.R

class TrapecioActivity : AppCompatActivity(), ContratoTrapecio.Vista {

    private lateinit var presenter: TrapecioPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_trapecio)
        supportActionBar?.title = "Trapecio"

        presenter = TrapecioPresenter(this)

        val etBMayor = findViewById<EditText>(R.id.etBaseMayor)
        val etBMenor = findViewById<EditText>(R.id.etBaseMenor)
        val etAltura = findViewById<EditText>(R.id.etAlturaTrap)
        val etLado1 = findViewById<EditText>(R.id.etLado1)
        val etLado2 = findViewById<EditText>(R.id.etLado2)
        val btnArea = findViewById<Button>(R.id.btnAreaTrap)
        val btnPer = findViewById<Button>(R.id.btnPerTrap)

        btnArea.setOnClickListener {
            val B = etBMayor.text.toString().toDoubleOrNull()
            val b = etBMenor.text.toString().toDoubleOrNull()
            val h = etAltura.text.toString().toDoubleOrNull()
            presenter.calcularAreaTrapecio(B, b, h)
        }
        btnPer.setOnClickListener {
            val B = etBMayor.text.toString().toDoubleOrNull()
            val b = etBMenor.text.toString().toDoubleOrNull()
            val l1 = etLado1.text.toString().toDoubleOrNull()
            val l2 = etLado2.text.toString().toDoubleOrNull()
            presenter.calcularPerimetroTrapecio(B, b, l1, l2)
        }
    }

    override fun mostrarAreaTrapecio(resultado: String) {
        findViewById<TextView>(R.id.tvResultadoTrap).text = "Área: $resultado"
    }

    override fun mostrarPerimetroTrapecio(resultado: String) {
        findViewById<TextView>(R.id.tvResultadoTrap).text = "Perímetro: $resultado"
    }

    override fun mostrarError(mensaje: String) {
        findViewById<TextView>(R.id.tvResultadoTrap).text = "Error: $mensaje"
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.detach()
    }
}
