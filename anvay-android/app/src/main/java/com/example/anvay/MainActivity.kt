package com.example.anvay

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.anvay.theme.AnvayTheme
import com.example.anvay.theme.WarmIvory
import dagger.hilt.android.AndroidEntryPoint

/**
 * Single-activity host for Anvay.
 * All navigation is handled inside AnvayNavGraph via Navigation 3.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AnvayTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color    = WarmIvory
                ) {
                    AnvayNavGraph()
                }
            }
        }
    }
}
