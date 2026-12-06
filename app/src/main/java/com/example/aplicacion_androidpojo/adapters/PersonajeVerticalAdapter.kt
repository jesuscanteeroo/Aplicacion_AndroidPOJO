package com.example.aplicacion_androidpojo.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.aplicacion_androidpojo.databinding.ItemPersonajeVerticalBinding
import com.example.aplicacion_androidpojo.models.Personaje
import com.example.aplicacion_androidpojo.repository.PersonajeRepository

class PersonajeVerticalAdapter(
    private val listaPersonajes: MutableList<Personaje>,
    private val onEditar: (Personaje) -> Unit
) : RecyclerView.Adapter<PersonajeVerticalAdapter.PersonajeViewHolder>() {

    class PersonajeViewHolder(
        val binding: ItemPersonajeVerticalBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PersonajeViewHolder {

        val binding = ItemPersonajeVerticalBinding.inflate(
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

        with(holder.binding) {

            val imagen = personaje.imagen
            val recursoDrawable = imagen.toIntOrNull()

            Glide.with(imgPersonaje.context)
                .load(
                    if (recursoDrawable != null) {
                        recursoDrawable
                    } else {
                        imagen
                    }
                )
                .centerCrop()
                .into(imgPersonaje)

            txtNombre.text = personaje.nombre
            txtSaga.text = "Saga: ${personaje.saga}"
            txtTransformacion.text = "Transformación: ${personaje.transformacion}"
            txtNivelFuerza.text = "Fuerza: ${personaje.nivelFuerza}/100"
            txtCategoria.text = "Categoría: ${personaje.categoria}"

            btnEditarPersonaje.setOnClickListener {
                onEditar(personaje)
            }

            btnEliminarPersonaje.setOnClickListener {

                AlertDialog.Builder(holder.itemView.context)
                    .setTitle("Eliminar personaje")
                    .setMessage(
                        "¿Seguro que quieres eliminar a ${personaje.nombre}?"
                    )
                    .setNegativeButton("Cancelar", null)
                    .setPositiveButton("Eliminar") { _, _ ->

                        val posicion = holder.adapterPosition

                        if (posicion != RecyclerView.NO_POSITION) {

                            listaPersonajes.removeAt(posicion)

                            notifyItemRemoved(posicion)

                            PersonajeRepository.guardarPersonajes(
                                holder.itemView.context
                            )
                        }
                    }
                    .show()
            }
        }
    }

    override fun getItemCount(): Int {
        return listaPersonajes.size
    }
}