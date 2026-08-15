package com.anumhosen.markdownreader

import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.anumhosen.markdownreader.ui.MainScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enable edge-to-edge window layout
        WindowCompat.setDecorFitsSystemWindows(window, false)

        // Make status & navigation bar background transparent on API 26+
        window.statusBarColor = Color.TRANSPARENT
        window.navigationBarColor = Color.TRANSPARENT

        // Cutout support for display notches
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            window.attributes.layoutInDisplayCutoutMode =
                WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES
        }

        // Enable immersive sticky fullscreen mode by default
        setImmersiveFullscreen(true)

        setContent {
            MainScreen(
                onToggleFullscreen = { enable ->
                    setImmersiveFullscreen(enable)
                },
                onSetOrientation = { orientationMode ->
                    requestedOrientation = orientationMode
                }
            )
        }
    }

    /**
     * Toggles immersive sticky fullscreen mode.
     * Implements WindowInsetsControllerCompat, FLAG_FULLSCREEN, and legacy system flags
     * for API 26 (Android 8.0) compatibility, ensuring status bar is completely hidden.
     */
    fun setImmersiveFullscreen(enable: Boolean) {
        val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)

        if (enable) {
            // Explicitly set window FLAG_FULLSCREEN to hide status bar on API 26 ROMs
            window.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN)

            // Hide status and navigation bars
            windowInsetsController.hide(
                WindowInsetsCompat.Type.statusBars() or WindowInsetsCompat.Type.navigationBars()
            )
            windowInsetsController.systemBarsBehavior =
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE

            // Legacy API 26 flags to force layout to expand under status and navigation bar areas
            @Suppress("DEPRECATION")
            window.decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                    or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                    or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                    or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                    or View.SYSTEM_UI_FLAG_FULLSCREEN
                    or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
            )
        } else {
            window.clearFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN)

            windowInsetsController.show(
                WindowInsetsCompat.Type.statusBars() or WindowInsetsCompat.Type.navigationBars()
            )

            @Suppress("DEPRECATION")
            window.decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                    or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                    or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            )
        }
    }
}
