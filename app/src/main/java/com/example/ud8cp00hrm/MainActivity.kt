package com.example.ud8cp00hrm

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.AutoCompleteTextView
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ud8cp00hrm.adapter.LibroAdapter
import com.example.ud8cp00hrm.dao.LibroDAO
import com.example.ud8cp00hrm.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: LibroAdapter
    private val libroDAO = LibroDAO()
    private var libros: List<Libro> = emptyList()
    private val titulosTemporales = mutableMapOf<Long, String>()
    private val eliminadosTemporales = mutableSetOf<Long>()

    private val detalleLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val mensaje = result.data?.getStringExtra("mensaje")
            if (!mensaje.isNullOrBlank()) {
                Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        adapter = LibroAdapter(
            onClickListener = { libro ->
                detalleLauncher.launch(
                    Intent(this, DetalleActivity::class.java).putExtra("libro", libro)
                )
            },
            onLongClickListener = { vista, libro -> mostrarMenuContextual(vista, libro) }
        )
        binding.rvFrutas.layoutManager = LinearLayoutManager(this)
        binding.rvFrutas.adapter = adapter

        configurarBuscador()

        actualizarLista()
        binding.swipeRefresh.setOnRefreshListener {
            actualizarLista()
            binding.swipeRefresh.isRefreshing = false
            Toast.makeText(this, R.string.lista_actualizada, Toast.LENGTH_SHORT).show()
        }
    }

    private fun configurarBuscador() {
        binding.searchView.isFocusable = true
        binding.searchView.isFocusableInTouchMode = true
        val campo = binding.searchView.findViewById<AutoCompleteTextView>(
            androidx.appcompat.R.id.search_src_text
        )
        campo.isFocusable = true
        campo.isFocusableInTouchMode = true
        campo.setOnClickListener {
            campo.requestFocus()
            val gestorTeclado = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            gestorTeclado.showSoftInput(campo, 0)
        }
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false

            override fun onQueryTextChange(newText: String?): Boolean {
                filtrarLibros(newText.orEmpty())
                return true
            }
        })
    }

    private fun actualizarLista() {
        libros = libroDAO.cargarLista(this)
            .filterNot { it.id in eliminadosTemporales }
            .map { libro ->
                titulosTemporales[libro.id]?.let { libro.copy(titulo = it) } ?: libro
            }
        filtrarLibros(binding.searchView.query.toString())
    }

    private fun filtrarLibros(texto: String) {
        adapter.submitList(
            if (texto.isBlank()) libros.toList()
            else libros.filter { it.titulo.contains(texto, ignoreCase = true) }
        )
    }

    private fun mostrarMenuContextual(vista: View, libro: Libro) {
        val popup = PopupMenu(this, vista)
        popup.menu.add(libro.titulo).isEnabled = false
        val eliminar = popup.menu.add(getString(R.string.eliminar_libro))
        val modificar = popup.menu.add(getString(R.string.modificar_titulo))
        popup.setOnMenuItemClickListener { item ->
            when (item) {
                eliminar -> {
                    confirmarEliminacion(libro)
                    true
                }

                modificar -> {
                    mostrarEditorTitulo(libro)
                    true
                }

                else -> false
            }
        }
        popup.show()
    }

    private fun confirmarEliminacion(libro: Libro) {
        AlertDialog.Builder(this)
            .setTitle(R.string.eliminar_libro)
            .setMessage(getString(R.string.confirmar_eliminacion, libro.titulo))
            .setPositiveButton(R.string.eliminar) { _, _ ->
                eliminadosTemporales += libro.id
                actualizarLista()
                Toast.makeText(
                    this, getString(R.string.libro_eliminado, libro.titulo), Toast.LENGTH_SHORT
                ).show()
            }
            .setNegativeButton(R.string.cancelar, null)
            .show()
    }

    private fun mostrarEditorTitulo(libro: Libro) {
        val campo = EditText(this).apply {
            setText(libro.titulo)
            setSelection(text.length)
            hint = getString(R.string.titulo)
        }
        AlertDialog.Builder(this)
            .setTitle(R.string.modificar_titulo)
            .setView(campo)
            .setPositiveButton(R.string.guardar) { _, _ ->
                val nuevoTitulo = campo.text.toString().trim()
                if (nuevoTitulo.isEmpty()) {
                    Toast.makeText(this, R.string.titulo_vacio, Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }
                titulosTemporales[libro.id] = nuevoTitulo
                actualizarLista()
                Toast.makeText(this, R.string.titulo_modificado, Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton(R.string.cancelar, null)
            .show()
    }
}
