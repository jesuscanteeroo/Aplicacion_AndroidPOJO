
package com.example.aplicacion_androidpojo.firebase

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.aplicacion_androidpojo.databinding.FragmentRegisterBinding
import com.google.firebase.auth.FirebaseAuth

class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private lateinit var binding: FragmentRegisterBinding

    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = FragmentRegisterBinding.inflate(
            inflater,
            container,
            false
        )

        _binding = binding

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        auth = FirebaseAuth.getInstance()

        binding.btnRegister.setOnClickListener {
            registerUser()
        }

        binding.btnBackToLogin.setOnClickListener {
            (activity as? LoginActivity)?.mostrarLogin()
        }
    }

    private fun registerUser() {

        val email = binding.etRegisterEmail.text.toString().trim()
        val password = binding.etRegisterPassword.text.toString()
        val confirmPassword =
            binding.etRegisterConfirmPassword.text.toString()

        if (email.isEmpty() || password.isEmpty() ||
            confirmPassword.isEmpty()
        ) {
            Toast.makeText(
                requireContext(),
                "Rellena todos los campos",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        if (password.length < 6) {
            Toast.makeText(
                requireContext(),
                "La contraseña debe tener al menos 6 caracteres",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        if (password != confirmPassword) {
            Toast.makeText(
                requireContext(),
                "Las contraseñas no coinciden",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        binding.pbRegister.visibility = View.VISIBLE
        binding.btnRegister.isEnabled = false

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->

                val currentBinding =
                    _binding ?: return@addOnCompleteListener

                if (task.isSuccessful) {

                    val user = auth.currentUser

                    if (user == null) {
                        auth.signOut()
                        currentBinding.pbRegister.visibility = View.GONE
                        currentBinding.btnRegister.isEnabled = true

                        Toast.makeText(
                            currentBinding.root.context,
                            "No se pudo obtener el usuario",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@addOnCompleteListener
                    }

                    user.sendEmailVerification()
                        .addOnCompleteListener { emailTask ->

                            val activeBinding =
                                _binding ?: return@addOnCompleteListener

                            auth.signOut()

                            activeBinding.pbRegister.visibility = View.GONE
                            activeBinding.btnRegister.isEnabled = true

                            if (emailTask.isSuccessful) {

                                Toast.makeText(
                                    activeBinding.root.context,
                                    "Cuenta creada. Revisa tu correo para verificarla.",
                                    Toast.LENGTH_LONG
                                ).show()

                                (activity as? LoginActivity)?.mostrarLogin()

                            } else {

                                Toast.makeText(
                                    activeBinding.root.context,
                                    "Cuenta creada, pero no se pudo enviar el correo de verificación.",
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                        }

                } else {

                    currentBinding.pbRegister.visibility = View.GONE
                    currentBinding.btnRegister.isEnabled = true

                    Toast.makeText(
                        currentBinding.root.context,
                        task.exception?.localizedMessage
                            ?: "Error al crear la cuenta",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
