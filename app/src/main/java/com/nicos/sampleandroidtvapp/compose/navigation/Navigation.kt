package com.nicos.sampleandroidtvapp.compose.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nicos.sampleandroidtvapp.compose.launcher_screen.LauncherScreen
import com.nicos.sampleandroidtvapp.compose.galaxy_details_screen.GALAXY_ID_KEY
import com.nicos.sampleandroidtvapp.compose.galaxy_details_screen.GalaxyDetailsScreen
import com.nicos.sampleandroidtvapp.compose.galaxies_screen.GalaxiesScreen
import com.nicos.sampleandroidtvapp.utils.screen_routes.Screens
import com.nicos.sampleandroidtvapp.utils.screen_routes.Screens.GALAXY_DETAILS_SCREEN

@Composable
fun Navigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screens.LAUNCHER_SCREEN
    ) {
        composable(Screens.LAUNCHER_SCREEN) {
            LauncherScreen(navController = navController)
        }
        composable(Screens.GALAXIES_SCREEN) {
            GalaxiesScreen(navController)
        }
        composable("${GALAXY_DETAILS_SCREEN}/{$GALAXY_ID_KEY}", arguments = listOf(
            navArgument(GALAXY_ID_KEY) {
                type = NavType.LongType
                defaultValue = -1L
            })) {
            GalaxyDetailsScreen(galaxyId = it.arguments?.getLong(GALAXY_ID_KEY) ?: -1L)
        }
    }
}