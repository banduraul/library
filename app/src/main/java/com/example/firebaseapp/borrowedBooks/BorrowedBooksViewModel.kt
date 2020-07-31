package com.example.firebaseapp.borrowedBooks

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.firebaseapp.dataClasses.Book
import com.example.firebaseapp.dataClasses.Comment
import com.example.firebaseapp.dataClasses.ListOfComments
import com.example.firebaseapp.dataClasses.User
import com.google.firebase.firestore.FirebaseFirestore

class BorrowedBooksViewModel: ViewModel() {
    private lateinit var firestore: FirebaseFirestore
    val bookListLiveData = MutableLiveData<ArrayList<Book>>()
    val commentLiveData = MutableLiveData<Boolean>()
    val commentErrorLiveData = MutableLiveData<String>()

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

    fun addComment(book: Book, comment: Comment) {
        firestore = FirebaseFirestore.getInstance()

        firestore.collection("comments").document(book.title!!).get().addOnCompleteListener { task ->
            if (task.isSuccessful) {
                task.result?.let { documentSnapshot ->
                    val comments = documentSnapshot.toObject(ListOfComments::class.java)
                    comments?.let { listOfComments ->
                        listOfComments.comments.add(comment)
                        firestore.collection("comments").document(book.title).update("comments", listOfComments.comments).addOnCompleteListener { querySnapshot ->
                            if (querySnapshot.isSuccessful) {
                                commentLiveData.postValue(true)
                            } else {
                                commentLiveData.postValue(false)
                                querySnapshot.exception?.let { commentErrorLiveData.postValue(it.localizedMessage) }
                            }
                        }
                    }
                }
            } else {
                commentLiveData.postValue(false)
                task.exception?.let { commentErrorLiveData.postValue(it.localizedMessage) }
            }
        }
    }
}