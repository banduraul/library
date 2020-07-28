package com.example.firebaseapp.borrowedBooks

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.firebaseapp.dataClasses.Book
import com.example.firebaseapp.dataClasses.User
import com.google.firebase.firestore.FirebaseFirestore

class BorrowedBooksViewModel: ViewModel() {
    private lateinit var firestore: FirebaseFirestore
    val bookListLiveData = MutableLiveData<ArrayList<Book>>()

    fun getBooks(studentUsername: String) {
        firestore = FirebaseFirestore.getInstance()

        firestore.collection("users").whereEqualTo("username", studentUsername)
            .get().addOnSuccessListener { documents ->
                for (document in documents) {
                    val user = document.toObject(User::class.java)
                    bookListLiveData.postValue(user.books)
                }
            }
    }
}