package com.godlike.rentism.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.godlike.rentism.models.Message
import com.godlike.rentism.repositories.ChatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ChatViewModel(
    private val repository: ChatRepository = ChatRepository()
) : ViewModel() {

    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages: StateFlow<List<Message>> = _messages.asStateFlow()

    fun listenToMessages(chatId: String) {
        viewModelScope.launch {
            repository.getMessages(chatId).collect { _messages.value = it }
        }
    }

    fun sendMessage(chatId: String, message: Message) {
        viewModelScope.launch {
            repository.sendMessage(chatId, message)
        }
    }
}