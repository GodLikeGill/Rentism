package com.godlike.rentism.screens.main

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.godlike.rentism.R
import com.godlike.rentism.ui.theme.inter
import com.godlike.rentism.viewmodels.ListingViewModel
import com.godlike.rentism.viewmodels.SharedViewModel
import com.godlike.rentism.viewmodels.UserViewModel

@Composable
fun FavoriteScreen(
    userViewModel: UserViewModel = viewModel(),
    listingViewModel: ListingViewModel = viewModel(),
    navController: NavController,
    sharedViewModel: SharedViewModel,
    email: String,
) {
    val favorites by userViewModel.favoriteListings.collectAsState()
    val listings by listingViewModel.favoriteListings.collectAsState()

    LaunchedEffect(Unit, email) {
        userViewModel.fetchUser(email)
        userViewModel.fetchFavoriteListingIds(email)
    }
    LaunchedEffect(Unit, favorites) {
        listingViewModel.fetchFavoriteListings(favorites)
    }

    Box {
        IconButton(onClick = {}) {
            Icon(imageVector = Icons.Default.FavoriteBorder, contentDescription = "")
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1F2020))
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            LazyVerticalGrid(
                GridCells.Fixed(2)
            ) {
                items(listings.size) { index ->
                    val listing = listings[index]
                    if (listing != null) {
                        Column(
                            modifier = Modifier
                                .padding(4.dp)
                                .clickable(
                                    onClick = {
                                        sharedViewModel.addListing(listing)
                                        navController.navigate("listing")
                                    })
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.jordans),
                                contentDescription = "image",
                                modifier = Modifier.background(
                                    color = Color(0xFF3c3c3c),
                                )
                            )
                            Text(
                                text = "$${listing.price}  •  ${listing.title}",
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}