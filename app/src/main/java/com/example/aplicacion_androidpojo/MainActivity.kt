package com.example.aplicacion_androidpojo

import android.content.Intent
import android.os.Bundle
import android.view.ContextMenu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.findNavController
import com.example.aplicacion_androidpojo.firebase.LoginActivity
import com.example.aplicacion_androidpojo.repository.PersonajeRepository
import com.google.firebase.auth.FirebaseAuth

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
    }

    override fun onCreateContextMenu(
        menu: ContextMenu,
        v: View,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)

        menuInflater.inflate(R.menu.menu_main, menu)
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {

        val navController = findNavController(R.id.main)

        return when (item.itemId) {

            R.id.menu_inicio -> {

                if (navController.currentDestination?.id != R.id.inicioFragment) {
                    navController.popBackStack(
                        R.id.inicioFragment,
                        false
                    )
                }

                true
            }

            R.id.menu_personajes -> {

                if (navController.currentDestination?.id != R.id.verticalFragment) {
                    navController.navigate(R.id.verticalFragment)
                }

                true
            }

            R.id.menu_cerrar_sesion -> {

                FirebaseAuth.getInstance().signOut()

                Toast.makeText(
                    applicationContext,
                    "Sesión cerrada correctamente",
                    Toast.LENGTH_LONG
                ).show()

                val intent = Intent(this, LoginActivity::class.java)

                intent.flags =
                    Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TASK

                startActivity(intent)

                true
            }

            else -> super.onContextItemSelected(item)
        }
    }
}