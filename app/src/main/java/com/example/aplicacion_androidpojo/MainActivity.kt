package com.example.aplicacion_androidpojo

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacion_androidpojo.firebase.LoginActivity
import com.example.aplicacion_androidpojo.fragments.HorizontalFragment
import com.example.aplicacion_androidpojo.fragments.VerticalFragment
import com.example.aplicacion_androidpojo.repository.PersonajeRepository

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_main)

        PersonajeRepository.cargarPersonajes(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        if (savedInstanceState == null) {

            supportFragmentManager.beginTransaction()
                .replace(R.id.contenedorHorizontal, HorizontalFragment())
                .replace(R.id.contenedorVertical, VerticalFragment())
                .commit()
        }
    }
}
