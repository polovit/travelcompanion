package com.example.travelcompanion

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.travelcompanion.R
import com.example.travelcompanion.ui.*
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        // Carica TripsFragment all'avvio
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, HomeFragment())
                .commit()
        }

    }}