package com.cotozakadr.app.presentation.navigation

sealed class Destination(val route: String) {
    data object Onboarding : Destination("onboarding")
    data object Home : Destination("home")
    data object DailyChallenge : Destination("daily_challenge")
    data object Categories : Destination("categories")
    data object CategoryDetails : Destination("category/{categoryId}") {
        fun createRoute(categoryId: String) = "category/$categoryId"
    }
    data object Rankings : Destination("rankings")
    data object Friends : Destination("friends")
    data object Profile : Destination("profile")
}
