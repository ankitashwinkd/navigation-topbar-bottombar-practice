package com.ankitashwin.navigation3.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.ankitashwin.navigation3.screens.DetailsScreen
import com.ankitashwin.navigation3.screens.FavouriteScreen
import com.ankitashwin.navigation3.screens.Homescreen
import com.ankitashwin.navigation3.screens.ProfileScreen
import com.ankitashwin.navigation3.screens.SearchScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Destination.Home.route
    ) {
        composable(Destination.Home.route){ Homescreen(modifier = modifier,navController = navController)}
        composable(Destination.Fav.route){ FavouriteScreen(modifier = modifier)}
        composable(Destination.Search.route){ SearchScreen(modifier = modifier)}
        composable(Destination.Profile.route){ ProfileScreen(modifier = modifier) }
        composable("details") { DetailsScreen(modifier = modifier) }
    }
}