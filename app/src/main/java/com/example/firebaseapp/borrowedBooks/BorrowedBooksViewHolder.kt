package com.example.firebaseapp.borrowedBooks

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.firebaseapp.R

class BorrowedBooksViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
    var bookPositionTextView: TextView = itemView.findViewById(R.id.bookNumber)
    var bookInfoTextView: TextView = itemView.findViewById(R.id.bookString)
}