package com.example.ud8cp00hrm.dao

import android.provider.BaseColumns

object LibroContract {
    const val NOMBRE_BD = "dblibros"
    const val VERSION = 5

    val IDIOMAS = listOf("es", "en", "de", "fr", "it", "zh")
    const val IDIOMA_POR_DEFECTO = "es"

    object Entrada : BaseColumns {
        const val BORRADO = "borrado"
        const val TABLA = "libros"
        const val ID = "id"
        const val IDIOMA = "idioma"
        const val TITULO = "titulo"
        const val AUTOR = "autor"
        const val FECHAPUBLICACION = "publicacion"
        const val GENERO = "genero"
        const val ISBN ="isbn"
        const val SINOPSIS = "sinopsis"
        const val PORTADA = "portada"

    }
}