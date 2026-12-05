package com.example.aplicacion_androidpojo.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.aplicacion_androidpojo.databinding.ItemPersonajeHorizontalBinding
import com.example.aplicacion_androidpojo.models.Personaje

class PersonajeHorizontalAdapter(
    private val listaPersonajes: List<Personaje>
) : RecyclerView.Adapter<PersonajeHorizontalAdapter.PersonajeViewHolder>() {

    inner class PersonajeViewHolder(
        val binding: ItemPersonajeHorizontalBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PersonajeViewHolder {

        val binding = ItemPersonajeHorizontalBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return PersonajeViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: PersonajeViewHolder,
        position: Int
    ) {

        val personaje = listaPersonajes[position]

        holder.binding.imgPersonaje.setImageResource(personaje.imagen.toInt())
        holder.binding.txtNombre.text = personaje.nombre
    }

    override fun getItemCount(): Int {
        return listaPersonajes.size
    }
}
