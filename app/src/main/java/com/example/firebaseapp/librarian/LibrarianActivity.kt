package com.example.firebaseapp.librarian

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.ui.setupWithNavController
import com.example.firebaseapp.R
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.auth.FirebaseAuth

class LibrarianActivity : AppCompatActivity() {
    private lateinit var bottomNavigationView: BottomNavigationView
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_librarian)
        setTitle(R.string.librarian)

        bottomNavigationView = findViewById(R.id.bottomNavigationView)
        navController = findNavController(R.id.fragment)

        bottomNavigationView.setupWithNavController(navController)
    }

    override fun onBackPressed() {
        if (bottomNavigationView.selectedItemId == R.id.showStudentsFragment) {
            supportFragmentManager.popBackStack()
            bottomNavigationView.selectedItemId = R.id.addBookFragment
        } else {
            super.onBackPressed()
            FirebaseAuth.getInstance().signOut()
        }
    }
}