package com.example.ud8cp00hrm

import java.sql.Date

/**
 * Catálogo inicial de la aplicación, extraído de «Cargar libros.rtf».
 *
 * El fragmento original utilizaba el año como Entero; aquí se convierte a
 * [Date] para ajustarse al modelo [Libro] y a la fecha almacenada en la BD.
 */
fun cargarLibros(): MutableList<Libro> = mutableListOf<Libro>(
    Libro(
        id = 1,

        titulo = "Cien años de soledad",
        autor = "Gabriel García Márquez",
        año_de_publicacion = Date.valueOf("1967-01-01"),
        genero = "Novela",
        isbn = "9780307474728",
        sinopsis = "Relato mágico sobre la historia de la familia Buendía en el pueblo de Macondo.",
        imagen_de_portada = R.drawable.cien_anhos_de_soledad
    ),
    Libro(
        id = 2,

        titulo = "Don Quijote de la Mancha",
        autor = "Miguel de Cervantes",
        año_de_publicacion = Date.valueOf("1605-01-01"),
        genero = "Novela",
        isbn = "9788491050529",
        sinopsis = "Las aventuras del hidalgo que pierde la cordura por leer libros de caballería.",
        imagen_de_portada = R.drawable.don_quijote_de_la_mancha
    ),
    Libro(
        id = 3,

        titulo = "El Hobbit",
        autor = "J.R.R. Tolkien",
        año_de_publicacion = Date.valueOf("1937-01-01"),
        genero = "Fantasía",
        isbn = "9780618968633",
        sinopsis = "Historia de Bilbo Bolsón y su viaje lleno de peligros y maravillas.",
        imagen_de_portada = R.drawable.el_hobbit
    ),
    Libro(
        id = 4,

        titulo = "Orgullo y prejuicio",
        autor = "Jane Austen",
        año_de_publicacion = Date.valueOf("1813-01-01"),
        genero = "Romance",
        isbn = "9780141439518",
        sinopsis = "Relación amorosa entre Elizabeth Bennet y el aristócrata Mr. Darcy.",
        imagen_de_portada = R.drawable.orgullo_y_prejuicio
    ),
    Libro(
        id = 5,

        titulo = "Fahrenheit 451",
        autor = "Ray Bradbury",
        año_de_publicacion = Date.valueOf("1953-01-01"),
        genero = "Ciencia ficción",
        isbn = "9781451673319",
        sinopsis = "Mundo distópico donde los libros están prohibidos y se queman.",
        imagen_de_portada = R.drawable.fahrenheit_451
    ),
    Libro(
        id = 6,

        titulo = "Crónica de una muerte anunciada",
        autor = "Gabriel García Márquez",
        año_de_publicacion = Date.valueOf("1981-01-01"),
        genero = "Novela",
        isbn = "9788490622659",
        sinopsis = "La narración de un crimen anunciado en un pueblo pequeño.",
        imagen_de_portada = R.drawable.cronica_muerte_anunciada
    ),
    Libro(
        id = 7,

        titulo = "El nombre del viento",
        autor = "Patrick Rothfuss",
        año_de_publicacion = Date.valueOf("2007-01-01"),
        genero = "Fantasía",
        isbn = "9788401352836",
        sinopsis = "Historia del joven Kvothe, músico y mago, que recuerda su vida.",
        imagen_de_portada = R.drawable.el_nombre_del_viento
    ),
    Libro(
        id = 8,

        titulo = "Harry Potter y la piedra filosofal",
        autor = "J.K. Rowling",
        año_de_publicacion = Date.valueOf("1997-01-01"),
        genero = "Fantasía",
        isbn = "9788478884452",
        sinopsis = "Comienzo de la saga de un joven mago en Hogwarts.",
        imagen_de_portada = R.drawable.harry_potter
    ),
    Libro(
        id = 9,

        titulo = "Los juegos del hambre",
        autor = "Suzanne Collins",
        año_de_publicacion = Date.valueOf("2008-01-01"),
        genero = "Distopía",
        isbn = "9780439023528",
        sinopsis = "Katniss Everdeen lucha por sobrevivir en un cruel reality show.",
        imagen_de_portada = R.drawable.los_juegos_del_hambre
    ),
    Libro(
        id = 10,

        titulo = "Rebelión en la granja",
        autor = "George Orwell",
        año_de_publicacion = Date.valueOf("1945-01-01"),
        genero = "Satírico",
        isbn = "9788499890943",
        sinopsis = "Fábula política sobre la corrupción y el poder en una granja.",
        imagen_de_portada = R.drawable.rebelion_granja
    ),
    Libro(
        id = 11,

        titulo = "Matar a un ruiseñor",
        autor = "Harper Lee",
        año_de_publicacion = Date.valueOf("1960-01-01"),
        genero = "Novela",
        isbn = "9780061120084",
        sinopsis = "Relato sobre la injusticia racial en el sur de Estados Unidos.",
        imagen_de_portada = R.drawable.matar_ruisenor
    ),
    Libro(
        id = 12,

        titulo = "1984",
        autor = "George Orwell",
        año_de_publicacion = Date.valueOf("1949-01-01"),
        genero = "Distopía",
        isbn = "9780451524935",
        sinopsis = "Sociedad totalitaria controlada por el Gran Hermano.",
        imagen_de_portada = R.drawable.a1984
    ),
    Libro(
        id = 13,

        titulo = "El gran Gatsby",
        autor = "F. Scott Fitzgerald",
        año_de_publicacion = Date.valueOf("1925-01-01"),
        genero = "Novela",
        isbn = "9780743273565",
        sinopsis = "Crónica de la decadencia y sueños rotos en la América de los años 20.",
        imagen_de_portada = R.drawable.gran_gatsby
    ),
    Libro(
        id = 14,

        titulo = "La sombra del viento",
        autor = "Carlos Ruiz Zafón",
        año_de_publicacion = Date.valueOf("2001-01-01"),
        genero = "Misterio",
        isbn = "9788490626343",
        sinopsis = "Un joven descubre un libro que cambiará su vida en la Barcelona de posguerra.",
        imagen_de_portada = R.drawable.la_sombra_del_viento
    ),
    Libro(
        id = 15,

        titulo = "Cumbres borrascosas",
        autor = "Emily Brontë",
        año_de_publicacion = Date.valueOf("1847-01-01"),
        genero = "Romance",
        isbn = "9781853260018",
        sinopsis = "Historia de amor y venganza en los páramos ingleses.",
                imagen_de_portada = R.drawable.cumbres_borrascosas
    ),
    Libro(
        id = 16,

        titulo = "El código Da Vinci",
        autor = "Dan Brown",
        año_de_publicacion = Date.valueOf("2003-01-01"),
        genero = "Thriller",
        isbn = "9780307474274",
        sinopsis = "Misterio y conspiración en torno a secretos religiosos en Europa.",
        imagen_de_portada = R.drawable.codigo_da_vinci
    ),
    Libro(
        id = 17,

        titulo = "El principito",
        autor = "Antoine de Saint-Exupéry",
        año_de_publicacion = Date.valueOf("1943-01-01"),
        genero = "Literatura infantil",
        isbn = "9780156012195",
        sinopsis = "Un pequeño príncipe narra sus aventuras y enseñanzas en el universo.",
        imagen_de_portada = R.drawable.el_principito
    ),
    Libro(
        id = 18,
        titulo = "La ladrona de libros",
        autor = "Markus Zusak",
        año_de_publicacion = Date.valueOf("2005-01-01"),
        genero = "Novela histórica",
        isbn = "9780375842207",
        sinopsis = "Una niña roba libros en la Alemania nazi para sobrevivir.",
        imagen_de_portada = R.drawable.la_ladrona_de_libros
    ),
    Libro(
        id = 19,
        titulo = "Siddhartha",
        autor = "Hermann Hesse",
        año_de_publicacion = Date.valueOf("1922-01-01"),
        genero = "Filosofía",
        isbn = "9780142437186",
        sinopsis = "Búsqueda espiritual y autoconocimiento en tiempos de Buda.",
        imagen_de_portada = R.drawable.siddhartha
    ),
    Libro(
        id = 20,
        titulo = "Crónica del pájaro que da cuerda al mundo",
        autor = "Haruki Murakami",
        año_de_publicacion = Date.valueOf("1994-01-01"),
        genero = "Realismo mágico",
        isbn = "9788432218025",
        sinopsis = "Compleja novela que mezcla lo real y lo fantástico en Japón.",
        imagen_de_portada = R.drawable.cronica_del_pajaro
    )
)
