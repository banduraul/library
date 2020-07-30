package com.example.firebaseapp.showComments

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.firebaseapp.R

class ShowCommentsActivity : AppCompatActivity() {
    private lateinit var bookTitle: String
    private lateinit var bookAuthor: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        bookTitle = intent.extras?.get("BOOK TITLE").toString()
        bookAuthor = intent.extras?.get("BOOK AUTHOR").toString()
        title = getString(R.string.comments, bookTitle, bookAuthor)
        setContentView(R.layout.activity_show_comments)
    }
}