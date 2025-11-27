package com.proj.conversordemoedas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val botaoDolarParaReal = findViewById<Button>(R.id.botaoDolarParaReal)
        val botaoRealParaDolar = findViewById<Button>(R.id.botaoRealParaDolar)
        val botaoEuroParaReal = findViewById<Button>(R.id.botaoEuroParaReal)
        val botaoRealParaEuro = findViewById<Button>(R.id.botaoRealParaEuro)
        val botaoRealParaBolivar = findViewById<Button>(R.id.botaoRealParaBolivar)
        val botaoBolivarParaReal = findViewById<Button>(R.id.botaoBolivarParaReal)

        configurarNavegacao("USD_PARA_BRL", botaoDolarParaReal)
        configurarNavegacao("BRL_PARA_USD", botaoRealParaDolar)
        configurarNavegacao("EUR_PARA_BRL", botaoEuroParaReal)
        configurarNavegacao("BRL_PARA_EUR", botaoRealParaEuro)
        configurarNavegacao("BRL_PARA_VES", botaoRealParaBolivar)
        configurarNavegacao("VES_PARA_BRL", botaoBolivarParaReal)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }
    }

    private fun configurarNavegacao(tipo: String, botao: Button) {
        botao.setOnClickListener {
            val tela = Intent(this, ConversorActivity::class.java)
            tela.putExtra("tipo", tipo)
            startActivity(tela)
        }
    }
}
