package com.example.firebaseapp.addBook

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.firebaseapp.dataClasses.Book
import com.google.firebase.firestore.FirebaseFirestore

class AddBookViewModel: ViewModel() {
    val bookTitleLiveData = MutableLiveData<String>()
    val bookAuthorLiveData = MutableLiveData<String>()
    val responseStatusLiveData = MutableLiveData<Boolean>()
    val responseErrorMessageLiveData = MutableLiveData<String>()

    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()

    fun addNewBook() {
        firestore.collection("books").whereEqualTo("title", bookTitleLiveData.value!!).whereEqualTo("author", bookAuthorLiveData.value!!)
            .get().addOnSuccessListener { querySnapshot ->
                if (querySnapshot.isEmpty) {
                    val book = Book(
                        bookTitleLiveData.value!!,
                        bookAuthorLiveData.value!!
                    )
                    firestore.collection("books").document(book.title!!).set(book)
                        .addOnCompleteListener { collectionTask ->
                            if (collectionTask.isSuccessful) {
                                responseStatusLiveData.postValue(true)
                            } else {
                                responseStatusLiveData.postValue(false)
                                collectionTask.exception?.let { responseErrorMessageLiveData.postValue(it.localizedMessage) }
                            }
                        }
                } else {
                    responseStatusLiveData.postValue(false)
                    responseErrorMessageLiveData.value = "This book already exists!"
                }
            }
    }
}