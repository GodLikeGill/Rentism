package com.godlike.rentism.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.godlike.rentism.models.Listing
import com.godlike.rentism.models.User

class SharedViewModel: ViewModel() {

    var listing by mutableStateOf<Listing?>(null)
        private set

    var chatUser by mutableStateOf<User?>(null)
        private set

    fun addListing(newListing: Listing) {
        listing = newListing
    }

    fun addChatUser(user: User){
        chatUser = user
    }
}