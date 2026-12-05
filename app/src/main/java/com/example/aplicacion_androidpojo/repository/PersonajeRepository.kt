
package com.example.aplicacion_androidpojo.repository

import com.example.aplicacion_androidpojo.R
import com.example.aplicacion_androidpojo.models.Personaje

object PersonajeRepository {

    val listaPersonajes = mutableListOf(
        Personaje("Goku Super Saiyan", "Dragon Ball Z", "Super Saiyan", R.drawable.goku_super_saiyan.toString(), 95, "Saiyan"),
        Personaje("Goku Super Saiyan GT", "Dragon Ball GT", "Super Saiyan", R.drawable.goku_super_saiyan_gt.toString(), 96, "Saiyan"),
        Personaje("Trunks Super Saiyan", "Dragon Ball Z", "Super Saiyan", R.drawable.trunks_super_saiyan.toString(), 88, "Saiyan"),
        Personaje("Vegeta", "Dragon Ball Z", "Forma base", R.drawable.vegeta_base.toString(), 90, "Saiyan"),
        Personaje("Goku Black", "Dragon Ball Super", "Super Saiyan", R.drawable.goku_black.toString(), 98, "Saiyan"),
        Personaje("Gogeta", "Dragon Ball Z", "Super Saiyan", R.drawable.gogeta.toString(), 100, "Fusion"),
        Personaje("Goku Mini", "Dragon Ball DAIMA", "Forma base", R.drawable.goku_mini.toString(), 85, "Saiyan")
    )
}


