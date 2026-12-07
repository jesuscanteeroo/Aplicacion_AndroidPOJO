package com.example.aplicacion_androidpojo

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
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

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)
        toolbar.title = ""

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

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        return when (item.itemId) {

            R.id.menu_inicio -> {
                mostrarInicio()
                true
            }

            R.id.menu_personajes -> {
                mostrarPersonajes()
                true
            }

            R.id.menu_cerrar_sesion -> {

                Toast.makeText(
                    this,
                    "Sesión cerrada correctamente",
                    Toast.LENGTH_SHORT
                ).show()

                val intent = Intent(this, LoginActivity::class.java)

                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK

                startActivity(intent)

                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }

    fun mostrarInicio() {

        val horizontal = findViewById<View>(R.id.contenedorHorizontal)
        val vertical = findViewById<View>(R.id.contenedorVertical)

        horizontal.visibility = View.VISIBLE
        vertical.visibility = View.VISIBLE

        horizontal.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            0,
            1f
        )

        vertical.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            0,
            4f
        )

        supportFragmentManager.beginTransaction()
            .replace(R.id.contenedorHorizontal, HorizontalFragment())
            .replace(R.id.contenedorVertical, VerticalFragment())
            .commit()
    }

    fun mostrarPersonajes() {

        val horizontal = findViewById<View>(R.id.contenedorHorizontal)
        val vertical = findViewById<View>(R.id.contenedorVertical)

        horizontal.visibility = View.GONE
        vertical.visibility = View.VISIBLE

        vertical.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            0,
            1f
        )

        supportFragmentManager.beginTransaction()
            .replace(R.id.contenedorVertical, VerticalFragment())
            .commit()
    }
}
