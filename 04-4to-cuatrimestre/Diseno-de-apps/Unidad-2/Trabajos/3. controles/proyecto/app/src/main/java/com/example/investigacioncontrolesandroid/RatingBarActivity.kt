package com.example.investigacioncontrolesandroid

import android.os.Bundle
import android.widget.RatingBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RatingBarActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rating_bar)

        // Referencias al RatingBar y TextView
        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        val tvRating = findViewById<TextView>(R.id.tv_rating)

        // Listener para manejar los cambios en el RatingBar
        ratingBar.setOnRatingBarChangeListener { _, rating, _ ->
            tvRating.text = "Tu calificación es: $rating"
        }

    }
}