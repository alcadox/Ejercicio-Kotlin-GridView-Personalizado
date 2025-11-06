package com.example.ejerciciogridview

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.toColorInt
import com.example.ejerciciogridview.databinding.ActivityCiclosBinding

class ActivityCiclos : AppCompatActivity() {

    private lateinit var binding: ActivityCiclosBinding

    companion object{
        const val CICLO_SELECCIONADO = "ciclo"
    }

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCiclosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val ciclo = intent.getStringExtra(CICLO_SELECCIONADO).toString()

        when (ciclo) {
            "DAM" ->{
                binding.root.setBackgroundColor("#b675ff".toColorInt())
                binding.textViewIndicadorDeCiclo.text = "Estás en el ciclo DAM"
                binding.imageViewCiclo.setImageResource(R.drawable.dam)
            }
            "DAW" -> {
                binding.root.setBackgroundColor("#ff5436".toColorInt())
                binding.textViewIndicadorDeCiclo.text = "Estás en el ciclo DAW"
                binding.imageViewCiclo.setImageResource(R.drawable.daw)
            }
            "ASIR" -> {
                binding.root.setBackgroundColor("#c1ff65".toColorInt())
                binding.textViewIndicadorDeCiclo.text = "Estás en el ciclo ASIR"
                binding.imageViewCiclo.setImageResource(R.drawable.asir)
            }
            else -> {
                binding.root.setBackgroundColor(Color.WHITE)
                binding.textViewIndicadorDeCiclo.text = "Error inesperado"
                binding.imageViewCiclo.setImageResource(R.drawable.interrogacion)
            }
        }

        binding.buttonVolver.setOnClickListener {
            finish()
        }
    }
}