package com.example.markdownreader

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.example.markdownreader.ui.MainScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configure Edge-to-Edge window fitting for API 26+
        WindowCompat.setDecorFitsSystemWindows(window, false)

        // Enable immersive sticky fullscreen mode by default
        setImmersiveFullscreen(true)

        setContent {
            MainScreen(
                onToggleFullscreen = { enable ->
                    setImmersiveFullscreen(enable)
                }
            )
        }
    }

    /**
     * Toggles immersive sticky fullscreen mode using WindowInsetsControllerCompat.
     * Supports API Level 26 (Android 8.0 Oreo) and above cleanly.
     *
     * @param enable True to hide status & navigation bars, false to show them.
     */
    fun setImmersiveFullscreen(enable: Boolean) {
        val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)
        if (enable) {
            windowInsetsController.hide(
                WindowInsetsCompat.Type.statusBars() or WindowInsetsCompat.Type.navigationBars()
            )
            windowInsetsController.systemBarsBehavior =
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        } else {
            windowInsetsController.show(
                WindowInsetsCompat.Type.statusBars() or WindowInsetsCompat.Type.navigationBars()
            )
        }
    }
}
