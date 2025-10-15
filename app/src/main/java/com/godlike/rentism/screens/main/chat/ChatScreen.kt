@file:OptIn(ExperimentalMaterial3Api::class)

package com.godlike.rentism.screens.main.chat

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.godlike.rentism.models.Message
import com.godlike.rentism.models.User
import com.godlike.rentism.ui.theme.inter
import com.godlike.rentism.viewmodels.ChatViewModel
import com.godlike.rentism.viewmodels.SharedViewModel

@Composable
fun ChatScreen(
    email: String,
    navController: NavController,
    sharedViewModel: SharedViewModel,
    chatViewModel: ChatViewModel = viewModel()
) {

    val user = sharedViewModel.chatUser
    var message by remember { mutableStateOf("") }
    val chatId = if (email < user!!.email) "${email}_${user.email}" else "${user.email}_$email"
    val messages by chatViewModel.messages.collectAsState()

    LaunchedEffect(user, chatId) {
        chatViewModel.listenToMessages(chatId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = user.firstName,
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
            Modifier
                .fillMaxSize()
                .background(Color(0xFF1F2020))
                .padding(contentPadding)
                .padding(8.dp)
        ) {
            Box(Modifier.weight(1f)) {
                LazyColumn(
                    reverseLayout = true,
                    modifier = Modifier.fillMaxSize(),
                    //contentPadding = PaddingValues(vertical = 6.dp),
                ) {
                    items(messages) { msg ->
                        var textAlign = TextAlign.Right
                        var color = Color(0xFF25D366)
                        var alignment = Alignment.CenterEnd
                        if (msg.senderId == user.email) {
                            textAlign = TextAlign.Left
                            color = Color(0xFFF07900)
                            alignment = Alignment.CenterStart
                        }
                        Box(
                            Modifier.fillMaxWidth().padding(top = 4.dp),
                        ) {
                            Text(
                                modifier = Modifier
                                    .background(
                                        shape = RoundedCornerShape(10.dp),
                                        color = color
                                    )
                                    .padding(6.dp)
                                    .align(alignment),
                                text = msg.message,
                                fontSize = 18.sp,
                                fontFamily = inter,
                                color = Color.White,
                                textAlign = textAlign
                            )
                        }
                    }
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
                        focusedContainerColor = Color.Transparent
                    ),
                    modifier = Modifier.weight(0.75f)
                )
                ElevatedButton(
                    onClick = {
                        chatViewModel.sendMessage(
                            chatId = chatId,
                            message = Message(
                                senderId = email,
                                receiverId = user.email,
                                message = message
                            )
                        )
                        message = ""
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