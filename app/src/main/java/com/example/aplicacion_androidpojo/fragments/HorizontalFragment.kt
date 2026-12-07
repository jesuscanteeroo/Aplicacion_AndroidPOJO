package com.example.aplicacion_androidpojo.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aplicacion_androidpojo.R
import com.example.aplicacion_androidpojo.adapters.PersonajeHorizontalAdapter
import com.example.aplicacion_androidpojo.databinding.FragmentHorizontalBinding
import com.example.aplicacion_androidpojo.repository.PersonajeRepository

class HorizontalFragment : Fragment() {

    private var bindingHorizontal: FragmentHorizontalBinding? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        bindingHorizontal = FragmentHorizontalBinding.inflate(
            inflater,
            container,
            false
        )

        return bindingHorizontal!!.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val listaPersonajes = PersonajeRepository.listaPersonajes

        bindingHorizontal!!.recyclerHorizontal.layoutManager =
            LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )

        bindingHorizontal!!.recyclerHorizontal.adapter =
            PersonajeHorizontalAdapter(listaPersonajes)

        registerForContextMenu(bindingHorizontal!!.btnMenu)

        bindingHorizontal!!.btnMenu.setOnClickListener {
            it.showContextMenu()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()

        bindingHorizontal = null
    }
}
