package com.example.firebaseapp.showStudents

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.lifecycle.*
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.firebaseapp.R
import com.example.firebaseapp.dataClasses.User
import com.example.firebaseapp.borrowedBooks.ShowBorrowedBooksActivity

class ShowStudentsActivity : AppCompatActivity(), /*StudentsAdapter.StudentsListClickListener,*/ LifecycleObserver {
    private lateinit var studentsRecyclerView: RecyclerView
    private lateinit var noStudentsTextView: TextView
    private lateinit var viewModel: StudentsViewModel
    private lateinit var studentListObserver: Observer<ArrayList<User>>
    private lateinit var adapter: StudentsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTitle(R.string.students)
        setContentView(R.layout.activity_show_students)

        lifecycle.addObserver(this)

        viewModel = ViewModelProvider(this).get(StudentsViewModel::class.java)

        studentsRecyclerView = findViewById(R.id.students_recyclerview)
        studentsRecyclerView.layoutManager = LinearLayoutManager(this)
        adapter = StudentsAdapter(/*this*/)
        studentsRecyclerView.adapter = adapter

        noStudentsTextView = findViewById(R.id.noStudentsTextView)
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    fun removeObservers() {
        viewModel.studentListLiveData.removeObserver(studentListObserver)
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    fun initObservers() {
        studentListObserver = Observer {
            adapter.setData(it)
            if (it.isEmpty()) {
                noStudentsTextView.visibility = View.VISIBLE
            } else {
                noStudentsTextView.visibility = View.INVISIBLE
            }
        }

        viewModel.studentListLiveData.observe(this, studentListObserver)
    }

//    override fun studentItemClicked(student: User) {
//        val intent = Intent(this, ShowBorrowedBooksActivity::class.java)
//        intent.putExtra("USER DATA", student.username)
//        startActivity(intent)
//    }
}