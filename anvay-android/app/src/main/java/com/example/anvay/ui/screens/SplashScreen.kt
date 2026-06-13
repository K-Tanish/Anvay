package com.example.anvay.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.anvay.data.prefs.UserPreferences
import com.example.anvay.theme.DeepMaroon
import com.example.anvay.theme.DisplayStyle
import com.example.anvay.theme.TerracottaGold
import com.example.anvay.theme.WarmIvory
import com.example.anvay.ui.components.SparkGlyph
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val userPrefs: UserPreferences
) : ViewModel() {
    suspend fun hasOnboarded(): Boolean {
        return userPrefs.hasOnboarded.first()
    }
}

@Composable
fun SplashScreen(
    onNavigateToHome: () -> Unit,
    onNavigateToOnboarding: () -> Unit,
    viewModel: SplashViewModel = hiltViewModel()
) {
    val alphaAnim = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        // Fade in logo
        alphaAnim.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 800)
        )
        
        // Wait a beat
        delay(1000)
        
        // Decide route
        val hasOnboarded = viewModel.hasOnboarded()
        if (hasOnboarded) {
            onNavigateToHome()
        } else {
            onNavigateToOnboarding()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmIvory),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.alpha(alphaAnim.value)
        ) {
            Text(
                text  = "Anvay",
                style = DisplayStyle,
                color = DeepMaroon
            )
            Spacer(modifier = Modifier.width(8.dp))
            SparkGlyph(size = 14.dp, color = TerracottaGold)
        }
    }
}
