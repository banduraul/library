package com.example.firebaseapp.main

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import com.example.firebaseapp.R
import com.google.firebase.auth.FirebaseAuth
import kotlin.system.exitProcess

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    override fun onBackPressed() {
        val navController = findNavController(R.id.fragment3)
        when(navController.currentDestination?.id) {
            R.id.librarianFragment -> {
                val navControllerLibrarian = findNavController(R.id.fragment)
                when(navControllerLibrarian.currentDestination?.id) {
                    R.id.addBookFragment -> {
                        navController.navigate(R.id.action_librarianFragment_to_loginFragment)
                        FirebaseAuth.getInstance().signOut()
                    }
                    else -> {
                        navControllerLibrarian.navigate(R.id.addBookFragment)
                    }
                }
            }
            R.id.studentFragment -> {
                val navControllerStudent = findNavController(R.id.fragment2)
                when(navControllerStudent.currentDestination?.id) {
                    R.id.borrowBookFragment -> {
                        navController.navigate(R.id.action_studentFragment_to_loginFragment)
                        FirebaseAuth.getInstance().signOut()
                    }
                    else -> {
                        navControllerStudent.navigate(R.id.borrowBookFragment)
                    }
                }
            }
            R.id.newAccountFragment -> {
                navController.navigate(R.id.action_newAccountFragment_to_loginFragment)
            }
            R.id.showCommentsFragment -> {
                navController.navigate(R.id.action_showCommentsFragment_to_studentFragment)
            }
            else -> {
                exitProcess(0)
            }
        }
    }
}