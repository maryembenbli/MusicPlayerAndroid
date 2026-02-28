package com.example.localmusicplayer

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


@Composable
fun AppNav(libraryVm: LibraryViewModel, searchVm: SearchViewModel) {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = "library") {

        composable("library") {
            LibraryScreen(
                vm = libraryVm,
                onAddClick = { nav.navigate("search") } // ✅ c’est ça le +
            )
        }

        composable("search") {
            SearchScreen(
                vm = searchVm,
                onBack = { nav.popBackStack() }
            )
        }
    }
}