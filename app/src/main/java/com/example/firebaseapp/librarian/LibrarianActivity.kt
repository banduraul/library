package com.example.firebaseapp.librarian

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import com.example.firebaseapp.R
import com.example.firebaseapp.addBook.AddBookActivity
import com.example.firebaseapp.showStudents.ShowStudentsActivity
import com.google.firebase.auth.FirebaseAuth

class LibrarianActivity : AppCompatActivity() {
    private lateinit var addBookBtn: Button
    private lateinit var showStudentsBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setTitle(R.string.librarian)

        setContentView(R.layout.activity_bibliotecar)

        addBookBtn = findViewById(R.id.buttonAddBook)
        showStudentsBtn = findViewById(R.id.buttonShowStudents)

        addBookBtn.setOnClickListener { startActivity(Intent(this, AddBookActivity::class.java)) }
        showStudentsBtn.setOnClickListener { startActivity(Intent(this, ShowStudentsActivity::class.java)) }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        FirebaseAuth.getInstance().signOut()
    }
}