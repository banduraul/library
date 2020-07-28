package com.example.firebaseapp.borrowedBooks

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.firebaseapp.dataClasses.Book
import com.example.firebaseapp.R

class BorrowedBooksAdapter : RecyclerView.Adapter<BorrowedBooksViewHolder>() {
    private val books: ArrayList<Book> = ArrayList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BorrowedBooksViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.books_view_holder, parent, false)
        return BorrowedBooksViewHolder(view)
    }

    override fun getItemCount(): Int {
        return books.size
    }

    override fun onBindViewHolder(holder: BorrowedBooksViewHolder, position: Int) {
        holder.bookPositionTextView.text = (position + 1).toString()
        val text = "${books[position].title} by ${books[position].author}"
        holder.bookInfoTextView.text = text
    }

    fun setData(bookList: ArrayList<Book>) {
        books.clear()
        books.addAll(bookList)
        notifyDataSetChanged()
    }
}