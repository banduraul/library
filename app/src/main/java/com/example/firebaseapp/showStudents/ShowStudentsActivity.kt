package com.example.firebaseapp.showStudents

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.firebaseapp.R
import com.example.firebaseapp.dataClasses.User
import com.example.firebaseapp.borrowedBooks.ShowBorrowedBooks
import com.google.firebase.firestore.FirebaseFirestore

class ShowStudentsActivity : AppCompatActivity(), StudentsAdapter.StudentsListClickListener {
    private lateinit var firestore: FirebaseFirestore
    private lateinit var studentsRecyclerView: RecyclerView
    private lateinit var noStudentsTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setTitle(R.string.students)

        setContentView(R.layout.activity_show_students)

        studentsRecyclerView = findViewById(R.id.students_recyclerview)
        studentsRecyclerView.layoutManager = LinearLayoutManager(this)

        noStudentsTextView = findViewById(R.id.noStudentsTextView)

        firestore = FirebaseFirestore.getInstance()
        val studentList: ArrayList<User> = ArrayList()

        firestore.collection("users").whereEqualTo("student", true)
            .get().addOnSuccessListener { documents ->
                for (document in documents) {
                    val user = document.toObject(User::class.java)
                    studentList.add(user)
                }

                if (studentList.isEmpty()) {
                    noStudentsTextView.visibility = View.VISIBLE
                } else {
                    studentsRecyclerView.adapter = StudentsAdapter(studentList, this)
                }
            }
    }

    override fun studentItemClicked(student: User) {
        val intent = Intent(this, ShowBorrowedBooks::class.java)
        intent.putExtra("USER DATA", student.username)
        startActivity(intent)
    }
}