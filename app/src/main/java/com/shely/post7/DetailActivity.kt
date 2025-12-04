package com.shely.post7

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.shely.post7.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val book = intent.getParcelableExtra<Book>(EXTRA_BOOK)

        if (book != null) {
            // Set judul ActionBar
//            supportActionBar?.title = "Book Detail"

            Glide.with(this)
                .load(book.cover)
                .into(binding.imgDetailCover)

            binding.txtDetailTitle.text = book.title
            binding.txtDetailOriginal.text = book.originalTitle
            binding.txtDetailRelease.text = "${book.releaseDate}"
            binding.txtDetailDescription.text = book.description
            binding.txtDetailPages.text = "Pages: ${book.pages ?: "N/A"}"
        }
    }

    companion object {
        const val EXTRA_BOOK = "extra_book"
    }
}