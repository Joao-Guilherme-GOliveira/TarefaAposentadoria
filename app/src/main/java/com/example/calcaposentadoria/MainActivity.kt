package com.example.calcaposentadoria

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.calcaposentadoria.databinding.ActivityMainBinding

const val indiceMasc = 65
const val indiceFem = 62
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val Items = listOf("masculino","feminino")

        val adapter = ArrayAdapter(this,androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,Items)

        binding.spinnerSexo.adapter = adapter

        binding.btnCalcular.setOnClickListener {

            val idade = binding.textIdade.text.toString().toLongOrNull()
            val sexo = binding.spinnerSexo.selectedItem as String
            var resto: Long
            if (idade != null) {
                if (sexo == "masculino") {
                    resto = indiceMasc - idade
                } else {
                    resto = indiceFem - idade
                }
                if (resto <= 0) {
                    binding.textViewResultado.text = "Você já deveria estar aposentado"
                } else {
                    binding.textViewResultado.text = "Faltam $resto anos para se aposentar"
                }
            }else{
                binding.textViewResultado.text = "Digite uma idade válida"
            }
        }

        }
}
