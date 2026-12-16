package com.example.ud8cp00hrm.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.example.ud8cp00hrm.Libro
import com.example.ud8cp00hrm.databinding.ItemLibroBinding

class LibroAdapter(
    private val onClickListener: (Libro) -> Unit,
    private val onLongClickListener: (View, Libro) -> Unit,
) : ListAdapter<Libro, LibroViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LibroViewHolder {
        val binding = ItemLibroBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return LibroViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LibroViewHolder, position: Int) {
        holder.render(getItem(position), onClickListener, onLongClickListener)
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Libro>() {
            override fun areItemsTheSame(oldItem: Libro, newItem: Libro): Boolean =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: Libro, newItem: Libro): Boolean =
                oldItem == newItem
        }
    }
}
