package com.example.rickandmorty.core.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.rickandmorty.features.character_details.ui.view.CharacterDetailsScreen
import com.example.rickandmorty.features.characters.ui.view.CharactersScreen

fun NavGraphBuilder.setupNavGraph(navController: NavHostController) {
    composable(route = Screen.CharactersList.route) {
        CharactersScreen(onCharacterClick = { id ->
            navController.navigate(
                Screen.CharacterDetails.passId(
                    id
                )
            )
        })
    }
    composable(
        route = Screen.CharacterDetails.route, arguments = listOf(
            navArgument(Screen.CharacterDetails.ARG_ID) {
                type = NavType.IntType
            }
        )) {
        CharacterDetailsScreen(onBackPressed = { navController.popBackStack() })
    }
}