package com.example.firebaseapp.main

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import com.example.firebaseapp.R
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    override fun onBackPressed() {
        val navController = findNavController(R.id.fragment3)
        when(navController.currentDestination?.id) {
            R.id.librarianFragment -> {
                navController.navigate(R.id.action_librarianFragment_to_loginFragment)
                FirebaseAuth.getInstance().signOut()
            }
            R.id.studentFragment -> {
                navController.navigate(R.id.action_studentFragment_to_loginFragment)
                FirebaseAuth.getInstance().signOut()
            }
            R.id.newAccountFragment -> {
                navController.navigate(R.id.action_newAccountFragment_to_loginFragment)
            }
            R.id.showCommentsFragment -> {
                navController.navigate(R.id.action_showCommentsFragment_to_studentFragment)
            }
            else -> { super.onBackPressed() }
        }
    }
}