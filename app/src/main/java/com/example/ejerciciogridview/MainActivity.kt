package com.example.ejerciciogridview

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ejerciciogridview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val listaPersonas = mutableListOf(
        Personas("Alejandro", "Castillo Durillo", "hombre", "DAM"),
        Personas("Avril", "Merino Moreno", "mujer", "DAW"),
        Personas("Aarón", "Quevedo Latorre", "hombre", "ASIR")
    )

    private lateinit var adaptadorPersonas: MiAdaptadorPersonas

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adaptadorPersonas = MiAdaptadorPersonas(this, R.layout.personas_item, listaPersonas)

        binding.gridViewPersonas.adapter = adaptadorPersonas

        binding.gridViewPersonas.setOnItemClickListener{
            parent, view ,position, id ->
            val personaSeleccionada = parent.getItemAtPosition(position) as Personas

            val intent = Intent(this, ActivityCiclos::class.java)

            intent.putExtra(ActivityCiclos.CICLO_SELECCIONADO, personaSeleccionada.ciclo)

            startActivity(intent)
        }
    }
}