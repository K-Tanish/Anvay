package com.example.anvay

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.anvay.theme.*
import com.example.anvay.ui.components.*
import com.example.anvay.ui.screens.OnboardingScreen
import com.example.anvay.ui.screens.SplashScreen
import com.example.anvay.ui.screens.HomeScreen

/**
 * Anvay Main Navigation Graph
 */
@Composable
fun AnvayNavGraph() {
    val navController = rememberNavController()
    
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(
                onNavigateToHome = {
                    navController.navigate("home") {
                        popUpTo("splash") { inclusive = true }
                    }
                },
                onNavigateToOnboarding = {
                    navController.navigate("onboarding") {
                        popUpTo("splash") { inclusive = true }
                    }
                }
            )
        }
        
        composable("onboarding") {
            OnboardingScreen(
                onNavigateToHome = {
                    navController.navigate("home") {
                        popUpTo("onboarding") { inclusive = true }
                    }
                }
            )
        }
        
        composable("home") {
            HomeScreen(
                onNavigateToProfile = { navController.navigate("profile") },
                onNavigateToCapture = { /* TODO */ },
                onNavigateToRecall = { navController.navigate("recall") },
                onNavigateToMemoryDetail = { id -> navController.navigate("memoryDetail/$id") },
                onNavigateToChecklist = { navController.navigate("checklist") }
            )
        }
        
        composable("profile") {
            com.example.anvay.ui.screens.ProfileScreen(
                onNavigateHome = { navController.navigate("home") { popUpTo(0) } },
                onNavigateToChecklist = { navController.navigate("checklist") },
                onNavigateToRecall = { navController.navigate("recall") }
            )
        }
        
        composable("checklist") {
            com.example.anvay.ui.screens.ChecklistScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable("recall") {
            com.example.anvay.ui.screens.RecallScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToMemoryDetail = { id -> navController.navigate("memoryDetail/$id") }
            )
        }
        
        composable("memoryDetail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: return@composable
            com.example.anvay.ui.screens.MemoryDetailScreen(
                memoryId = id,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
