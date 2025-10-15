@file:OptIn(ExperimentalMaterial3Api::class)

package com.godlike.rentism.screens.main

import android.media.Image
import android.net.Uri
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.godlike.rentism.models.Listing
import com.godlike.rentism.ui.theme.inter
import com.godlike.rentism.viewmodels.ListingViewModel

@Composable
fun CreateListingScreen(
    navController: NavController,
    email: String,
    listingViewModel: ListingViewModel = viewModel()
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var selectedImageUris by remember { mutableStateOf<List<Uri>>(emptyList()) }

    // ActivityResult launcher for picking image
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetMultipleContents()
    ) { uris: List<Uri> ->
        selectedImageUris = uris
    }

    Scaffold (
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Create Listing",
                        color = Color.White,
                        fontSize = 24.sp,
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
    ){ contentPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1F2020))
                .padding(contentPadding)
                .padding(8.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                OutlinedTextField(
                    maxLines = 1,
                    value = title,
                    placeholder = { Text("Title of listing") },
                    onValueChange = { title = it },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    maxLines = 1,
                    value = price,
                    placeholder = { Text("Enter Price") },
                    onValueChange = { price = it },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    placeholder = { Text("Enter the description for the item here.") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                )
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(150.dp)
                        .background(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFF282828)
                        )
                        .clickable(
                            onClick = {
                                launcher.launch("image/*")
                            }
                        )
                ) {
                    if (selectedImageUris.isNotEmpty()) {
                        Image(
                            painter = rememberAsyncImagePainter(selectedImageUris[0]),
                            contentDescription = "Selected Image",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Text(
                            text = "Add Photos\nUse Camera",
                            color = Color.LightGray,
                            fontFamily = inter,
                            fontSize = 12.sp
                        )
                    }
                }
                Button(
                    onClick = {
                        listingViewModel.addListing(
                            list = Listing(
                                title = title,
                                price = price.toFloatOrNull() ?: 0.0f,
                                description = description,
                                creatorId = email,
                            ),
                            imageUris = selectedImageUris,
                            onComplete = { navController.popBackStack() }
                        )
                    },
                    shape = RoundedCornerShape(corner = CornerSize(8.dp)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Create")
                }
            }
        }
    }

}