package com.proj.conversordemoedas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConversorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_converter)

        val rotuloValor = findViewById<TextView>(R.id.rotuloValor)
        val campoValor = findViewById<EditText>(R.id.campoValor)
        val botaoConverter = findViewById<Button>(R.id.botaoConverter)
        val rotuloResultado = findViewById<TextView>(R.id.rotuloResultado)

        val tipoConversao = intent.getStringExtra("tipo") ?: ""

        val simboloEntrada = when(tipoConversao) {
            "USD_PARA_BRL" -> "$"
            "BRL_PARA_USD" -> "R$"
            "EUR_PARA_BRL" -> "€"
            "BRL_PARA_EUR" -> "R$"
            "BRL_PARA_VES" -> "R$"
            "VES_PARA_BRL" -> "Bs"
            else -> ""
        }

        rotuloValor.text = "Valor ($simboloEntrada):"

        botaoConverter.setOnClickListener {
            val valorDigitado = campoValor.text.toString().toDoubleOrNull()

            if (valorDigitado != null) {
                val resultado = when(tipoConversao) {
                    "USD_PARA_BRL" -> valorDigitado * 5.50
                    "BRL_PARA_USD" -> valorDigitado / 5.50
                    "EUR_PARA_BRL" -> valorDigitado * 6.00
                    "BRL_PARA_EUR" -> valorDigitado / 6.00
                    "BRL_PARA_VES" -> valorDigitado * 0.10
                    "VES_PARA_BRL" -> valorDigitado / 0.10
                    else -> 0.0
                }

                val simboloSaida = when(tipoConversao) {
                    "USD_PARA_BRL" -> "R$"
                    "BRL_PARA_USD" -> "$"
                    "EUR_PARA_BRL" -> "R$"
                    "BRL_PARA_EUR" -> "€"
                    "BRL_PARA_VES" -> "Bs"
                    "VES_PARA_BRL" -> "R$"
                    else -> ""
                }

                rotuloResultado.text = "Resultado: $simboloSaida %.2f".format(resultado)

            } else {
                rotuloResultado.text = "Valor inválido"
            }
        }
    }
}
