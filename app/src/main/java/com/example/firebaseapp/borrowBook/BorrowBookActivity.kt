package com.example.firebaseapp.borrowBook

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.firebaseapp.R
import com.example.firebaseapp.dataClasses.Book
import com.google.firebase.firestore.FirebaseFirestore

lateinit var noBooksTextView: TextView

class BorrowBookActivity : AppCompatActivity() {
    private lateinit var firestore: FirebaseFirestore
    private lateinit var borrowBookRecyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTitle(R.string.borrow_book)
        setContentView(R.layout.activity_borrow_book)

        borrowBookRecyclerView = findViewById(R.id.borrowBook_recyclerview)
        borrowBookRecyclerView.layoutManager = LinearLayoutManager(this)

        noBooksTextView = findViewById(R.id.noBooksTextView)

        firestore = FirebaseFirestore.getInstance()
        val bookList: ArrayList<Book> = ArrayList()

        firestore.collection("books").whereEqualTo("borrowed", false)
            .get().addOnSuccessListener { documents ->
                for (document in documents) {
                    val book = document.toObject(Book::class.java)
                    bookList.add(book)
                }

                if (bookList.isEmpty()) {
                    noBooksTextView.visibility = View.VISIBLE
                } else {
                    borrowBookRecyclerView.adapter = BorrowBookAdapter(bookList)
                }
            }
    }
}