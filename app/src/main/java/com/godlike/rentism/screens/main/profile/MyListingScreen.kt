@file:OptIn(ExperimentalMaterial3Api::class)

package com.godlike.rentism.screens.main.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SmallTopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.godlike.rentism.R
import com.godlike.rentism.ui.theme.inter
import com.godlike.rentism.viewmodels.ChatViewModel
import com.godlike.rentism.viewmodels.ListingViewModel

@Composable
fun MyListingScreen(
    email: String,
    navController: NavController,
    listingViewModel: ListingViewModel = viewModel()
) {

    val myListings by listingViewModel.myListing.collectAsState()

    LaunchedEffect(Unit, email) {
        listingViewModel.fetchMyListing(email)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "My Listings",
                        color = Color.White,
                        fontSize = 26.sp,
                        fontFamily = inter,
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1F2020)),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back Arrow",
                            tint = Color.White
                        )
                    }
                }
            )
        }
    ) { contentPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1F2020))
                .padding(contentPadding)
                .padding(8.dp),
        ) {
            LazyColumn(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                if (myListings.isNotEmpty()) {
                    items(myListings) { listing ->
                        if (listing != null) {
                            Column(
                                modifier = Modifier
                                    .padding(bottom = 8.dp)
                                    .background(
                                        shape = RoundedCornerShape(16.dp),
                                        color = Color(0xFF3C3C3C)
                                    )
                                    .fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = listing.title,
                                    color = Color.White,
                                    fontSize = 20.sp,
                                    fontFamily = inter,
                                    modifier = Modifier.padding(8.dp)
                                )
                                Row(Modifier.fillMaxWidth()) {
                                    Image(
                                        painter = rememberAsyncImagePainter(listing.imageUrls.firstOrNull() ?: R.drawable.jordans),
                                        contentDescription = listing.title,
                                        modifier = Modifier
                                            .size(150.dp)
                                            .padding(8.dp)
                                    )
                                    Column(Modifier.weight(1f)) {
                                        Text(
                                            text = "Description:",
                                            color = Color.White,
                                            fontSize = 14.sp,
                                            fontFamily = inter,
                                        )
                                        Text(
                                            text = listing.description,
                                            maxLines = 3,
                                            overflow = TextOverflow.Ellipsis,
                                            color = Color.LightGray,
                                            fontSize = 12.sp,
                                            fontFamily = inter,
                                        )
                                        Text(
                                            text = "Price: ${listing.price}",
                                            color = Color.White,
                                            fontSize = 14.sp,
                                            fontFamily = inter,
                                        )
                                    }
                                }
                                Button(
                                    onClick = {}
                                ) {
                                    Text(text = "Edit")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}