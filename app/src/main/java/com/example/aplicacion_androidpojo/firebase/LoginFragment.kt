package com.example.aplicacion_androidpojo.firebase

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.aplicacion_androidpojo.MainActivity
import com.example.aplicacion_androidpojo.databinding.FragmentLoginBinding
import com.google.firebase.auth.FirebaseAuth

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private lateinit var binding: FragmentLoginBinding

    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = FragmentLoginBinding.inflate(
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

        binding.btnLogin.setOnClickListener {
            loginUser()
        }

        binding.btnGoToRegister.setOnClickListener {
            (activity as? LoginActivity)?.mostrarRegistro()
        }

        binding.tvForgotPassword.setOnClickListener {
            recuperarPassword()
        }
    }


    private fun loginUser() {

        val email = binding.etLoginEmail.text.toString().trim()
        val password = binding.etLoginPassword.text.toString()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(
                requireContext(),
                "Rellena todos los campos",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        binding.pbLogin.visibility = View.VISIBLE
        binding.btnLogin.isEnabled = false

        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->

                val currentBinding = _binding ?: return@addOnCompleteListener

                currentBinding.pbLogin.visibility = View.GONE
                currentBinding.btnLogin.isEnabled = true


                if (task.isSuccessful) {

                    val user = auth.currentUser

                    if (user != null) {

                        user.reload().addOnCompleteListener { reloadTask ->

                            val activeBinding =
                                _binding ?: return@addOnCompleteListener

                            if (reloadTask.isSuccessful && user.isEmailVerified) {

                                Toast.makeText(
                                    requireContext(),
                                    "Inicio de sesión correcto",
                                    Toast.LENGTH_SHORT
                                ).show()

                                val intent = Intent(
                                    requireContext(),
                                    MainActivity::class.java
                                )

                                startActivity(intent)
                                requireActivity().finish()

                            } else {

                                auth.signOut()

                                Toast.makeText(
                                    requireContext(),
                                    "Debes verificar tu correo antes de entrar.",
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                        }

                    } else {
                        auth.signOut()

                        Toast.makeText(
                            requireContext(),
                            "No se pudo obtener el usuario.",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                } else {

                    Toast.makeText(
                        requireContext(),
                        task.exception?.localizedMessage
                            ?: "Error al iniciar sesión",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }


    private fun recuperarPassword() {

        val email = binding.etLoginEmail.text.toString().trim()

        if (email.isEmpty()) {
            Toast.makeText(
                requireContext(),
                "Introduce tu correo electrónico",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        auth.sendPasswordResetEmail(email)
            .addOnCompleteListener { task ->

                val currentBinding =
                    _binding ?: return@addOnCompleteListener

                if (task.isSuccessful) {

                    Toast.makeText(
                        currentBinding.root.context,
                        "Se ha enviado un correo para restablecer tu contraseña",
                        Toast.LENGTH_LONG
                    ).show()

                } else {

                    Toast.makeText(
                        currentBinding.root.context,
                        "No se pudo enviar el correo. Inténtalo de nuevo.",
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
