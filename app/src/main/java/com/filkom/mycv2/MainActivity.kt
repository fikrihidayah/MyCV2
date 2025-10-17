package com.filkom.mycv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.filkom.mycv2.data.UserData
import com.filkom.mycv2.navigation.NavDestination
import com.filkom.mycv2.screen.*
import com.filkom.mycv2.ui.theme.Mycv2Theme
import com.filkom.mycv2.viewmodel.UserViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Mycv2Theme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val vm: UserViewModel = viewModel()

    NavHost(navController = navController, startDestination = NavDestination.Login.route) {

        composable(NavDestination.Login.route) {
            LoginScreen(
                onDaftarClick = { navController.navigate(NavDestination.Daftar.route) },
                onLoginSuccess = { navController.navigate(NavDestination.List.route) },
                viewModel = vm
            )
        }

        composable(NavDestination.Daftar.route) {
            DaftarScreen(
                onSimpan = { user ->
                    vm.addUser(user)
                    navController.navigate(NavDestination.List.route)
                },
                onKembaliLogin = { navController.navigate(NavDestination.Login.route) }
            )
        }

        composable(NavDestination.List.route) {
            ListScreen(
                viewModel = vm,
                onAddNew = { navController.navigate(NavDestination.Daftar.route) },
                onOpenDetail = { index ->
                    navController.navigate(NavDestination.Detail.routeWith(index))
                }
            )
        }

        composable(
            route = NavDestination.Detail.route,
            arguments = listOf(navArgument("index") { type = NavType.IntType })
        ) { backStack ->
            val idx = backStack.arguments?.getInt("index") ?: -1
            val user: UserData = vm.getUser(idx) ?: UserData()

            DetailScreen(
                user = user,
                onDaftarLagi = { navController.navigate(NavDestination.Daftar.route) },
                onBackList = {
                    navController.popBackStack(NavDestination.List.route, inclusive = false)
                }
            )
        }
    }
}