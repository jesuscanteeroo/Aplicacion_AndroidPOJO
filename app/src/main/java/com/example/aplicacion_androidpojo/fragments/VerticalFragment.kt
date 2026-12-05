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

        binding!!.recyclerVertical.layoutManager =
            LinearLayoutManager(requireContext())

        binding!!.recyclerVertical.adapter =
            PersonajeVerticalAdapter(PersonajeRepository.listaPersonajes)

        binding!!.btnAnadirPersonaje.setOnClickListener {
            val dialogo = DialogPersonaje()
            dialogo.show(parentFragmentManager, "DialogPersonaje")
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}


