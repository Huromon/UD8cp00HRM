package com.example.ud8cp00hrm


import java.io.Serializable
import java.util.Date

data class Libro(
    val id: Long,
    val titulo: String,
    val autor: String,
    val año_de_publicacion: Date,
    val genero: String,
    val isbn: String,
    val sinopsis: String,
    val imagen_de_portada: Int,

    val esNueva: Boolean = false,

    val numeroNueva: Int = 0,

    val tituloPersonalizado: Boolean = false
): Serializable {

}

