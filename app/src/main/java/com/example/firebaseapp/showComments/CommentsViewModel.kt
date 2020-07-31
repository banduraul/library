package com.example.firebaseapp.showComments

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.firebaseapp.dataClasses.Comment
import com.example.firebaseapp.dataClasses.ListOfComments
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.FirebaseFirestore

class CommentsViewModel: ViewModel() {
    private lateinit var firestore: FirebaseFirestore
    val commentListLiveData = MutableLiveData<ArrayList<Comment>>(ArrayList())

    private fun addCommentLiveListener() {
        firestore = FirebaseFirestore.getInstance()
        firestore.collection("comments").addSnapshotListener { value, error ->
            if (error != null) {
                Log.w("COMMENTS_DATA_ERROR", error.localizedMessage!!)
            }
            value?.let {
                val commentList = ArrayList<Comment>()
                for (dc in it.documentChanges) {
                    when (dc.type) {
                        DocumentChange.Type.ADDED -> if (dc.document.id == bookTitle){
                            val comments = dc.document.toObject(ListOfComments::class.java)
                            commentList.addAll(comments.comments)
                        }
                        DocumentChange.Type.MODIFIED -> if (dc.document.id == bookTitle){
                            val comments = dc.document.toObject(ListOfComments::class.java)
                            commentList.addAll(comments.comments)
                        }
                        DocumentChange.Type.REMOVED -> Log.d("BOOK_REMOVED", dc.document.toString())
                    }
                }
                commentListLiveData.postValue(commentList)
            }
        }
    }

    init {
        addCommentLiveListener()
    }
}