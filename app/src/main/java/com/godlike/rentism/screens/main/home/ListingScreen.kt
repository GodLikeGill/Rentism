@file:OptIn(ExperimentalMaterial3Api::class)

package com.godlike.rentism.screens.main.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.godlike.rentism.R
import com.godlike.rentism.models.Message
import com.godlike.rentism.ui.theme.inter
import com.godlike.rentism.ui.theme.prim_mid
import com.godlike.rentism.viewmodels.ChatViewModel
import com.godlike.rentism.viewmodels.SharedViewModel
import com.godlike.rentism.viewmodels.UserViewModel

@Composable
fun ListingScreen(
    navController: NavController,
    sharedViewModel: SharedViewModel,
    email: String,
    userViewModel: UserViewModel = viewModel(),
    chatViewModel: ChatViewModel = viewModel()
) {

    var message by remember { mutableStateOf("Hi, is this available?") }
    val listing = sharedViewModel.listing
    val user by userViewModel.user

    LaunchedEffect(listing, user) {
        userViewModel.fetchUser(listing?.creatorId ?: "")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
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
        Box(
            Modifier
                .fillMaxSize()
                .background(Color(0xFF1F2020))
                .padding(contentPadding)
        ) {
            Column(modifier = Modifier.padding(8.dp)) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.5f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(
                            model = listing?.imageUrls?.firstOrNull() ?: R.drawable.jordans,
                        ),
                        contentDescription = listing?.title.toString(),
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
                Column(
                    Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    Text(
                        text = listing?.title.toString(),
                        fontFamily = inter,
                        fontSize = 32.sp,
                        color = Color.White
                    )
                    Text(
                        text = listing?.price.toString(),
                        fontFamily = inter,
                        fontSize = 28.sp,
                        color = Color.White
                    )
                    HorizontalDivider(
                        color = Color.Gray,
                        thickness = 2.dp,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                    Text(
                        text = "Description",
                        fontFamily = inter,
                        fontSize = 24.sp,
                        color = Color.White
                    )
                    Text(
                        text = listing?.description.toString(),
                        fontFamily = inter,
                        fontSize = 16.sp,
                        color = Color.White
                    )

                }
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(80.dp)
                            .background(
                                color = prim_mid,
                                shape = RoundedCornerShape(8.dp)
                            )
                    ) {

                    }
                    Column(modifier = Modifier.padding(vertical = 8.dp)) {
                        Text(
                            text = "Seller Information",
                            fontFamily = inter,
                            fontSize = 16.sp,
                            color = Color.White
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.profile),
                                    contentDescription = "profile",
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape),
                                )
                                Text(
                                    text = "${user?.firstName} ${user?.lastName}",
                                    fontFamily = inter,
                                    fontSize = 14.sp,
                                    color = Color.White,
                                    modifier = Modifier.padding(start = 8.dp)
                                )
                            }
                            Text(
                                text = "59 days ago",
                                fontFamily = inter,
                                fontSize = 14.sp,
                                color = Color.White,
                                modifier = Modifier.weight(0.5f),
                                textAlign = TextAlign.End
                            )
                        }
                    }
                    Row {
                        OutlinedTextField(
                            value = message,
                            onValueChange = { message = it },
                            colors = TextFieldDefaults.colors(
                                unfocusedContainerColor = Color.Transparent,
                                unfocusedTextColor = Color.LightGray,
                                focusedTextColor = Color.White,
                            ),
                            modifier = Modifier.weight(0.75f)
                        )
                        ElevatedButton(
                            onClick = {
                                val chatId =
                                    if (email < user!!.email) "${email}_${user!!.email}" else "${user!!.email}_$email"
                                chatViewModel.sendMessage(
                                    chatId = chatId,
                                    message = Message(
                                        senderId = email,
                                        receiverId = user!!.email,
                                        message = message
                                    )
                                )
                            },
                            modifier = Modifier
                                .padding(start = 8.dp)
                                .weight(0.25f)
                                .align(Alignment.CenterVertically)
                        ) {
                            Text("Send")
                        }
                    }
                }
            }
        }
    }


}