@file:OptIn(ExperimentalMaterial3Api::class)

package com.godlike.rentism.navigation

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.godlike.rentism.screens.main.chat.ChatListScreen
import com.godlike.rentism.screens.main.FavoriteScreen
import com.godlike.rentism.screens.main.profile.ProfileScreen
import com.godlike.rentism.screens.main.home.HomeScreen
import com.godlike.rentism.ui.theme.inter
import com.godlike.rentism.viewmodels.SharedViewModel
import kotlinx.coroutines.launch

@Composable
fun BottomNavigationBar(
    navController: NavController,
    email: String,
    sharedViewModel: SharedViewModel
) {
    val coroutineScope = rememberCoroutineScope()
    val pagerState = rememberPagerState(
        initialPage = Destination.Home.ordinal,
        pageCount = { Destination.entries.size })
    val title by remember {
        derivedStateOf {
            when (Destination.entries[pagerState.currentPage]) {
                Destination.Home -> "Home"
                Destination.Favorites -> "Favorites"
                Destination.Chat -> "Chat"
                Destination.Profile -> "Profile"
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = title,
                        color = Color.White,
                        fontSize = 26.sp,
                        fontFamily = inter,
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1F2020)
                ),
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                shape = CircleShape,
                onClick = {
                    navController.navigate("createListing")
                },
                containerColor = Color.Yellow,
                modifier = Modifier
                    .offset(y = 50.dp)
                    .size(64.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add",
                    modifier = Modifier.size(32.dp)
                )
            }
        },
        floatingActionButtonPosition = FabPosition.Center,
        bottomBar = {
            BottomAppBar(
                containerColor = Color.Black,
                tonalElevation = 8.dp,
            ) {
                Destination.entries.forEachIndexed { index, destination ->
                    if (index == Destination.entries.size / 2) Spacer(
                        modifier = Modifier.weight(
                            0.75f
                        )
                    )
                    NavigationBarItem(
                        selected = pagerState.currentPage == index,
                        onClick = {
                            coroutineScope.launch { pagerState.animateScrollToPage(index) }
                        },
                        icon = {
                            Icon(
                                destination.icon,
                                contentDescription = destination.contentDescription
                            )
                        },
                        label = { Text(destination.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedTextColor = Color.White,
                            selectedIconColor = Color.White,
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray,
                            indicatorColor = Color(0xFFF07900)
                        )
                    )
                }
            }
        }
    ) { contentPadding ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.padding(contentPadding),
        ) { page ->
            when (Destination.entries[page]) {
                Destination.Home -> HomeScreen(
                    sharedViewModel = sharedViewModel,
                    navController = navController,
                    email = email
                )

                Destination.Favorites -> FavoriteScreen(
                    navController = navController,
                    sharedViewModel = sharedViewModel,
                    email = email
                )

                Destination.Chat -> ChatListScreen(
                    email = email,
                    navController = navController,
                    sharedViewModel = sharedViewModel
                )

                Destination.Profile -> ProfileScreen(
                    navController = navController,
                    email = email
                )
            }
        }
    }
}