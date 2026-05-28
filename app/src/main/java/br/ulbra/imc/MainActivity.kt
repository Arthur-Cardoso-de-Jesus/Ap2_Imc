package br.ulbra.imc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editNome = findViewById<EditText>(R.id.editNome)
        val editPeso = findViewById<EditText>(R.id.editPeso)
        val editAltura = findViewById<EditText>(R.id.editAltura)
        val btnCalc = findViewById<Button>(R.id.btnCalc)

        btnCalc.setOnClickListener {
            val nome = editNome.text.toString()
            val peso = editPeso.text.toString().toFloatOrNull() ?: 0f
            val altura = editAltura.text.toString().toFloatOrNull() ?: 0f

            if (nome.isNotEmpty() && peso > 0 && altura > 0) {
                val imcObj = IMC(nome, peso, altura)
                imcObj.calcular()

                val intent = Intent(this, ResultadoActivity::class.java)
                intent.putExtra("value", imcObj)
                startActivity(intent)
            }
        }
    }
}