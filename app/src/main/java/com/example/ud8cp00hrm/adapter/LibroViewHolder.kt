package com.example.ud8cp00hrm.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.ud8cp00hrm.Libro
import com.example.ud8cp00hrm.R
import com.example.ud8cp00hrm.databinding.ItemLibroBinding

class LibroViewHolder(private val binding: ItemLibroBinding) : ViewHolder(binding.root) {

    fun render(
        libro: Libro,
        onClickListener: (Libro) -> Unit,
        onLongClickListener: (View, Libro) -> Unit,
    ) {
        binding.tvLibroTitulo.text = libro.titulo
        Glide.with(binding.ivLibro)
            .load(libro.imagen_de_portada)
            .fitCenter()
            .placeholder(R.drawable.ic_libro_placeholder)
            .error(R.drawable.ic_libro_error)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(binding.ivLibro)
        binding.root.setOnClickListener {
            onClickListener(libro)
        }
        binding.root.setOnLongClickListener { vista ->
            onLongClickListener(vista, libro)
            true
        }
    }
}
