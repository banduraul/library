package com.example.firebaseapp.borrowBook

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.*
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.firebaseapp.R
import com.example.firebaseapp.dataClasses.Book
import com.example.firebaseapp.showComments.ShowCommentsActivity

class BorrowBookActivity: AppCompatActivity(), BorrowBookAdapter.BooksListClickListener, LifecycleObserver {
    private lateinit var borrowBookRecyclerView: RecyclerView
    private lateinit var viewModel: BorrowBookViewModel
    private lateinit var bookListObserver: Observer<ArrayList<Book>>
    private lateinit var adapter: BorrowBookAdapter
    private lateinit var noBooksTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTitle(R.string.borrow_book)
        setContentView(R.layout.activity_borrow_book)

        lifecycle.addObserver(this)

        viewModel = ViewModelProvider(this).get(BorrowBookViewModel::class.java)

        borrowBookRecyclerView = findViewById(R.id.borrowBook_recyclerview)
        borrowBookRecyclerView.layoutManager = LinearLayoutManager(this)
        adapter = BorrowBookAdapter(this)
        borrowBookRecyclerView.adapter = adapter

        noBooksTextView = findViewById(R.id.noBooksTextView)
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    fun removeObservers() {
        viewModel.bookListLiveData.removeObserver(bookListObserver)
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    fun initObservers() {
        bookListObserver = Observer {
            adapter.setData(it)
            if (it.isEmpty()) {
                noBooksTextView.visibility = View.VISIBLE
            } else {
                noBooksTextView.visibility = View.INVISIBLE
            }
        }

        viewModel.bookListLiveData.observe(this, bookListObserver)
    }

    override fun bookItemClicked(book: Book) {
        val intent = Intent(this, ShowCommentsActivity::class.java)
        intent.putExtra("BOOK TITLE", book.title)
        intent.putExtra("BOOK AUTHOR", book.author)
        startActivity(intent)
    }
}