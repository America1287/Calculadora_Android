package com.example.calculadora1

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.calculadora1.R


class MainActivity : AppCompatActivity() {

    private lateinit var textViewResultado: TextView
    private var numeroActual = ""
    private var numeroAnterior = ""
    private var operacion = ""
    private var esperandoOperando = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textViewResultado = findViewById(R.id.textViewResultado)

        // Botones números
        findViewById<Button>(R.id.button0).setOnClickListener { ingresarNumero("0") }
        findViewById<Button>(R.id.button1).setOnClickListener { ingresarNumero("1") }
        findViewById<Button>(R.id.button2).setOnClickListener { ingresarNumero("2") }
        findViewById<Button>(R.id.button3).setOnClickListener { ingresarNumero("3") }
        findViewById<Button>(R.id.button4).setOnClickListener { ingresarNumero("4") }
        findViewById<Button>(R.id.button5).setOnClickListener { ingresarNumero("5") }
        findViewById<Button>(R.id.button6).setOnClickListener { ingresarNumero("6") }
        findViewById<Button>(R.id.button7).setOnClickListener { ingresarNumero("7") }
        findViewById<Button>(R.id.button8).setOnClickListener { ingresarNumero("8") }
        findViewById<Button>(R.id.button9).setOnClickListener { ingresarNumero("9") }

        // Botones operaciones
        findViewById<Button>(R.id.buttonSumar).setOnClickListener { realizarOperacion("+") }
        findViewById<Button>(R.id.buttonRestar).setOnClickListener { realizarOperacion("-") }
        findViewById<Button>(R.id.buttonMultiplicar).setOnClickListener { realizarOperacion("×") }
        findViewById<Button>(R.id.buttonDividir).setOnClickListener { realizarOperacion("÷") }

        // Botón igual
        findViewById<Button>(R.id.buttonIgual).setOnClickListener { calcularResultado() }

        // Botón limpiar
        findViewById<Button>(R.id.buttonAC).setOnClickListener { limpiarTodo() }

        // Botón punto
        findViewById<Button>(R.id.buttonPunto).setOnClickListener {
            if (!numeroActual.contains(".")) {
                if (numeroActual.isEmpty()) {
                    numeroActual = "0."
                } else {
                    numeroActual += "."
                }
                textViewResultado.text = numeroActual
            }
        }
    }

    private fun ingresarNumero(numero: String) {
        if (esperandoOperando) {
            numeroActual = ""
            esperandoOperando = false
        }
        numeroActual += numero
        textViewResultado.text = numeroActual
    }

    private fun realizarOperacion(nuevaOperacion: String) {
        if (numeroActual.isNotEmpty()) {
            if (numeroAnterior.isNotEmpty() && operacion.isNotEmpty() && !esperandoOperando) {
                calcularResultado()
            }
            numeroAnterior = numeroActual
            operacion = nuevaOperacion
            esperandoOperando = true
        }
    }

    private fun calcularResultado() {
        if (numeroAnterior.isNotEmpty() && numeroActual.isNotEmpty() && operacion.isNotEmpty()) {
            try {
                val num1 = numeroAnterior.toDouble()
                val num2 = numeroActual.toDouble()

                val resultado = when (operacion) {
                    "+" -> num1 + num2
                    "-" -> num1 - num2
                    "×" -> num1 * num2
                    "÷" -> if (num2 != 0.0) num1 / num2 else {
                        textViewResultado.text = "Error"
                        limpiarTodo()
                        return
                    }
                    else -> return
                }

                val resultadoTexto = if (resultado == resultado.toInt().toDouble()) {
                    resultado.toInt().toString()
                } else {
                    resultado.toString()
                }

                textViewResultado.text = resultadoTexto
                numeroActual = resultadoTexto
                numeroAnterior = ""
                operacion = ""
                esperandoOperando = true

            } catch (e: Exception) {
                textViewResultado.text = "Error"
                limpiarTodo()
            }
        }
    }

    private fun limpiarTodo() {
        numeroActual = ""
        numeroAnterior = ""
        operacion = ""
        esperandoOperando = false
        textViewResultado.text = "0"
    }
}