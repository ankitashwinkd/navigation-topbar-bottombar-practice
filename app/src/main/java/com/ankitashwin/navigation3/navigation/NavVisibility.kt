package com.ankitashwin.navigation3.navigation

fun titleFor(currentRoute:String?) : String = when(currentRoute){
    Destination.Home.route -> "Home"
    Destination.Fav.route -> "Favourites"
    Destination.Profile.route -> "Profile"
    Destination.Search.route -> "Search"
    else -> ""
}

//back button should only be visible when user is on details screen
fun showBack(currentRoute:String?) : Boolean {
    return currentRoute == "details"
}

//main routes used
val ROOT_ROUTES = setOf(
    Destination.Home.route,
    Destination.Fav.route,
    Destination.Search.route,
    Destination.Profile.route
)

fun showBottombar(currentRoute: String?):Boolean = currentRoute in ROOT_ROUTES
