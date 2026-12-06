package com.example.aplicacion_androidpojo.firebase

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.aplicacion_androidpojo.R
import com.example.aplicacion_androidpojo.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.authFragmentContainer, LoginFragment())
                .commit()
        }
    }

    fun mostrarRegistro() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.authFragmentContainer, RegisterFragment())
            .addToBackStack(null)
            .commit()
    }

    fun mostrarLogin() {
        supportFragmentManager.popBackStack()
    }
}
