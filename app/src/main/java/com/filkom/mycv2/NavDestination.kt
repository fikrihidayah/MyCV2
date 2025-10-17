package com.filkom.mycv2.navigation

sealed class NavDestination(val route: String) {
    object Login : NavDestination("login")
    object Daftar : NavDestination("daftar")
    object List : NavDestination("list")
    object Detail : NavDestination("detail/{index}") {
        fun routeWith(index: Int) = "detail/$index"
    }
}