package com.godlike.rentism.screens.main.chat

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.godlike.rentism.R
import com.godlike.rentism.models.Chat
import com.godlike.rentism.ui.theme.inter
import com.godlike.rentism.viewmodels.ChatListViewModel
import com.godlike.rentism.viewmodels.SharedViewModel

@Composable
fun ChatListScreen(
    email: String,
    navController: NavController,
    sharedViewModel: SharedViewModel,
    chatListViewModel: ChatListViewModel = viewModel()
) {

    val users by chatListViewModel.chatList.collectAsState()

    LaunchedEffect(Unit) {
        chatListViewModel.loadChats(email)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1F2020))
            .padding(8.dp)
    ) {
        LazyColumn(Modifier.fillMaxSize()) {
            items(users) { user ->
                Row(
                    modifier = Modifier
                        .clickable(
                            onClick = {
                                sharedViewModel.addChatUser(user)
                                navController.navigate("chat")
                            }
                        )
                        .fillMaxWidth()
                        .background(
                            shape = RoundedCornerShape(10.dp),
                            color = Color(0xFF282828)
                        )
                        .padding(8.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.profile),
                        contentDescription = "profile",
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape),
                    )
                    Text(
                        text = "${user.firstName} ${user.lastName}",
                        fontSize = 24.sp,
                        fontFamily = inter,
                        color = Color.White,
                    )
                }
            }
        }
    }
}