package com.example.firebaseapp.showComments

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.lifecycle.*
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.firebaseapp.R
import com.example.firebaseapp.dataClasses.Comment

lateinit var bookTitle: String

class ShowCommentsActivity : AppCompatActivity(), LifecycleObserver {
    private lateinit var bookAuthor: String
    private lateinit var viewModel: CommentsViewModel
    private lateinit var commentListObserver: Observer<ArrayList<Comment>>
    private lateinit var adapter: CommentsAdapter
    private lateinit var noCommentsTextView: TextView
    private lateinit var commentsRecyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        bookTitle = intent.extras?.get("BOOK TITLE").toString()
        bookAuthor = intent.extras?.get("BOOK AUTHOR").toString()
        title = getString(R.string.comments, bookTitle, bookAuthor)
        setContentView(R.layout.activity_show_comments)

        lifecycle.addObserver(this)

        viewModel = ViewModelProvider(this).get(CommentsViewModel::class.java)

        commentsRecyclerView = findViewById(R.id.comments_recyclerview)
        commentsRecyclerView.layoutManager = LinearLayoutManager(this)
        adapter = CommentsAdapter()
        commentsRecyclerView.adapter = adapter

        noCommentsTextView = findViewById(R.id.noCommentsTextView)
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    fun removeObservers() {
        viewModel.commentListLiveData.removeObserver(commentListObserver)
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    fun initObservers() {
        commentListObserver = Observer {
            adapter.setData(it)
            if (it.isEmpty()) {
                noCommentsTextView.visibility = View.VISIBLE
            } else {
                noCommentsTextView.visibility = View.INVISIBLE
            }
        }

        viewModel.commentListLiveData.observe(this, commentListObserver)
    }
}