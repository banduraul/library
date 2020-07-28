package com.example.firebaseapp.student

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.firebaseapp.dataClasses.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class StudentViewModel: ViewModel() {
    private lateinit var firestore: FirebaseFirestore
    val studentLiveData = MutableLiveData<User>()

    fun getStudent() {
        firestore = FirebaseFirestore.getInstance()
        val userUid = FirebaseAuth.getInstance().currentUser!!.uid
        firestore.collection("users").document(userUid)
            .get().addOnSuccessListener { documentSnapshot ->
                val user = documentSnapshot.toObject(User::class.java)!!
                studentLiveData.postValue(user)
            }
    }

    init {
        getStudent()
    }
}