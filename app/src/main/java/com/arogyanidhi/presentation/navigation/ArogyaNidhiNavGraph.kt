package com.arogyanidhi.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.arogyanidhi.data.AppContainer
import com.arogyanidhi.presentation.screens.DocumentChecklistScreen
import com.arogyanidhi.presentation.screens.HomeScreen
import com.arogyanidhi.presentation.screens.HospitalFinderScreen
import com.arogyanidhi.presentation.screens.OnboardingScreen
import com.arogyanidhi.presentation.screens.ProfileScreen
import com.arogyanidhi.presentation.screens.QuizScreen
import com.arogyanidhi.presentation.screens.ResultsScreen
import com.arogyanidhi.presentation.screens.SplashScreen
import com.arogyanidhi.presentation.viewmodel.HospitalViewModel
import com.arogyanidhi.presentation.viewmodel.QuizViewModel
import com.arogyanidhi.presentation.viewmodel.ResultsViewModel

object Routes {
    const val Splash = "splash"
    const val Onboarding = "onboarding"
    const val Home = "home"
    const val Quiz = "quiz"
    const val Results = "results"
    const val Documents = "documents"
    const val Hospitals = "hospitals"
    const val Profile = "profile"
}

@Composable
fun ArogyaNidhiNavGraph(container: AppContainer) {
    val navController = rememberNavController()
    val quizViewModel = remember { QuizViewModel(container.healthRepository) }
    val resultsViewModel = remember { ResultsViewModel(container.healthRepository) }
    val hospitalViewModel = remember { HospitalViewModel(container.healthRepository) }

    NavHost(navController = navController, startDestination = Routes.Splash) {
        composable(Routes.Splash) {
            SplashScreen(onDone = { navController.navigate(Routes.Onboarding) { popUpTo(Routes.Splash) { inclusive = true } } })
        }
        composable(Routes.Onboarding) {
            OnboardingScreen(
                onStart = { navController.navigate(Routes.Home) { popUpTo(Routes.Onboarding) { inclusive = true } } }
            )
        }
        composable(Routes.Home) {
            HomeScreen(
                onQuiz = { navController.navigate(Routes.Quiz) },
                onResults = { navController.navigate(Routes.Results) },
                onDocuments = { navController.navigate(Routes.Documents) },
                onHospitals = { navController.navigate(Routes.Hospitals) },
                onProfile = { navController.navigate(Routes.Profile) }
            )
        }
        composable(Routes.Quiz) {
            QuizScreen(
                viewModel = quizViewModel,
                onBack = { navController.popBackStack() },
                onResults = { navController.navigate(Routes.Results) }
            )
        }
        composable(Routes.Results) {
            ResultsScreen(
                viewModel = resultsViewModel,
                onBack = { navController.popBackStack() },
                onDocuments = { navController.navigate(Routes.Documents) },
                onHospitals = { navController.navigate(Routes.Hospitals) }
            )
        }
        composable(Routes.Documents) {
            DocumentChecklistScreen(viewModel = resultsViewModel, onBack = { navController.popBackStack() })
        }
        composable(Routes.Hospitals) {
            HospitalFinderScreen(viewModel = hospitalViewModel, onBack = { navController.popBackStack() })
        }
        composable(Routes.Profile) {
            ProfileScreen(onBack = { navController.popBackStack() })
        }
    }
}
