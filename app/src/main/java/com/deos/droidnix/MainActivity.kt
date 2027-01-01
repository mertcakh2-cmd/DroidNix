package com.deos.droidnix

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import com.deos.droidnix.ui.DroidNixApp
import com.deos.droidnix.ui.theme.DroidNixTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent { DroidNixTheme { DroidNixApp() } }
    }
}
