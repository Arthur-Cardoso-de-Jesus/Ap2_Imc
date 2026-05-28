package br.ulbra.imc

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class ResultadoActivity : AppCompatActivity() {

    private lateinit var titleDensidadeCorporal: TextView

    private lateinit var textViewHeaderDensidadeCorpotal: TextView

    private lateinit var textViewResultadoDensidadeCorporal: TextView

    private lateinit var textViewResultadoPeso: TextView

    private lateinit var btnFecharResultados: Button

    private lateinit var textViewResultadoAltura: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado2)

        // Inicializando os componentes com findViewById
        titleDensidadeCorporal = findViewById(R.id.titleDensidadeCorporal)
        textViewHeaderDensidadeCorpotal = findViewById(R.id.textViewHeaderDensidadeCorporal)
        textViewResultadoDensidadeCorporal = findViewById(R.id.textViewResultadoDensidadeCorporal)
        btnFecharResultados = findViewById(R.id.btnFecharResultados)
        textViewResultadoAltura = findViewById(R.id.textViewAltura)
        textViewResultadoPeso = findViewById(R.id.textViewPeso)

        // Obtendo o objeto IMC passado pela Intent
        val imc = intent.getParcelableExtra<IMC>("value")

        // Configurando os textos dos componentes da UI
        titleDensidadeCorporal.text = imc?.nome.toString()
        textViewHeaderDensidadeCorpotal.text = imc?.calcular()
        textViewResultadoDensidadeCorporal.text = "IMC:" + String.format(Locale.US, "%.2f", imc?.imc ?: 0f)
        textViewResultadoAltura.text = "Altura:" + imc?.altura.toString()
        textViewResultadoPeso.text = "Peso:" + imc?.peso.toString()
        btnFecharResultados.setOnClickListener {
            finish()
        }
    }
}
