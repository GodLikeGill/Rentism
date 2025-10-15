package com.godlike.rentism.viewmodels

import android.net.Uri
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.godlike.rentism.models.User
import com.godlike.rentism.repositories.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel(
    private val repo: UserRepository = UserRepository()
) : ViewModel() {

    private val _user = mutableStateOf<User?>(null)
    val user: State<User?> = _user

    private val _favoriteListings = MutableStateFlow<List<String>>(emptyList())
    val favoriteListings: StateFlow<List<String>> = _favoriteListings

    fun fetchUser(email: String) {
        repo.getUser(email) { result ->
            _user.value = result
        }
    }

    fun createUser(user: User, imageUri: Uri) {
        viewModelScope.launch {
            _user.value = repo.createUser(user, imageUri)
        }
    }

    fun fetchFavoriteListingIds(email: String) {
        viewModelScope.launch {
            _favoriteListings.value = repo.getUserFavorites(email)
        }
    }
}