package com.example.firebaseapp.borrowedBooks

import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.*
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.firebaseapp.R
import com.example.firebaseapp.dataClasses.Book
import com.example.firebaseapp.dataClasses.Comment

lateinit var studentUsername: String

class ShowBorrowedBooksActivity : AppCompatActivity(), BorrowedBooksAdapter.BorrowedBooksListClickListener, LifecycleObserver {
    private lateinit var booksRecyclerView: RecyclerView
    private lateinit var viewModel: BorrowedBooksViewModel
    private lateinit var noBorrowedBooksTextView: TextView
    private lateinit var bookListObserver: Observer<ArrayList<Book>>
    private lateinit var commentObserver: Observer<Boolean>
    private lateinit var commentErrorObserver: Observer<String>
    private lateinit var adapter: BorrowedBooksAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        studentUsername = intent.extras?.get("USER DATA").toString()
        title = getString(R.string.students_borrowed_books, studentUsername)
        setContentView(R.layout.activity_show_borrowed_books)

        lifecycle.addObserver(this)

        viewModel = ViewModelProvider(this).get(BorrowedBooksViewModel::class.java)

        booksRecyclerView = findViewById(R.id.books_recyclerview)
        booksRecyclerView.layoutManager = LinearLayoutManager(this)
        adapter = BorrowedBooksAdapter(this)
        booksRecyclerView.adapter = adapter

        noBorrowedBooksTextView = findViewById(R.id.noBorrowedBooksTextView)
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    fun removeObservers() {
        viewModel.bookListLiveData.removeObserver(bookListObserver)
        viewModel.commentLiveData.removeObserver(commentObserver)
        viewModel.commentErrorLiveData.removeObserver(commentErrorObserver)
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    fun initObservers() {
        bookListObserver = Observer {
            adapter.setData(it)
            if (it.isEmpty()) {
                noBorrowedBooksTextView.visibility = View.VISIBLE
            } else {
                noBorrowedBooksTextView.visibility = View.INVISIBLE
            }
        }
        commentObserver = Observer {
            if (it) {
                Toast.makeText(this, "Comment added!", Toast.LENGTH_SHORT).show()
            }
        }
        commentErrorObserver = Observer {
            Toast.makeText(this, viewModel.commentErrorLiveData.value!!, Toast.LENGTH_SHORT).show()
        }

        viewModel.bookListLiveData.observe(this, bookListObserver)
        viewModel.commentLiveData.observe(this, commentObserver)
        viewModel.commentErrorLiveData.observe(this, commentErrorObserver)
    }

    override fun borrowedBookItemClicked(book: Book) {
        val commentEditText = EditText(this)
        commentEditText.inputType = InputType.TYPE_CLASS_TEXT
        val alertDialog = AlertDialog.Builder(this)
            .setTitle("What do you think about ${book.title} by ${book.author}?")
            .setView(commentEditText)
            .setPositiveButton(R.string.add_comment) { _, _ ->
                if (commentEditText.text.toString().trim() != "") {
                    val comment = Comment(studentUsername, commentEditText.text.toString().trim())
                    viewModel.addComment(book, comment)
                }
            }.create()

        alertDialog.show()
        alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            if (commentEditText.text.toString().trim() != "") {
                alertDialog.dismiss()
            } else {
                Toast.makeText(this, "The comment can't be empty!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}