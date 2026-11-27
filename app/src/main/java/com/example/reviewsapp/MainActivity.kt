package com.example.reviewsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.reviewsapp.ui.navigation.ReviewNavHost
import com.example.reviewsapp.ui.theme.ReviewsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReviewsAppTheme {
                ReviewNavHost()
            }
        }
    }
}