package com.ankitashwin.navigation3

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ankitashwin.navigation3.navigation.AppNavHost
import com.ankitashwin.navigation3.navigation.showBack
import com.ankitashwin.navigation3.navigation.showBottombar
import com.ankitashwin.navigation3.navigation.titleFor
import com.ankitashwin.navigation3.topandbottombar.AppBottomBar
import com.ankitashwin.navigation3.topandbottombar.AppTopBar
import com.ankitashwin.navigation3.ui.theme.Navigation3Theme

@Composable
fun AppScaffold(modifier: Modifier = Modifier) {
    Navigation3Theme {
        //here are the variables on the basis of which the UI would be updated
        val navController = rememberNavController()
        val backStackEntry = navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry.value?.destination?.route
        val title = titleFor(currentRoute)
        val showBack = showBack(currentRoute)
        val showBottombar = showBottombar(currentRoute)

        //here the scaffold starts
        Scaffold(
           topBar = {
               AppTopBar(title = title,
                   showBack = showBack,
                    onBack = {navController.popBackStack()})
                    },
            bottomBar = {if(showBottombar){
                AppBottomBar(
                    onTabSelected = {route -> navController.navigate(route)},
                    selectedTab = currentRoute
                )
            } }
        ) { innerPadding ->
            AppNavHost(
                navController = navController,
                modifier = Modifier.padding(innerPadding))
            }
        }
}