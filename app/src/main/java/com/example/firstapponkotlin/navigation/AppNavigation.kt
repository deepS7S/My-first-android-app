package com.example.firstapponkotlin.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.room.Dao
import com.example.firstapponkotlin.data.dao.UserDao
import com.example.firstapponkotlin.data.database.AppDatabase
import com.example.firstapponkotlin.repository.UserRepository
import com.example.firstapponkotlin.screens.BalanceScreen
import com.example.firstapponkotlin.screens.GalleryScreen
import com.example.firstapponkotlin.screens.HomeScreen
import com.example.firstapponkotlin.screens.NotePadScreen
import com.example.firstapponkotlin.screens.ProfileScreen
import com.example.firstapponkotlin.screens.SplashScreen
import com.example.firstapponkotlin.viewmodel.ProfileViewModel
import com.example.firstapponkotlin.viewmodel.ProfileViewModelFactory


@Composable
fun AppNavigation(navController: NavHostController) {

    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Home.route) {
            HomeScreen()
        }
        composable(Screen.Profile.route) {
            val context = LocalContext.current
            val userDao = remember { AppDatabase.getDatabase(context).userDao() }
            val repository = remember { UserRepository(userDao) }
            val viewModel: ProfileViewModel = viewModel(
                factory = ProfileViewModelFactory(repository)
            )
            ProfileScreen(viewModel = viewModel)
        }
        composable(Screen.Balance.route) {
            BalanceScreen()
        }
        composable(Screen.Gallery.route) {
            GalleryScreen(
                onBack = { navController.navigateUp() }
            )
        }
        composable(Screen.NotePad.route) {
            NotePadScreen(
                onBack = { navController.navigateUp() }
            )
        }
        composable(Screen.Splash.route) {
            SplashScreen(
                {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) {
                            inclusive = true
                        }

                    }
                }
            )
        }
    }
}