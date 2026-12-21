package com.example.realestate.core.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.colorResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.realestate.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.ui.Alignment
import androidx.navigation.compose.composable
import com.example.realestate.feature.home.MainScreen
import com.example.realestate.feature.profile.ProfileScreen
import com.example.realestate.feature.splash.SplashScreen

@Composable
fun AppNav() {
    val navController = rememberNavController()

    val backStack by navController.currentBackStackEntryAsState()

    val currentRoute = backStack?.destination?.route

    val showBottomBar = currentRoute in bottomDestinations.map { it.route }

    Scaffold(
        containerColor = colorResource(id = R.color.lightGrey),
        contentWindowInsets = WindowInsets(left = 0)
    ) { inner ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(paddingValues = inner)
        ) {
            NavHost(
                navController = navController,
                startDestination = "splash",
                modifier = Modifier.fillMaxSize()
            ) {
                composable(route = "splash") {
                    SplashScreen(onStartClick = {
                        navController.navigate(route = Screen.Home.route) {
                            popUpTo(route = "splash") { inclusive = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    })
                }
                composable(route = Screen.Home.route) { MainScreen() }
                composable(route = Screen.Profile.route) {
                    ProfileScreen(navController)
                }
            }
            if(showBottomBar){
                BottomBar(
                    navController=navController,
                    modifier = Modifier
                        .align (Alignment.BottomCenter)
                        .navigationBarsPadding()
                        .padding(16.dp)
                )
            }
        }
    }
}


sealed class Screen(val route: String, val icon: Int) {

    data object Home :
        Screen(route = "home", icon = R.drawable.bottom_btn1)

    data object Explorer :
        Screen(route = "explorer", icon = R.drawable.bottom_btn2)

    data object Bookmark :
        Screen(route = "bookmark", icon = R.drawable.bottom_btn3)

    data object Profile :
        Screen(route = "profile", icon = R.drawable.bottom_btn4)
}

private val bottomDestinations = listOf(
    Screen.Home,
    Screen.Explorer,
    Screen.Bookmark,
    Screen.Profile
)

@Composable
private fun BottomBar(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val backStackEntry by navController.currentBackStackEntryAsState()

    val currentDest = backStackEntry?.destination

    NavigationBar(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape = RoundedCornerShape(size = 50.dp))
            .background(color = colorResource(id = R.color.black))
            .height(height = 70.dp)
            .padding(all = 4.dp),
        containerColor = Color.Transparent,
        tonalElevation = 0.dp,
        windowInsets = WindowInsets(0)
    ) {
        bottomDestinations.forEach { screen ->

            val selected = currentDest?.hierarchy?.any { it.route == screen.route } == true

            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(route = screen.route) {
                        popUpTo(id = navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Box(
                        modifier = Modifier
                            .size(size = 40.dp)
                            .clip(shape = RoundedCornerShape(size = 50.dp))
                            .background(
                                color = if (selected) colorResource(id = R.color.blue) else Color.Transparent
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = screen.icon),
                            contentDescription = null,
                            modifier = Modifier.size(size = 20.dp)
                        )
                    }
                },
                    alwaysShowLabel = false,
                    colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color.Transparent,
                    selectedIconColor = Color.Unspecified,
                    unselectedIconColor = Color.Unspecified
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BottomBarPreview() {
    val navController = rememberNavController()

    BottomBar(navController = navController)
}