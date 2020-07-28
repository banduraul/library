package com.example.firebaseapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.firebaseapp.borrowBook.BorrowBookActivity
import com.example.firebaseapp.borrowedBooks.ShowBorrowedBooksActivity
import com.example.firebaseapp.dataClasses.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class StudentActivity : AppCompatActivity() {
    private lateinit var borrowBookBtn: Button
    private lateinit var showBorrowedBooksBtn: Button
    private lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setTitle(R.string.student)

        setContentView(R.layout.activity_student)

        borrowBookBtn = findViewById(R.id.buttonBorrowBook)
        showBorrowedBooksBtn = findViewById(R.id.buttonShowBorrowedBooks)

        firestore = FirebaseFirestore.getInstance()
        val userUid = FirebaseAuth.getInstance().currentUser!!.uid
        firestore.collection("users").document(userUid)
            .get().addOnSuccessListener { documentSnapshot ->
                val user = documentSnapshot.toObject(User::class.java)

                borrowBookBtn.setOnClickListener { startActivity(Intent(this, BorrowBookActivity::class.java)) }

                showBorrowedBooksBtn.setOnClickListener {
                    val intent = Intent(this, ShowBorrowedBooksActivity::class.java)
                    intent.putExtra("USER DATA", user?.username)
                    startActivity(intent)
                }
            }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        FirebaseAuth.getInstance().signOut()
    }
}