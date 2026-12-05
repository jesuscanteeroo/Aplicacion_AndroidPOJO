package com.example.aplicacion_androidpojo.adapters

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.aplicacion_androidpojo.databinding.ItemPersonajeVerticalBinding
import com.example.aplicacion_androidpojo.models.Personaje

class PersonajeVerticalAdapter(
    private val listaPersonajes: List<Personaje>
) : RecyclerView.Adapter<PersonajeVerticalAdapter.PersonajeViewHolder>() {

    class PersonajeViewHolder(
        val binding: ItemPersonajeVerticalBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PersonajeViewHolder {
        val binding = ItemPersonajeVerticalBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return PersonajeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PersonajeViewHolder, position: Int) {
        val personaje = listaPersonajes[position]

        with(holder.binding) {
            val imagen = personaje.imagen.toIntOrNull()

            if (imagen != null) {
                imgPersonaje.setImageResource(imagen)
            } else {
                imgPersonaje.setImageURI(Uri.parse(personaje.imagen))
            }

            txtNombre.text = personaje.nombre
            txtSaga.text = "Saga: ${personaje.saga}"
            txtTransformacion.text = "Transformación: ${personaje.transformacion}"
            txtNivelFuerza.text = "Fuerza: ${personaje.nivelFuerza}/100"
            txtCategoria.text = "Categoría: ${personaje.categoria}"
        }
    }

    override fun getItemCount(): Int {
        return listaPersonajes.size
    }
}
