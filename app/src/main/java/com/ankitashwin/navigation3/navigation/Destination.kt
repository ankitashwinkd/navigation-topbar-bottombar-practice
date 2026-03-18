package com.ankitashwin.navigation3.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Destination(val route: String,val label: String, val icon: ImageVector) {
    object Home : Destination("home","Home", Icons.Default.Home)
    object Search : Destination("search","Search", Icons.Default.Search)
    object Fav : Destination("fav","Favourites", Icons.Default.FavoriteBorder)
    object Profile : Destination("profile","Profile", Icons.Default.Person)
}


//useful if we make our navigation using loops
//val navItems = listOf(Destination.Home, Destination.Search, Destination.Fav, Destination.Profile)