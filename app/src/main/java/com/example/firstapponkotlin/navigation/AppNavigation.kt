package com.example.firstapponkotlin.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.firstapponkotlin.data.database.AppDatabase
import com.example.firstapponkotlin.repository.UserRepository
import com.example.firstapponkotlin.screens.*
import com.example.firstapponkotlin.viewmodel.ProfileViewModel
import com.example.firstapponkotlin.viewmodel.ProfileViewModelFactory

@Composable
fun AppNavigation(
    navController: NavHostController,
    userId: Int,
    isAdmin: Boolean
) {
    val context = LocalContext.current
    val userDao = remember { AppDatabase.getDatabase(context).userDao() }
    val noteDao = remember { AppDatabase.getDatabase(context).noteDao() }
    val galleryDao = remember { AppDatabase.getDatabase(context).galleryItemDao() }

    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen()
        }
        composable(Screen.Profile.route) {
            val repository = remember { UserRepository(userDao) }
            val viewModel: ProfileViewModel = viewModel(
                factory = ProfileViewModelFactory(repository)
            )
            ProfileScreen(
                viewModel = viewModel,
                currentUserId = userId,
                isAdmin = isAdmin
            )
        }
        composable(Screen.Balance.route) {
            BalanceScreen()
        }
        composable(Screen.Gallery.route) {
            GalleryScreen(
                userId = userId,
                onBack = { navController.navigateUp() }
            )
        }
        composable(Screen.NotePad.route) {
            NotePadScreen(
                userId = userId,
                onBack = { navController.navigateUp() }
            )
        }
        composable(Screen.Splash.route) {
            SplashScreen(
                onNextNavigate = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }
    }
}