package com.example.dk.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.dk.screens.*

@Composable
fun NavGraph() {

    val navController =
        rememberNavController()

    NavHost(

        navController = navController,

        startDestination = "login"
    ) {

        composable("login") {

            LoginScreen(navController)
        }

        composable("home") {

            HomeScreen(navController)
        }

        composable("directory") {

            GroveDirectoryScreen(navController)
        }

        composable("scan") {

            SpeciesScanScreen()
        }

        composable("myth") {

            MythLegendScreen()
        }

        composable("alert") {

            AlertScreen()
        }

        composable("ai") {

            AiAssistantScreen()
        }

        composable(

            route = "species/{name}",

            arguments = listOf(

                navArgument("name") {

                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val speciesName =

                backStackEntry.arguments
                    ?.getString("name")

                    ?: ""

            SpeciesScanScreen(
                speciesName = speciesName
            )
        }
    }
}