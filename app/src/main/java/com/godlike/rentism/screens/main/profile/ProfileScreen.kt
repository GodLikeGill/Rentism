package com.godlike.rentism.screens.main.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.godlike.rentism.R
import com.godlike.rentism.ui.theme.inter
import com.godlike.rentism.ui.theme.prim_dark
import com.godlike.rentism.ui.theme.prim_light
import com.godlike.rentism.ui.theme.prim_mid
import com.godlike.rentism.viewmodels.UserViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun ProfileScreen(
    navController: NavController,
    email: String,
    viewModel: UserViewModel = viewModel(),
) {
    val user by viewModel.user
    LaunchedEffect(email) {
        viewModel.fetchUser(email)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(prim_dark)
            .padding(8.dp)
    ) {
        Column(
            modifier = Modifier
                .background(
                    color = prim_mid,
                    shape = RoundedCornerShape(16.dp),
                )
                .padding(8.dp),
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Image(
                    painter = rememberAsyncImagePainter(model = user?.imageUrl ?: R.drawable.profile),
                    contentDescription = "profile",
                    modifier = Modifier
                        .clip(CircleShape)
                        .fillMaxWidth(0.5f)
                        .aspectRatio(1f)
                        .background(prim_light)
                )
                Text(
                    text = "Name: ${user?.firstName} ${user?.lastName}",
                    fontFamily = inter,
                    fontSize = 20.sp,
                    color = Color.White,
                )
                Text(
                    text = "Email: ${user?.email}",
                    fontFamily = inter,
                    fontSize = 20.sp,
                    color = Color.White,
                )
            }
        }
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
                ) {
                OutlinedButton(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        navController.navigate("myListings")
                    }
                ) {
                    Text(text = "My Listings")
                }
            }
            Button(
                onClick = {
                    Firebase.auth.signOut()
                    navController.popBackStack()
                    navController.navigate("welcome")
                }) {
                Text("Logout")
            }
        }
    }
}