package com.godlike.rentism.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.ui.graphics.vector.ImageVector

enum class Destination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val contentDescription: String,
) {
    Home("home", "Home", Icons.Default.Home, "Home"),
    Favorites("favorite", "Favorite", Icons.Default.Favorite, "Favorite"),
    Chat("chat", "Chat", Icons.Default.Menu, "Chat"),
    Profile("profile", "Profile", Icons.Default.AccountCircle, "Profile"),
}