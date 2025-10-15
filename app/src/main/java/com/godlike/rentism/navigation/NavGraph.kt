package com.godlike.rentism.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.godlike.rentism.screens.LoginScreen
import com.godlike.rentism.screens.SignUpScreen
import com.godlike.rentism.screens.WelcomeScreen
import com.godlike.rentism.screens.main.CreateListingScreen
import com.godlike.rentism.screens.main.chat.ChatScreen
import com.godlike.rentism.screens.main.home.ListingScreen
import com.godlike.rentism.screens.main.profile.MyListingScreen
import com.godlike.rentism.viewmodels.SharedViewModel

@Composable
fun AppNavGraph(startDestination: String, email: String) {
    var updatedEmail by remember { mutableStateOf(email) }
    val sharedViewModel: SharedViewModel = viewModel()
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = startDestination,
    ) {
        composable("welcome") { WelcomeScreen(navController) }
        composable("login") { LoginScreen(navController) }
        composable("signup") { SignUpScreen(navController) }
        composable("listing") { ListingScreen(navController, sharedViewModel, updatedEmail) }
        composable("createListing") { CreateListingScreen(navController, updatedEmail) }
        composable("chat") { ChatScreen(email = updatedEmail, navController = navController, sharedViewModel = sharedViewModel) }
        composable("myListings") { MyListingScreen(updatedEmail, navController) }
        composable("navigation/{email}") { backStackEntry ->
            updatedEmail = backStackEntry.arguments?.getString("email") ?: email
            BottomNavigationBar(
                navController = navController,
                email = updatedEmail,
                sharedViewModel = sharedViewModel
            )
        }
    }
}