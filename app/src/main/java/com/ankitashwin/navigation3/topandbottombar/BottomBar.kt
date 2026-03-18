package com.ankitashwin.navigation3.topandbottombar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ankitashwin.navigation3.navigation.Destination



@Composable
fun AppBottomBar(
    modifier: Modifier = Modifier,
    onTabSelected: (String) -> Unit,
    selectedTab: String?
) {
    NavigationBar() {
        //first nav button
        NavigationBarItem(
            selected = Destination.Home.route == selectedTab,
            onClick = {onTabSelected(Destination.Home.route)},
            icon = {
                Icon(
                    imageVector = Destination.Home.icon,
                    contentDescription = "Home"
                )
            },
            label = {
                Text(Destination.Home.label)
            }
        )

        NavigationBarItem(
            selected = Destination.Search.route == selectedTab,
            onClick = {onTabSelected(Destination.Search.route)},
            icon = {
                Icon(
                    imageVector = Destination.Search.icon,
                    contentDescription = "Search"
                )
            },
            label = {
                Text(Destination.Search.label)
            }
        )

        NavigationBarItem(
            selected = Destination.Fav.route == selectedTab,
            onClick = { onTabSelected(Destination.Fav.route)},
            icon = {
                Icon(
                    imageVector = Destination.Fav.icon,
                    contentDescription = "Favourites"
                )
            },
            label = {
                Text(Destination.Fav.label)
            }
        )

        NavigationBarItem(
            selected = Destination.Profile.route == selectedTab,
            onClick = {onTabSelected(Destination.Profile.route)},
            icon = {
                Icon(
                    imageVector = Destination.Profile.icon,
                    contentDescription = "Profile"
                )
            },
            label = {
                Text(Destination.Profile.label)
            }
        )
    }
}