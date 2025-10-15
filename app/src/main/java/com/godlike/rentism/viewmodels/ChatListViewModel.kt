package com.godlike.rentism.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.godlike.rentism.models.Chat
import com.godlike.rentism.models.User
import com.godlike.rentism.repositories.ChatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ChatListViewModel(private val repository: ChatRepository = ChatRepository()): ViewModel() {

    private val _chatList = MutableStateFlow<List<User>>(emptyList())
    val chatList = _chatList.asStateFlow()

    fun loadChats(email: String) {
        viewModelScope.launch {
            _chatList.value = repository.getChatListForUser(email)
        }
    }
}