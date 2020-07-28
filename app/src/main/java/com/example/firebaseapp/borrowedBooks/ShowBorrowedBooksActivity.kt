package com.example.firebaseapp.borrowedBooks

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.*
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.firebaseapp.R
import com.example.firebaseapp.dataClasses.Book

lateinit var studentUsername: String
lateinit var noBorrowedBooksTextView: TextView

class ShowBorrowedBooksActivity : AppCompatActivity(), LifecycleObserver {
    private lateinit var booksRecyclerView: RecyclerView
    private lateinit var viewModel: BorrowedBooksViewModel
    private lateinit var bookListObserver: Observer<ArrayList<Book>>
    private lateinit var adapter: BorrowedBooksAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        studentUsername = intent.extras?.get("USER DATA").toString()
        title = getString(R.string.students_borrowed_books, studentUsername)
        setContentView(R.layout.activity_show_borrowed_books)

        lifecycle.addObserver(this)

        viewModel = ViewModelProvider(this).get(BorrowedBooksViewModel::class.java)

        viewModel.getBooks(studentUsername)

        booksRecyclerView = findViewById(R.id.books_recyclerview)
        booksRecyclerView.layoutManager = LinearLayoutManager(this)
        adapter = BorrowedBooksAdapter()
        booksRecyclerView.adapter = adapter

        noBorrowedBooksTextView = findViewById(R.id.noBorrowedBooksTextView)
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    fun removeObservers() {
        viewModel.bookListLiveData.removeObserver(bookListObserver)
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    fun initObservers() {
        bookListObserver = Observer {
            if (it.isEmpty()) {
                noBorrowedBooksTextView.visibility = View.VISIBLE
            } else {
                adapter.setData(it)
            }
        }

        viewModel.bookListLiveData.observe(this, bookListObserver)
    }
}