package com.example.firebaseapp.student

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.*
import com.example.firebaseapp.R
import com.example.firebaseapp.borrowBook.BorrowBookActivity
import com.example.firebaseapp.borrowedBooks.ShowBorrowedBooksActivity
import com.example.firebaseapp.dataClasses.User
import com.google.firebase.auth.FirebaseAuth

class StudentActivity : AppCompatActivity(), LifecycleObserver {
    private lateinit var borrowBookBtn: Button
    private lateinit var showBorrowedBooksBtn: Button
    private lateinit var viewModel: StudentViewModel
    private lateinit var studentObserver: Observer<User>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTitle(R.string.student)
        setContentView(R.layout.activity_student)

        lifecycle.addObserver(this)

        viewModel = ViewModelProvider(this).get(StudentViewModel::class.java)

        borrowBookBtn = findViewById(R.id.buttonBorrowBook)
        showBorrowedBooksBtn = findViewById(R.id.buttonShowBorrowedBooks)

        borrowBookBtn.setOnClickListener { startActivity(Intent(this, BorrowBookActivity::class.java)) }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    fun removeObservers() {
        viewModel.studentLiveData.removeObserver(studentObserver)
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    fun initObservers() {
        studentObserver = Observer { user ->
            showBorrowedBooksBtn.setOnClickListener {
                val intent = Intent(this, ShowBorrowedBooksActivity::class.java)
                intent.putExtra("USER DATA", user.username!!)
                startActivity(intent)
            }
        }

        viewModel.studentLiveData.observe(this, studentObserver)
    }

    override fun onBackPressed() {
        super.onBackPressed()
        FirebaseAuth.getInstance().signOut()
    }
}