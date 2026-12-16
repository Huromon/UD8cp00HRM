package com.example.ud8cp00hrm.dao

import android.content.ContentValues
import android.content.Context
import android.content.res.Configuration
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.ud8cp00hrm.Libro
import com.example.ud8cp00hrm.cargarLibros
import java.util.Locale
import com.example.ud8cp00hrm.dao.LibroContract.Entrada

class DBOpenHelper private constructor(context: Context) :
    SQLiteOpenHelper(context, LibroContract.NOMBRE_BD, null, LibroContract.VERSION) {

    private val appContext: Context = context.applicationContext

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE ${Entrada.TABLA} (" +
                    "${Entrada.ID} INTEGER NOT NULL, " +
                    "${Entrada.IDIOMA} NVARCHAR(5) NOT NULL, " +
                    "${Entrada.TITULO} NVARCHAR(40) NOT NULL, " +
                    "${Entrada.AUTOR} NVARCHAR(60) NOT NULL, " +
                    "${Entrada.FECHAPUBLICACION} NVARCHAR(60) NOT NULL, " +
                    "${Entrada.GENERO} NVARCHAR(40) NOT NULL, " +
                    "${Entrada.ISBN} NVARCHAR(40) NOT NULL, " +
                    "${Entrada.SINOPSIS} NVARCHAR(200) NOT NULL, " +
                    "${Entrada.PORTADA} INTEGER NOT NULL, " +
                    "${Entrada.BORRADO} INTEGER NOT NULL DEFAULT 0, " +
                    "PRIMARY KEY (${Entrada.ID}, ${Entrada.IDIOMA}));"
        )
        inicializarBD(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS ${Entrada.TABLA};")
        onCreate(db)
    }

    private fun contextoParaIdioma(idioma: String): Context {
        val configuracion = Configuration(appContext.resources.configuration)
        configuracion.setLocale(Locale.forLanguageTag(idioma))
        return appContext.createConfigurationContext(configuracion)
    }

    private fun inicializarBD(db: SQLiteDatabase) {
        for (idioma in LibroContract.IDIOMAS) {
            val contextoIdioma = contextoParaIdioma(idioma)
            for (libro in listaLibros(contextoIdioma)) {
                val values = ContentValues().apply {
                    put(Entrada.ID, libro.id)
                    put(Entrada.IDIOMA, idioma)
                    put(Entrada.TITULO, libro.titulo)
                    put(Entrada.AUTOR, libro.autor)
                    put(Entrada.FECHAPUBLICACION, libro.año_de_publicacion.toString())
                    put(Entrada.GENERO, libro.genero)
                    put(Entrada.ISBN, libro.isbn)
                    put(Entrada.SINOPSIS, libro.sinopsis)
                    put(Entrada.PORTADA, libro.imagen_de_portada)
                    put(Entrada.BORRADO, 0)
                }
                db.insertWithOnConflict(
                    Entrada.TABLA, null, values, SQLiteDatabase.CONFLICT_REPLACE
                )
            }
        }
    }

    @Suppress("UNUSED_PARAMETER")
    private fun listaLibros(contexto: Context): List<Libro> = cargarLibros()

    companion object {
        private var instancia: DBOpenHelper? = null

        @Synchronized
        fun getInstance(context: Context): DBOpenHelper {
            if (instancia == null) {
                instancia = DBOpenHelper(context)
            }
            return instancia!!
        }
    }
}
