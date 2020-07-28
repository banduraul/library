package com.example.firebaseapp.borrowedBooks

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.firebaseapp.R
import com.example.firebaseapp.dataClasses.User
import com.google.firebase.firestore.FirebaseFirestore

class ShowBorrowedBooks : AppCompatActivity() {
    private lateinit var firestore: FirebaseFirestore
    private lateinit var booksRecyclerView: RecyclerView
    private lateinit var noBorrowedBooksTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val studentUsername = intent.extras?.get("USER DATA").toString()
        title = getString(R.string.students_borrowed_books, studentUsername)
        setContentView(R.layout.activity_show_borrowed_books)

        booksRecyclerView = findViewById(R.id.books_recyclerview)
        booksRecyclerView.layoutManager = LinearLayoutManager(this)

        noBorrowedBooksTextView = findViewById(R.id.noBorrowedBooksTextView)

        firestore = FirebaseFirestore.getInstance()


        firestore.collection("users").whereEqualTo("username", studentUsername)
            .get().addOnSuccessListener { documents ->
                for (document in documents) {
                    val user = document.toObject(User::class.java)
                    if (user.books!!.isEmpty()) {
                        noBorrowedBooksTextView.visibility = View.VISIBLE
                    } else {
                        booksRecyclerView.adapter = BorrowedBooksAdapter(user.books!!)
                    }
                }
            }
    }
}