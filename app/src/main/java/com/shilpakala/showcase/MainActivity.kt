package com.shilpakala.showcase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

/**
 * Single-activity entry point for Shilpa-Kala Showcase.
 *
 * Uses edge-to-edge rendering for a premium, immersive gallery feel.
 * All screen management is handled by Jetpack Compose Navigation.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShilpaKalaApp()
        }
    }
}
