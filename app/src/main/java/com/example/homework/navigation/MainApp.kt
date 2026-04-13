package com.example.homework.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.homework.presentation.screens.MainScreen
import com.example.homework.presentation.screens.RepoDetailsScreen


@Composable
fun MainApp(
    navController: NavHostController
) {
    var selectedTab by remember { mutableStateOf(0) }

    NavHost(
        navController = navController,
        startDestination = Screen.Main.route
    ) {
        composable(Screen.Main.route) {
            MainScreen(
                onRepoClick = { repo ->
                    navController.navigate(Screen.RepoDetails.route + "/${repo.id}")
                },
                selectedTab = selectedTab,
                onTabSelected = { tabIndex ->
                    selectedTab = tabIndex
                }
            )
        }

        composable(
            route = Screen.RepoDetails.route + "/{repoId}",
            arguments = listOf(navArgument("repoId") { type = NavType.LongType })
        ) { backStackEntry ->
            val repoId = backStackEntry.arguments?.getLong("repoId") ?: return@composable
            RepoDetailsScreen(
                repoId = repoId,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}