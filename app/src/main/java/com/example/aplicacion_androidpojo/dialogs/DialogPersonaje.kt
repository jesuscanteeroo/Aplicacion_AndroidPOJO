
package com.example.aplicacion_androidpojo.dialogs

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.DialogFragment
import com.example.aplicacion_androidpojo.databinding.DialogPersonajeBinding

class DialogPersonaje : DialogFragment() {

    private var binding: DialogPersonajeBinding? = null

    // URI de la imagen seleccionada
    var imagenSeleccionada: String? = null
        private set

    // Abrir galería del dispositivo
    private val selectorImagen =
        registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->

            if (uri != null) {
                try {
                    requireContext().contentResolver
                        .takePersistableUriPermission(
                            uri,
                            android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                        )
                } catch (e: SecurityException) {
                }

                imagenSeleccionada = uri.toString()

                binding?.imgPersonajeSeleccionado?.setImageURI(uri)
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

        binding?.btnSeleccionarImagen?.setOnClickListener {
            selectorImagen.launch(arrayOf("image/*"))
        }

        return binding!!.root
    }

    override fun onStart() {
        super.onStart()

        dialog?.window?.setBackgroundDrawableResource(
            android.R.color.transparent
        )

        dialog?.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.96).toInt(),
            (resources.displayMetrics.heightPixels * 0.90).toInt()
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}


