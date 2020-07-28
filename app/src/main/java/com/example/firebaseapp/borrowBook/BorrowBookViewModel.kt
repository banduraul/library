package com.example.firebaseapp.borrowBook

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.firebaseapp.dataClasses.Book
import com.google.firebase.firestore.FirebaseFirestore

class BorrowBookViewModel: ViewModel() {
    private lateinit var firestore: FirebaseFirestore
    val bookListLiveData = MutableLiveData<ArrayList<Book>>()

    private fun getBooks() {
        firestore = FirebaseFirestore.getInstance()
        val bookList: ArrayList<Book> = ArrayList()

        firestore.collection("books").whereEqualTo("borrowed", false)
            .get().addOnSuccessListener { documents ->
                for (document in documents) {
                    val book = document.toObject(Book::class.java)
                    bookList.add(book)
                }
                bookListLiveData.postValue(bookList)
            }
    }

    init {
        getBooks()
    }
}