package com.example.firstapponkotlin.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.ViewCompat
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState


@Composable
fun MainAppScaffold(
    navController: NavHostController,
    userId: Int,
    isAdmin: Boolean
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()

    val currentRoute = navBackStackEntry?.destination?.route


    val shouldShowBottomNav = when {
        currentRoute?.startsWith("home") == true -> true
        currentRoute?.startsWith(Screen.Balance.route) == true -> false
        currentRoute?.startsWith(Screen.NotePad.route) == true -> false
        currentRoute?.startsWith(Screen.Gallery.route) == true -> false
        currentRoute?.startsWith(Screen.Profile.route) == true -> true
        else -> {
            false
        }
    }

    var selectedItem by remember { mutableStateOf<NavItem>(NavItem.Home) }

    LaunchedEffect(currentRoute) {
        selectedItem = when {
            currentRoute?.startsWith("home") == true -> NavItem.Home
            currentRoute?.startsWith(Screen.Balance.route) == true -> NavItem.Balance
            currentRoute?.startsWith(Screen.NotePad.route) == true -> NavItem.NotePad
            currentRoute?.startsWith(Screen.Gallery.route) == true -> NavItem.Gallery
            currentRoute?.startsWith(Screen.Profile.route) == true -> NavItem.Profile
            else -> {
                selectedItem
            }
        }

    }

    Scaffold(
        bottomBar = {
            if (shouldShowBottomNav) {
                BottomNavigationPanel(
                    selectedItem = selectedItem,
                    onItemSelected = {
                        selectedItem = it
                        when (it) {
                            NavItem.Balance -> {
                                navController.navigate(Screen.Balance.route) {
                                    popUpTo(Screen.Balance.route) {
                                        inclusive = true
                                    }
                                }
                            }

                            NavItem.NotePad -> {
                                navController.navigate(Screen.NotePad.route) {
                                    popUpTo(Screen.NotePad.route) {
                                        inclusive = true
                                    }
                                }
                            }

                            NavItem.Gallery -> {
                                navController.navigate(Screen.Gallery.route) {
                                    popUpTo(Screen.Gallery.route) {
                                        inclusive = true
                                    }
                                }
                            }

                            NavItem.Home -> {
                                navController.navigate(Screen.Home.route) {
                                    popUpTo(Screen.Home.route) {
                                        inclusive = true
                                    }
                                }
                            }

                            NavItem.Profile -> {
                                navController.navigate(Screen.Profile.route) {
                                    popUpTo(Screen.Profile.route) {
                                        inclusive = true
                                    }
                                }
                            }
                        }
                    }

                )
            }
        }
    ) { paddingValues ->
        Box(
            Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
        ) {
            AppNavigation(navController, userId, isAdmin)
        }
    }
}