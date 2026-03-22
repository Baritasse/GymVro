package com.fittrack.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.fittrack.app.ui.body.BodyMapScreen
import com.fittrack.app.ui.dashboard.DashboardScreen
import com.fittrack.app.ui.exercises.ExerciseDetailScreen
import com.fittrack.app.ui.exercises.ExercisesScreen
import com.fittrack.app.ui.main.MainScreen
import com.fittrack.app.ui.onboarding.OnboardingScreen
import com.fittrack.app.ui.progress.ProgressScreen
import com.fittrack.app.ui.settings.SettingsScreen
import com.fittrack.app.ui.workout.WorkoutScreen

@Composable
fun FitTrackNavGraph(startDestination: String) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = startDestination) {
        composable("onboarding") {
            OnboardingScreen(onComplete = {
                navController.navigate("main") {
                    popUpTo("onboarding") { inclusive = true }
                }
            })
        }
        composable("main") {
            MainScreen(rootNavController = navController)
        }
        composable("workout") {
            WorkoutScreen(navController = navController)
        }
        composable(
            "exercise_detail/{exerciseId}",
            arguments = listOf(navArgument("exerciseId") { type = NavType.LongType })
        ) { back ->
            val id = back.arguments?.getLong("exerciseId") ?: return@composable
            ExerciseDetailScreen(exerciseId = id, navController = navController)
        }
        composable("body_map") {
            BodyMapScreen(navController = navController)
        }
        composable("settings") {
            SettingsScreen(navController = navController)
        }
        composable("progress") {
            ProgressScreen(navController = navController)
        }
    }
}

sealed class Screen(val route: String) {
    object Dashboard  : Screen("dashboard")
    object Exercises  : Screen("exercises")
    object Workout    : Screen("workout")
    object Progress   : Screen("progress")
    object BodyMap    : Screen("body_map")
    object Settings   : Screen("settings")
}
