package com.example.firebaseapp.showStudents

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.firebaseapp.dataClasses.User
import com.google.firebase.firestore.FirebaseFirestore

class StudentsViewModel: ViewModel() {
    private lateinit var firestore: FirebaseFirestore
    val studentListLiveData = MutableLiveData<ArrayList<User>>()

    private fun getStudents() {
        firestore = FirebaseFirestore.getInstance()
        val studentList: ArrayList<User> = ArrayList()

        firestore.collection("users").whereEqualTo("student", true)
            .get().addOnSuccessListener { documents ->
                for (document in documents) {
                    val user = document.toObject(User::class.java)
                    studentList.add(user)
                }
                studentListLiveData.postValue(studentList)
            }
    }

    init {
        getStudents()
    }
}