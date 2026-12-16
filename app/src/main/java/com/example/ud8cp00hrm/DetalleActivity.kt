package com.example.ud8cp00hrm

import android.annotation.SuppressLint
import android.app.Activity.RESULT_OK
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.MenuItem
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.ud8cp00hrm.databinding.ActivityDetalleBinding

class DetalleActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetalleBinding
    private var libro: Libro? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val libroActual = libroDelIntent() ?: return
        libro = libroActual

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = libroActual.titulo
        binding.tvDetalle.text = libroActual.titulo
        binding.tvAutor.text = getString(R.string.autor,libroActual.autor)
        binding.tvAOPublicacion.text =getString(R.string.añopublicacion,libroActual.año_de_publicacion)
        binding.tvGenero.text = getString(R.string.genero,libroActual.genero)
        binding.tvIsbn.text = getString(R.string.isbn,libroActual.isbn)
        binding.tvSinopsis.text = getString(R.string.sinopsis,libroActual.sinopsis)
        Glide.with(binding.ivLibroElegida)
            .load(libroActual.imagen_de_portada)
            .fitCenter()
            .placeholder(R.drawable.ic_libro_placeholder)
            .error(R.drawable.ic_libro_error)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(binding.ivLibroElegida)
        binding.btnVolver.setOnClickListener {
            devolverResultado(libroActual)
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                devolverResultado(libroActual)
            }
        })
    }

    @Suppress("DEPRECATION")
    private fun libroDelIntent(): Libro? =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("libro", Libro::class.java)
        } else {
            intent.getSerializableExtra("libro") as? Libro
        }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            devolverResultado(libro)
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    @SuppressLint("StringFormatInvalid")
    private fun devolverResultado(libro: Libro?) {
        if (libro == null) {
            finish()
            return
        }
        setResult(
            RESULT_OK,
            Intent().putExtra("mensaje", getString(R.string.buscar, libro.titulo))
        )
        finish()
    }
}
