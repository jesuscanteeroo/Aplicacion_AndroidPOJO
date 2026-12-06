
package com.example.aplicacion_androidpojo.dialogs

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.DialogFragment
import com.example.aplicacion_androidpojo.databinding.DialogPersonajeBinding

class DialogPersonaje : DialogFragment() {

    private var binding: DialogPersonajeBinding? = null

    var imagenSeleccionada: String? = null
        private set

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = DialogPersonajeBinding.inflate(inflater, container, false)

        binding?.edtUrlImagen?.doOnTextChanged { texto, _, _, _ ->
            val url = texto?.toString()?.trim()
            imagenSeleccionada = if (url.isNullOrEmpty()) null else url
        }

        return binding!!.root
    }

    override fun onStart() {
        super.onStart()

        dialog?.window?.setBackgroundDrawableResource(android.R.color.transparent)

        dialog?.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.94).toInt(),
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}

