package com.example.trustapp


import LoadingScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.runtime.*

import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DonationApp()
        }
    }
}

@Composable
fun DonationApp() {
    var showLoading by remember { mutableStateOf(true) }

    // Simulate loading for 3 seconds
    LaunchedEffect(Unit) {
        delay(3000)
        showLoading = false
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        if (showLoading) {
            LoadingScreen() // ✅ your loading screen
        } else {
            MainContent()   // ✅ replace with your home screen
        }
    }
}

@Composable
fun MainContent() {
    Text(
        text = "Welcome to Seevam Donation App!",
        style = MaterialTheme.typography.headlineMedium
    )
}



