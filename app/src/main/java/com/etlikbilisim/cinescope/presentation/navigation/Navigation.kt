package com.etlikbilisim.cinescope.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.etlikbilisim.cinescope.presentation.screens.favorites.FavoritesScreen
import com.etlikbilisim.cinescope.presentation.screens.home.HomeScreen
import com.etlikbilisim.cinescope.presentation.screens.moviedetail.MovieDetailScreen
import com.etlikbilisim.cinescope.presentation.screens.persondetail.PersonDetailScreen
import com.etlikbilisim.cinescope.presentation.screens.search.SearchScreen
import com.etlikbilisim.cinescope.presentation.screens.tvdetail.TvDetailScreen

// ── Routes ──────────────────────────────────────────────────
object Routes {
    const val HOME = "home"
    const val SEARCH = "search"
    const val FAVORITES = "favorites"
    const val MOVIE_DETAIL = "movie/{movieId}"
    const val TV_DETAIL = "tv/{tvId}"
    const val PERSON_DETAIL = "person/{personId}"

    fun movieDetail(movieId: Int) = "movie/$movieId"
    fun tvDetail(tvId: Int) = "tv/$tvId"
    fun personDetail(personId: Int) = "person/$personId"
}

// ── Bottom Nav Items ────────────────────────────────────────
data class BottomNavItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem(Routes.HOME, "Ana Sayfa", Icons.Filled.Home, Icons.Outlined.Home),
    BottomNavItem(Routes.SEARCH, "Ara", Icons.Filled.Search, Icons.Outlined.Search),
    BottomNavItem(Routes.FAVORITES, "Favoriler", Icons.Filled.Favorite, Icons.Outlined.FavoriteBorder)
)

// ── Main Scaffold ───────────────────────────────────────────
@Composable
fun CineScopeNavHost() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val showBottomBar = bottomNavItems.any { item ->
        currentDestination?.hierarchy?.any { it.route == item.route } == true
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = NavigationBarDefaults.Elevation
                ) {
                    bottomNavItems.forEach { item ->
                        val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = { Text(item.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                            )
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(padding)
        ) {
            composable(Routes.HOME) {
                HomeScreen(navController = navController)
            }
            composable(Routes.SEARCH) {
                SearchScreen(navController = navController)
            }
            composable(Routes.FAVORITES) {
                FavoritesScreen(navController = navController)
            }
            composable(
                route = Routes.MOVIE_DETAIL,
                arguments = listOf(navArgument("movieId") { type = NavType.IntType })
            ) {
                MovieDetailScreen(navController = navController)
            }
            composable(
                route = Routes.TV_DETAIL,
                arguments = listOf(navArgument("tvId") { type = NavType.IntType })
            ) {
                TvDetailScreen(navController = navController)
            }
            composable(
                route = Routes.PERSON_DETAIL,
                arguments = listOf(navArgument("personId") { type = NavType.IntType })
            ) {
                PersonDetailScreen(navController = navController)
            }
        }
    }
}
