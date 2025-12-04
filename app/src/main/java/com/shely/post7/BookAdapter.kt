package com.shely.post7

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide // Import Glide
import com.shely.post7.databinding.ItemBookBinding

class BookAdapter(
    private var list: List<Book>,
    private val onItemClick: (Book) -> Unit // Tambahkan callback klik
) :
    RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): ViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int,
    ) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size

    inner class ViewHolder(val binding: ItemBookBinding)
        : RecyclerView.ViewHolder(binding.root){
        fun bind(book: Book){
            binding.txtTitle.text = book.title
            binding.txtReleaseDate.text = book.releaseDate // Update untuk tanggal rilis

            Glide.with(binding.root.context)
                .load(book.cover)
                .into(binding.imgCover)

            binding.root.setOnClickListener {
                onItemClick(book)
            }
        }
    }
}