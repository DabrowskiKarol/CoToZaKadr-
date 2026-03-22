package com.cotozakadr.app

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Leaderboard
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.cotozakadr.app.presentation.categories.CategoriesScreen
import com.cotozakadr.app.presentation.categories.CategoryDetailsScreen
import com.cotozakadr.app.presentation.challenge.DailyChallengeScreen
import com.cotozakadr.app.presentation.friends.FriendsScreen
import com.cotozakadr.app.presentation.home.HomeScreen
import com.cotozakadr.app.presentation.navigation.Destination
import com.cotozakadr.app.presentation.onboarding.OnboardingScreen
import com.cotozakadr.app.presentation.profile.ProfileScreen
import com.cotozakadr.app.presentation.rankings.RankingsScreen
import com.cotozakadr.app.presentation.root.RootViewModel

@Composable
fun CotoZaKadrRoot(
    viewModel: RootViewModel = hiltViewModel(),
) {
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val startDestination = if (settings.hasCompletedOnboarding) Destination.Home.route else Destination.Onboarding.route
    val showBottomBar = currentDestination?.route in setOf(
        Destination.Home.route,
        Destination.Categories.route,
        Destination.Rankings.route,
        Destination.Friends.route,
        Destination.Profile.route,
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF0B0E14), Color(0xFF090B10)))),
        bottomBar = {
            AnimatedVisibility(visible = showBottomBar) {
                NavigationBar {
                    val items = listOf(
                        NavItem(Destination.Home.route, R.string.nav_home, Icons.Rounded.Home),
                        NavItem(Destination.Categories.route, R.string.nav_categories, Icons.Rounded.Category),
                        NavItem(Destination.Rankings.route, R.string.nav_rankings, Icons.Rounded.Leaderboard),
                        NavItem(Destination.Friends.route, R.string.nav_friends, Icons.Rounded.Groups),
                        NavItem(Destination.Profile.route, R.string.nav_profile, Icons.Rounded.Person),
                    )
                    items.forEach { item ->
                        NavigationBarItem(
                            selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(item.icon, contentDescription = null) },
                            label = { Text(stringResource(item.labelRes)) },
                        )
                    }
                }
            }
        },
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(padding),
        ) {
            composable(Destination.Onboarding.route) {
                OnboardingScreen(onFinished = {
                    navController.navigate(Destination.Home.route) {
                        popUpTo(Destination.Onboarding.route) { inclusive = true }
                    }
                })
            }
            composable(Destination.Home.route) {
                HomeScreen(
                    onDailyChallenge = { navController.navigate(Destination.DailyChallenge.route) },
                    onCategories = { navController.navigate(Destination.Categories.route) },
                    onRankings = { navController.navigate(Destination.Rankings.route) },
                    onFriends = { navController.navigate(Destination.Friends.route) },
                    onProfile = { navController.navigate(Destination.Profile.route) },
                )
            }
            composable(Destination.DailyChallenge.route) { DailyChallengeScreen(onBack = { navController.popBackStack() }) }
            composable(Destination.Categories.route) {
                CategoriesScreen(onCategoryClick = { navController.navigate(Destination.CategoryDetails.createRoute(it)) })
            }
            composable(Destination.CategoryDetails.route) {
                CategoryDetailsScreen(onBack = { navController.popBackStack() })
            }
            composable(Destination.Rankings.route) { RankingsScreen() }
            composable(Destination.Friends.route) { FriendsScreen() }
            composable(Destination.Profile.route) { ProfileScreen() }
        }
    }
}

private data class NavItem(
    val route: String,
    val labelRes: Int,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
)
