package com.example.firebaseapp.addBook

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.*
import com.example.firebaseapp.R
import com.example.firebaseapp.databinding.ActivityAddBookBinding

class AddBookActivity : AppCompatActivity(), LifecycleObserver {
    private lateinit var viewModel: AddBookViewModel
    private lateinit var binding: ActivityAddBookBinding
    private lateinit var bookTitleObserver: Observer<String>
    private lateinit var bookAuthorObserver: Observer<String>
    private lateinit var statusObserver: Observer<Boolean>
    private lateinit var errorObserver: Observer<String>
    private var bookTitleFlag = false
    private var bookAuthorFlag = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTitle(R.string.add_book)

        lifecycle.addObserver(this)

        viewModel = ViewModelProvider(this).get(AddBookViewModel::class.java)

        binding = DataBindingUtil.setContentView(this, R.layout.activity_add_book)
        binding.viewModel = viewModel
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    fun removeObservers() {
        viewModel.bookTitleLiveData.removeObserver(bookTitleObserver)
        viewModel.bookAuthorLiveData.removeObserver(bookAuthorObserver)
        viewModel.responseStatusLiveData.removeObserver(statusObserver)
        viewModel.responseErrorMessageLiveData.removeObserver(errorObserver)
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    fun initObservers() {
        bookTitleObserver = Observer { bookTitleFlag = it != "" }
        bookAuthorObserver = Observer { bookAuthorFlag = it != "" }
        statusObserver = Observer {
            if (it) {
                onBackPressed()
            }
        }
        errorObserver = Observer { Toast.makeText(this, viewModel.responseErrorMessageLiveData.value!!, Toast.LENGTH_SHORT).show() }

        viewModel.bookTitleLiveData.observe(this, bookTitleObserver)
        viewModel.bookAuthorLiveData.observe(this, bookAuthorObserver)
        viewModel.responseStatusLiveData.observe(this, statusObserver)
        viewModel.responseErrorMessageLiveData.observe(this, errorObserver)
    }

    fun onAddBookClick(view: View) {
        if (bookTitleFlag && bookAuthorFlag) {
            viewModel.addNewBook()
        } else {
            Toast.makeText(this, "All fields are mandatory!", Toast.LENGTH_SHORT).show()
        }
    }
}