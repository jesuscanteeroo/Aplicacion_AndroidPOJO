package com.example.aplicacion_androidpojo.dialogs

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.example.aplicacion_androidpojo.databinding.DialogPersonajeBinding
import com.example.aplicacion_androidpojo.models.Personaje
import com.example.aplicacion_androidpojo.repository.PersonajeRepository

class DialogPersonaje : DialogFragment() {

    private var binding: DialogPersonajeBinding? = null

    companion object {
        private const val ARG_POSICION = "posicion_personaje"

        fun newInstance(posicion: Int): DialogPersonaje {
            val dialogo = DialogPersonaje()

            dialogo.arguments = Bundle().apply {
                putInt(ARG_POSICION, posicion)
            }

            return dialogo
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = DialogPersonajeBinding.inflate(
            inflater,
            container,
            false
        )

        cargarDatosPersonaje()

        binding?.btnGuardarPersonaje?.setOnClickListener {
            guardarPersonaje()
        }

        return binding!!.root
    }

    private fun cargarDatosPersonaje() {

        val posicion = arguments?.getInt(ARG_POSICION, -1) ?: -1

        if (posicion == -1) return

        val personaje = PersonajeRepository.listaPersonajes[posicion]

        binding?.apply {
            edtNombre.setText(personaje.nombre)
            edtSaga.setText(personaje.saga)
            edtTransformacion.setText(personaje.transformacion)
            edtNivelFuerza.setText(personaje.nivelFuerza.toString())
            edtCategoria.setText(personaje.categoria)
            edtUrlImagen.setText(personaje.imagen)
        }
    }

    private fun guardarPersonaje() {

        val nombre = binding?.edtNombre?.text.toString().trim()
        val saga = binding?.edtSaga?.text.toString().trim()
        val transformacion = binding?.edtTransformacion?.text.toString().trim()
        val nivelFuerzaTexto = binding?.edtNivelFuerza?.text.toString().trim()
        val categoria = binding?.edtCategoria?.text.toString().trim()
        val imagen = binding?.edtUrlImagen?.text.toString().trim()

        val posicion = arguments?.getInt(ARG_POSICION, -1) ?: -1

        if (
            nombre.isEmpty() || saga.isEmpty() ||
            transformacion.isEmpty() || nivelFuerzaTexto.isEmpty() ||
            categoria.isEmpty() || (imagen.isEmpty() && posicion == -1)
        ) {
            Toast.makeText(
                requireContext(),
                "Completa todos los campos",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val nivelFuerza = nivelFuerzaTexto.toIntOrNull()

        if (nivelFuerza == null || nivelFuerza !in 0..100) {
            Toast.makeText(
                requireContext(),
                "El nivel de fuerza debe estar entre 0 y 100",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val imagenFinal = if (imagen.isEmpty() && posicion != -1) {
            PersonajeRepository.listaPersonajes[posicion].imagen
        } else {
            imagen
        }

        if (
            !imagenFinal.startsWith("https://") &&
            !imagenFinal.startsWith("http://") &&
            imagenFinal.toIntOrNull() == null
        ) {
            Toast.makeText(
                requireContext(),
                "Introduce una URL válida de imagen",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val nuevoPersonaje = Personaje(
            nombre = nombre,
            saga = saga,
            transformacion = transformacion,
            imagen = imagenFinal,
            nivelFuerza = nivelFuerza,
            categoria = categoria
        )

        if (posicion == -1) {

            PersonajeRepository.listaPersonajes.add(nuevoPersonaje)

            PersonajeRepository.guardarPersonajes(requireContext())

            parentFragmentManager.setFragmentResult(
                "personaje_anadido",
                Bundle()
            )

            Toast.makeText(
                requireContext(),
                "Personaje añadido a la lista",
                Toast.LENGTH_SHORT
            ).show()

        } else {

            PersonajeRepository.listaPersonajes[posicion] = nuevoPersonaje

            PersonajeRepository.guardarPersonajes(requireContext())

            parentFragmentManager.setFragmentResult(
                "personaje_editado",
                Bundle().apply {
                    putInt("posicion", posicion)
                }
            )

            Toast.makeText(
                requireContext(),
                "Personaje actualizado correctamente",
                Toast.LENGTH_SHORT
            ).show()
        }

        dismiss()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}