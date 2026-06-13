package com.example.anvay.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.anvay.data.prefs.UserPreferences
import com.example.anvay.theme.*
import com.example.anvay.ui.components.AnvayButtonPrimary
import com.example.anvay.ui.components.AnvayInput
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val userPrefs: UserPreferences
) : ViewModel() {
    fun finishOnboarding(name: String, onComplete: () -> Unit) {
        viewModelScope.launch {
            userPrefs.completeOnboarding(name)
            onComplete()
        }
    }
}

@Composable
fun OnboardingScreen(
    onNavigateToHome: () -> Unit,
    viewModel: OnboardingViewModel = hiltViewModel()
) {
    var currentStep by remember { mutableStateOf(0) }
    var name by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmIvory)
            .windowInsetsPadding(WindowInsets.systemBars)
            .padding(24.dp)
    ) {
        AnimatedContent(
            targetState = currentStep,
            transitionSpec = {
                slideInHorizontally { width -> width } + fadeIn() togetherWith
                        slideOutHorizontally { width -> -width } + fadeOut()
            },
            modifier = Modifier.align(Alignment.Center)
        ) { step ->
            when (step) {
                0 -> WelcomeStep { currentStep = 1 }
                1 -> NameStep(name = name, onNameChange = { name = it }) { currentStep = 2 }
                2 -> ReadyStep(name = name) {
                    viewModel.finishOnboarding(name, onNavigateToHome)
                }
            }
        }
    }
}

@Composable
private fun WelcomeStep(onNext: () -> Unit) {
    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.Start,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "Welcome to Anvay",
            style = H1Style,
            color = DeepMaroon
        )
        Text(
            text = "Effortless recall, perfectly retained. Your memories, always within reach.",
            style = BodyStyle,
            color = ForegroundMuted
        )
        AnvayButtonPrimary(label = "Continue", onClick = onNext)
    }
}

@Composable
private fun NameStep(name: String, onNameChange: (String) -> Unit, onNext: () -> Unit) {
    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.Start,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "What should we call you?",
            style = H1Style,
            color = DeepMaroon
        )
        AnvayInput(
            value = name,
            onValueChange = onNameChange,
            placeholder = "Your name",
            modifier = Modifier.fillMaxWidth()
        )
        AnvayButtonPrimary(
            label = "Continue",
            onClick = onNext,
            enabled = name.isNotBlank()
        )
    }
}

@Composable
private fun ReadyStep(name: String, onFinish: () -> Unit) {
    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.Start,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "Nice to meet you, $name.",
            style = H1Style,
            color = DeepMaroon
        )
        Text(
            text = "Let's capture your first memory.",
            style = BodyStyle,
            color = ForegroundMuted
        )
        AnvayButtonPrimary(label = "Get Started", onClick = onFinish)
    }
}
