package com.naufal.post8

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.naufal.post8.databinding.ItemBookBinding

class BookAdapter(
    private val books: List<Book>,
    private val listener: OnItemClickListener
) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    interface OnItemClickListener {
        fun onEditClick(book: Book)
        fun onDeleteClick(book: Book)
        fun onTaskCompletionChanged(book: Book, isDone: Boolean)
    }

    inner class BookViewHolder(private val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book){
            binding.tvTitle.text = book.title
            binding.tvRelease.text = book.releaseDate

            binding.cbTask.setOnCheckedChangeListener(null)
            binding.cbTask.isChecked = book.isCompleted

            if (book.isCompleted) {

                binding.tvTitle.alpha = 0.5f
                binding.tvDescription.alpha = 0.5f
                binding.tvRelease.alpha = 0.5f
                binding.tvTitle.paintFlags = binding.tvTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            } else {

                binding.tvTitle.alpha = 1.0f
                binding.tvDescription.alpha = 1.0f
                binding.tvRelease.alpha = 1.0f
                binding.tvTitle.paintFlags = binding.tvTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }

            if (book.description.isNullOrEmpty()) {
                binding.tvDescription.visibility = View.GONE
            } else {
                binding.tvDescription.visibility = View.VISIBLE
                binding.tvDescription.text = book.description
            }

            // 1. Klik Checkbox
            binding.cbTask.setOnCheckedChangeListener { _, isChecked ->
                book.isCompleted = isChecked
                listener.onTaskCompletionChanged(book, isChecked)
            }

            // 2. Klik Kartu (untuk Edit)
            binding.root.setOnClickListener {
                listener.onEditClick(book)
            }

            // 3. Klik Sampah (untuk Hapus)
            binding.btnDelete.setOnClickListener {
                listener.onDeleteClick(book)
            }
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BookViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = books[position]
        holder.bind(book)
    }

    override fun getItemCount() = books.size
}