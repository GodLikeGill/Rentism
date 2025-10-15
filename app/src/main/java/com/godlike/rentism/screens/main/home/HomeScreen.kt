package com.godlike.rentism.screens.main.home

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.godlike.rentism.R
import com.godlike.rentism.models.Listing
import com.godlike.rentism.viewmodels.ListingViewModel
import com.godlike.rentism.viewmodels.SharedViewModel

@Composable
fun HomeScreen(
    viewModel: ListingViewModel = viewModel(),
    sharedViewModel: SharedViewModel,
    navController: NavController,
    email: String,
) {

    val listings by viewModel.allListings.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchAllListings(email)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1F2020))
            .padding(8.dp)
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
                            painter = rememberAsyncImagePainter(listing.imageUrls.firstOrNull() ?: R.drawable.jordans),
                            contentDescription = "image",
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f)
                                .background(color = Color(0xFF3c3c3c)),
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