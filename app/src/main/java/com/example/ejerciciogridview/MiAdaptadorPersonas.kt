package com.example.ejerciciogridview

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.example.ejerciciogridview.databinding.PersonasItemBinding

class MiAdaptadorPersonas (
    miContext: Context,
    resources: Int,
    private val listaPersonas: List<Personas>
) : ArrayAdapter<Personas>(miContext, resources,listaPersonas){

    companion object{
        private val iconosSexo = mapOf(
            "hombre" to R.drawable.hombre,
            "mujer" to R.drawable.mujer
        )
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {

        val binding = if (convertView == null){
            PersonasItemBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
        } else{
            PersonasItemBinding.bind(convertView)
        }

        val personaActual: Personas = listaPersonas[position]

        binding.textViewNombre.text = personaActual.nombre
        binding.textViewApellidos.text = personaActual.apellidos
        binding.textViewCiclos.text = personaActual.ciclo

        binding.imageViewSexo.setImageResource(
            iconosSexo[personaActual.sexo] ?: R.drawable.interrogacion
        )
        return binding.root
    }
}