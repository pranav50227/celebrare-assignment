package com.example.celebrareassignment

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.celebrareassignment.Splash.SplashScreen
import kotlinx.coroutines.delay

@Composable
fun AppWithSplash() {
    var showSplash by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        delay(3000) // Show splash for 3 seconds
        showSplash = false
    }

    if (showSplash) {
        SplashScreen()
    } else {
        TextCanvasEditor()
    }
}