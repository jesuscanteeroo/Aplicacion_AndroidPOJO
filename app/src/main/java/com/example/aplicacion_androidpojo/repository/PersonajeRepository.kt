package com.example.aplicacion_androidpojo.repository

import android.content.Context
import com.example.aplicacion_androidpojo.R
import com.example.aplicacion_androidpojo.models.Personaje
import org.json.JSONArray
import org.json.JSONObject

object PersonajeRepository {

    private const val PREFS_NAME = "personajes_preferences"
    private const val KEY_PERSONAJES = "lista_personajes"

    val listaPersonajes = mutableListOf<Personaje>()

    private fun obtenerPersonajesIniciales(): MutableList<Personaje> {
        return mutableListOf(
            Personaje("Goku Super Saiyan", "Dragon Ball Z", "Super Saiyan", R.drawable.goku_super_saiyan.toString(), 95, "Saiyan"),
            Personaje("Goku Super Saiyan GT", "Dragon Ball GT", "Super Saiyan", R.drawable.goku_super_saiyan_gt.toString(), 96, "Saiyan"),
            Personaje("Trunks Super Saiyan", "Dragon Ball Z", "Super Saiyan", R.drawable.trunks_super_saiyan.toString(), 88, "Saiyan"),
            Personaje("Vegeta", "Dragon Ball Z", "Forma base", R.drawable.vegeta_base.toString(), 90, "Saiyan"),
            Personaje("Goku Black", "Dragon Ball Super", "Super Saiyan", R.drawable.goku_black.toString(), 98, "Saiyan"),
            Personaje("Gogeta", "Dragon Ball Z", "Super Saiyan", R.drawable.gogeta.toString(), 100, "Fusion"),
            Personaje("Goku Mini", "Dragon Ball DAIMA", "Forma base", R.drawable.goku_mini.toString(), 85, "Saiyan")
        )
    }

    fun cargarPersonajes(context: Context) {

        val preferencias = context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )

        val jsonGuardado = preferencias.getString(KEY_PERSONAJES, null)

        listaPersonajes.clear()

        if (jsonGuardado == null) {
            listaPersonajes.addAll(obtenerPersonajesIniciales())
            guardarPersonajes(context)
        } else {
            try {
                val jsonArray = JSONArray(jsonGuardado)

                for (i in 0 until jsonArray.length()) {

                    val objeto = jsonArray.getJSONObject(i)

                    listaPersonajes.add(
                        Personaje(
                            nombre = objeto.getString("nombre"),
                            saga = objeto.getString("saga"),
                            transformacion = objeto.getString("transformacion"),
                            imagen = objeto.getString("imagen"),
                            nivelFuerza = objeto.getInt("nivelFuerza"),
                            categoria = objeto.getString("categoria")
                        )
                    )
                }

            } catch (e: Exception) {
                listaPersonajes.clear()
                listaPersonajes.addAll(obtenerPersonajesIniciales())
                guardarPersonajes(context)
            }
        }
    }

    fun guardarPersonajes(context: Context) {

        val jsonArray = JSONArray()

        listaPersonajes.forEach { personaje ->

            val objeto = JSONObject().apply {
                put("nombre", personaje.nombre)
                put("saga", personaje.saga)
                put("transformacion", personaje.transformacion)
                put("imagen", personaje.imagen)
                put("nivelFuerza", personaje.nivelFuerza)
                put("categoria", personaje.categoria)
            }

            jsonArray.put(objeto)
        }

        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit().
        putString(KEY_PERSONAJES, jsonArray.toString()).apply()
    }
}



