package com.example.firebaseapp.student

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.ui.setupWithNavController
import com.example.firebaseapp.R
import com.example.firebaseapp.borrowedBooks.BorrowedBooksFragment
import com.example.firebaseapp.showStudents.ShowStudentsFragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.auth.FirebaseAuth

class StudentActivity : AppCompatActivity() {
    private lateinit var bottomNavigationView: BottomNavigationView
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTitle(R.string.student)
        setContentView(R.layout.activity_student)

        bottomNavigationView = findViewById(R.id.bottomNavigationView)
        navController = findNavController(R.id.fragment2)

        bottomNavigationView.setupWithNavController(navController)
    }

    override fun onBackPressed() {
        if (bottomNavigationView.selectedItemId == R.id.borrowedBooksFragment) {
            supportFragmentManager.popBackStack()
            bottomNavigationView.selectedItemId = R.id.borrowBookFragment
        } else {
            super.onBackPressed()
            FirebaseAuth.getInstance().signOut()
        }
    }
}