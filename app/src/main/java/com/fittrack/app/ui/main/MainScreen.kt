package com.fittrack.app.ui.main

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.fittrack.app.ui.dashboard.DashboardScreen
import com.fittrack.app.ui.exercises.ExercisesScreen
import com.fittrack.app.ui.progress.ProgressScreen
import com.fittrack.app.ui.settings.SettingsScreen
import com.fittrack.app.ui.theme.FitTrackTheme

data class BottomNavItem(val label: String, val icon: ImageVector, val route: String)

@Composable
fun MainScreen(rootNavController: NavController) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val items = listOf(
        BottomNavItem("Accueil", Icons.Filled.Home, "dashboard"),
        BottomNavItem("Exercices", Icons.Filled.FitnessCenter, "exercises"),
        BottomNavItem("Séance", Icons.Filled.Add, "workout_tab"),
        BottomNavItem("Progrès", Icons.Filled.TrendingUp, "progress"),
        BottomNavItem("Profil", Icons.Filled.Person, "settings"),
    )

    Scaffold(
        containerColor = FitTrackTheme.colors.background,
        bottomBar = {
            NavigationBar(
                containerColor = FitTrackTheme.colors.surface,
                tonalElevation = 0.dp
            ) {
                items.forEach { item ->
                    NavigationBarItem(
                        selected = currentRoute == item.route,
                        onClick = {
                            if (item.route == "workout_tab") {
                                rootNavController.navigate("workout")
                            } else {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        icon = {
                            if (item.route == "workout_tab") {
                                Surface(
                                    color = FitTrackTheme.colors.accent,
                                    shape = androidx.compose.foundation.shape.CircleShape
                                ) {
                                    Icon(
                                        imageVector = item.icon,
                                        contentDescription = item.label,
                                        tint = Color.White,
                                        modifier = Modifier.padding(8.dp)
                                    )
                                }
                            } else {
                                Icon(imageVector = item.icon, contentDescription = item.label)
                            }
                        },
                        label = { Text(item.label, style = MaterialTheme.typography.labelSmall) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = FitTrackTheme.colors.accentLight,
                            selectedTextColor = FitTrackTheme.colors.accentLight,
                            unselectedIconColor = FitTrackTheme.colors.textSecondary,
                            unselectedTextColor = FitTrackTheme.colors.textSecondary,
                            indicatorColor = FitTrackTheme.colors.accentDim.copy(alpha = 0.3f)
                        )
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "dashboard",
            modifier = Modifier.padding(padding)
        ) {
            composable("dashboard") {
                DashboardScreen(
                    onNavigateToProgress = { navController.navigate("progress") },
                    onNavigateToBodyMap = { rootNavController.navigate("body_map") }
                )
            }
            composable("exercises") {
                ExercisesScreen(
                    onExerciseClick = { id -> rootNavController.navigate("exercise_detail/$id") }
                )
            }
            composable("progress") {
                ProgressScreen(navController = rootNavController)
            }
            composable("settings") {
                SettingsScreen(navController = rootNavController)
            }
        }
    }
}
