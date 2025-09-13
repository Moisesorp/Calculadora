package com.example.formulario

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import net.objecthunter.exp4j.ExpressionBuilder

class MainActivity : AppCompatActivity() {

    private lateinit var tvOperacion: TextView
    private lateinit var tvResultado: TextView
    private var puedeAgregarOperador = false
    private var puedeAgregarPunto = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvOperacion = findViewById(R.id.tvOperacion)
        tvResultado = findViewById(R.id.tvResultado)

        val botones = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        for (id in botones) {
            findViewById<Button>(id).setOnClickListener {
                agregarNumero((it as Button).text.toString())
            }
        }

        findViewById<Button>(R.id.btnMas).setOnClickListener { agregarOperador("+") }
        findViewById<Button>(R.id.btnMenos).setOnClickListener { agregarOperador("-") }
        findViewById<Button>(R.id.btnMultiplicar).setOnClickListener { agregarOperador("*") }
        findViewById<Button>(R.id.btnDivision).setOnClickListener { agregarOperador("/") }
        findViewById<Button>(R.id.btnPunto).setOnClickListener { agregarPunto() }
        findViewById<Button>(R.id.btnAC).setOnClickListener { limpiar() }
        findViewById<Button>(R.id.btnIgual).setOnClickListener { calcular() }

        // 👇 Porcentaje como calculadora real
        findViewById<Button>(R.id.btnPorcentaje).setOnClickListener { aplicarPorcentaje() }
    }

    private fun agregarNumero(numero: String) {
        tvOperacion.append(numero)
        puedeAgregarOperador = true
    }

    private fun agregarOperador(operador: String) {
        if (puedeAgregarOperador) {
            tvOperacion.append(operador)
            puedeAgregarOperador = false
            puedeAgregarPunto = true
        }
    }

    private fun agregarPunto() {
        if (puedeAgregarPunto) {
            tvOperacion.append(".")
            puedeAgregarPunto = false
        }
    }

    private fun limpiar() {
        tvOperacion.text = ""
        tvResultado.text = ""
        puedeAgregarOperador = false
        puedeAgregarPunto = true
    }

    private fun calcular() {
        try {
            val expresion = ExpressionBuilder(tvOperacion.text.toString()).build()
            val resultado = expresion.evaluate()
            tvResultado.text = if (resultado % 1 == 0.0) {
                resultado.toInt().toString()
            } else {
                resultado.toString()
            }
        } catch (e: Exception) {
            tvResultado.text = "Error"
        }
    }

    // 👇 Porcentaje tipo calculadora
    private fun aplicarPorcentaje() {
        val operacion = tvOperacion.text.toString()

        // Buscar el último operador
        val ultimoOperador = operacion.lastOrNull { it == '+' || it == '-' || it == '*' || it == '/' }

        if (ultimoOperador != null) {
            val partes = operacion.split(ultimoOperador)
            if (partes.size == 2) {
                val base = partes[0].toDoubleOrNull()
                val porcentaje = partes[1].toDoubleOrNull()

                if (base != null && porcentaje != null) {
                    val valorPorcentaje = base * (porcentaje / 100)

                    // Sustituir el número por su valor en porcentaje
                    val nuevaOperacion = "${partes[0]}$ultimoOperador$valorPorcentaje"
                    tvOperacion.text = nuevaOperacion
                }
            }
        }
    }
}

