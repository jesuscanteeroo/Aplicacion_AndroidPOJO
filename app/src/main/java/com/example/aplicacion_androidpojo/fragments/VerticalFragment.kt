package com.example.aplicacion_androidpojo.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aplicacion_androidpojo.adapters.PersonajeVerticalAdapter
import com.example.aplicacion_androidpojo.databinding.FragmentVerticalBinding
import com.example.aplicacion_androidpojo.dialogs.DialogPersonaje
import com.example.aplicacion_androidpojo.repository.PersonajeRepository

class VerticalFragment : Fragment() {

    private var binding: FragmentVerticalBinding? = null

    private lateinit var adapter: PersonajeVerticalAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = FragmentVerticalBinding.inflate(
            inflater,
            container,
            false
        )

        return binding!!.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val esPantallaPersonajes =
            parentFragment !is InicioFragment

        binding!!.btnMenu.visibility =
            if (esPantallaPersonajes) View.VISIBLE else View.GONE

        binding!!.btnMenu.setOnClickListener {
            it.showContextMenu()
        }

        registerForContextMenu(binding!!.btnMenu)

        PersonajeRepository.cargarPersonajes(requireContext())

        adapter = PersonajeVerticalAdapter(
            PersonajeRepository.listaPersonajes,
            onEditar = { personaje ->

                val posicion =
                    PersonajeRepository.listaPersonajes.indexOf(personaje)

                if (posicion != -1) {
                    val dialogo = DialogPersonaje.newInstance(posicion)

                    dialogo.show(
                        parentFragmentManager,
                        "DialogPersonaje"
                    )
                }
            }
        )

        binding!!.recyclerVertical.layoutManager =
            LinearLayoutManager(requireContext())

        binding!!.recyclerVertical.adapter = adapter

        binding!!.btnAnadirPersonaje.setOnClickListener {
            val dialogo = DialogPersonaje()

            dialogo.show(
                parentFragmentManager,
                "DialogPersonaje"
            )
        }

        parentFragmentManager.setFragmentResultListener(
            "personaje_anadido",
            viewLifecycleOwner
        ) { _, _ ->

            val posicion =
                PersonajeRepository.listaPersonajes.size - 1

            if (posicion >= 0) {
                adapter.notifyItemInserted(posicion)

                PersonajeRepository.guardarPersonajes(requireContext())
            }
        }

        parentFragmentManager.setFragmentResultListener(
            "personaje_editado",
            viewLifecycleOwner
        ) { _, resultado ->

            val posicion = resultado.getInt("posicion", -1)

            if (posicion in PersonajeRepository.listaPersonajes.indices) {

                adapter.notifyItemChanged(posicion)

                PersonajeRepository.guardarPersonajes(requireContext())
            }
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}

