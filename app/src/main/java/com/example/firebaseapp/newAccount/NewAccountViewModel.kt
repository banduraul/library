package com.example.firebaseapp.newAccount

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.firebaseapp.dataClasses.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class NewAccountViewModel: ViewModel() {
    val userNameLiveData = MutableLiveData<String>()
    val emailLiveData = MutableLiveData<String>()
    val passwordLiveData = MutableLiveData<String>()
    val isStudentLiveData = MutableLiveData<Boolean>(false)
    val responseStatusLiveData = MutableLiveData<Boolean>()
    val responseErrorMessageLiveData = MutableLiveData<String>()

    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    private val firebaseAuth: FirebaseAuth = FirebaseAuth.getInstance()

    fun addNewUser() {
        firestore.collection("users").whereEqualTo("username", userNameLiveData.value!!)
            .get().addOnSuccessListener { querySnapshot ->
                if (querySnapshot.isEmpty) {
                    firebaseAuth.createUserWithEmailAndPassword(emailLiveData.value!!, passwordLiveData.value!!).addOnCompleteListener { authTask ->
                        if (authTask.isSuccessful) {
                            if (authTask.result != null && authTask.result!!.user != null) {
                                val user =
                                    User(
                                        username = userNameLiveData.value!!.trim(),
                                        email = emailLiveData.value!!.trim(),
                                        password = passwordLiveData.value!!.trim(),
                                        student = isStudentLiveData.value!!,
                                        books = if (isStudentLiveData.value!!) ArrayList() else null
                                    )
                                val userId = authTask.result!!.user!!.uid

                                firestore.collection("users").document(userId).set(user)
                                    .addOnCompleteListener { collectionTask ->
                                        if (collectionTask.isSuccessful) {
                                            responseStatusLiveData.postValue(true)
                                        } else {
                                            responseStatusLiveData.postValue(false)
                                            collectionTask.exception?.let { responseErrorMessageLiveData.postValue(it.localizedMessage) }
                                        }
                                    }
                            }
                        } else {
                            responseStatusLiveData.postValue(false)
                            authTask.exception?.let { responseErrorMessageLiveData.postValue(it.localizedMessage) }
                        }
                    }
                } else {
                    responseStatusLiveData.postValue(false)
                    responseErrorMessageLiveData.postValue("A user with this username already exists!")
                }
            }
    }

//    init {
////        firestore.collection("users").document("Raul").update("password", "zxy7fixbest").addOnCompleteListener {
////            if (it.isSuccessful) {
////                Log.d("Success!!", "Data retrieved")
////            } else {
////                Log.d("Error!!!", "Data not retrieved")
////            }
////        }
////    }
}