package com.example.ud8cp00hrm.dao

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.content.res.Configuration
import android.database.sqlite.SQLiteDatabase
import com.example.ud8cp00hrm.Libro
import com.example.ud8cp00hrm.R
import java.util.Locale
import com.example.ud8cp00hrm.dao.LibroContract.Entrada
import java.sql.Date

class LibroDAO {

    fun cargarLista(context: Context): MutableList<Libro> {
        val idioma = idiomaActual(context)
        val db = DBOpenHelper.getInstance(context).readableDatabase
        val columnas = arrayOf(
            Entrada.ID, Entrada.TITULO, Entrada.AUTOR, Entrada.FECHAPUBLICACION,
            Entrada.GENERO, Entrada.ISBN, Entrada.SINOPSIS,
            Entrada.PORTADA
        )
        val res = mutableListOf<Libro>()
        db.query(
            Entrada.TABLA, columnas,
            "${Entrada.IDIOMA}=? AND ${Entrada.BORRADO}=0", arrayOf(idioma),
            null, null, Entrada.ID + " ASC"
        ).use { c ->
            while (c.moveToNext()) {
                res.add(
                    Libro(
                        id = c.getLong(0),
                        titulo = c.getString(1),
                        autor = c.getString(2),
                        año_de_publicacion = Date.valueOf( c.getString(3)),
                        genero =  c.getString(4),
                        isbn =  c.getString(5),
                        sinopsis = c.getString(6),
                        imagen_de_portada = c.getInt(7),
                    )
                )
            }
        }
        return res
    }

    fun insertarBBDD(context: Context, libro: Libro) {
        val db = DBOpenHelper.getInstance(context).writableDatabase
        for (idioma in LibroContract.IDIOMAS) {
            // Las frutas añadidas desde la app se guardan traducidas en todos
            // los idiomas, igual que las frutas que vienen de serie.
            val libroIdioma = if (libro.esNueva) {
                libro.localizada(contextoParaIdioma(context, idioma))
            } else {
                libro
            }
            db.insertWithOnConflict(
                Entrada.TABLA, null, libroIdioma.toContentValues(idioma),
                SQLiteDatabase.CONFLICT_REPLACE
            )
        }
    }

    fun actualizarBBDD(context: Context, libro: Libro) {
        val db = DBOpenHelper.getInstance(context).writableDatabase
        val idioma = idiomaActual(context)
        db.update(
            Entrada.TABLA, libro.toContentValues(idioma),
            "${Entrada.ID}=? AND ${Entrada.IDIOMA}=?",
            arrayOf(libro.id.toString(), idioma)
        )

        if (libro.tituloPersonalizado) {
            db.update(
                Entrada.TABLA,
                ContentValues().apply { put(Entrada.TITULO, libro.titulo) },
                "${Entrada.ID}=?",
                arrayOf(libro.id.toString())
            )
        }
    }

    fun eliminar(context: Context, libro: Libro) {
        val db = DBOpenHelper.getInstance(context).writableDatabase
        db.delete(Entrada.TABLA, "${Entrada.ID}=?", arrayOf(libro.id.toString()))
    }

    fun vaciarBBDD(context: Context) {
        val db = DBOpenHelper.getInstance(context).writableDatabase
        db.update(
            Entrada.TABLA,
            ContentValues().apply { put(Entrada.BORRADO, 1) },
            null, null
        )
    }

    fun restaurarBBDD(context: Context) {
        val db = DBOpenHelper.getInstance(context).writableDatabase
        db.update(
            Entrada.TABLA,
            ContentValues().apply { put(Entrada.BORRADO, 0) },
            null, null
        )
    }

    fun siguienteId(context: Context): Long {
        val db = DBOpenHelper.getInstance(context).readableDatabase
        db.rawQuery("SELECT MAX(${Entrada.ID}) FROM ${Entrada.TABLA}", null).use { c ->
            return if (c.moveToFirst() && !c.isNull(0)) c.getLong(0) + 1 else 1L
        }
    }

    fun idiomaActual(context: Context): String {
        val idioma = context.resources.configuration.locales[0].language
        return if (idioma in LibroContract.IDIOMAS) idioma else LibroContract.IDIOMA_POR_DEFECTO
    }

    private fun contextoParaIdioma(context: Context, idioma: String): Context {
        val configuracion = Configuration(context.resources.configuration)
        configuracion.setLocale(Locale.forLanguageTag(idioma))
        return context.createConfigurationContext(configuracion)
    }

    @SuppressLint("StringFormatInvalid")
    private fun Libro.localizada(contexto: Context): Libro {
        val numeroNueva = null
        return copy(
            titulo = if (tituloPersonalizado) titulo
            else contexto.getString(R.string.add_libro_titulo, numeroNueva),
            autor = contexto.getString(R.string.add_libro_autor),
            año_de_publicacion = Date.valueOf(contexto.getString(R.string.add_libro_fechapublicacion)),
            genero = contexto.getString(R.string.add_libro_genero),
            isbn = contexto.getString(R.string.add_libro_isbn),
            sinopsis = contexto.getString(R.string.add_libro_sinopsis)
        )
    }

    private fun Libro.toContentValues(idioma: String): ContentValues = ContentValues().apply {
        put(Entrada.ID, id)
        put(Entrada.IDIOMA, idioma)
        put(Entrada.TITULO, titulo)
        put(Entrada.AUTOR, autor)
        put(Entrada.FECHAPUBLICACION, año_de_publicacion.toString())
        put(Entrada.GENERO, genero)
        put(Entrada.ISBN, isbn)
        put(Entrada.SINOPSIS, sinopsis)
        put(Entrada.PORTADA, imagen_de_portada)
        put(Entrada.BORRADO, 0)
    }
}
