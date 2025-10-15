package com.godlike.rentism.viewmodels

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.godlike.rentism.models.Listing
import com.godlike.rentism.repositories.ListingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ListingViewModel(
    private val repository: ListingRepository = ListingRepository()
) : ViewModel() {

    private val _allListings = MutableStateFlow<List<Listing?>>(emptyList())
    val allListings: StateFlow<List<Listing?>> = _allListings.asStateFlow()

    private val _favoriteListings = MutableStateFlow<List<Listing?>>(emptyList())
    val favoriteListings: StateFlow<List<Listing?>> = _favoriteListings.asStateFlow()

    private val _myListing = MutableStateFlow<List<Listing?>>(emptyList())
    val myListing: StateFlow<List<Listing?>> = _myListing.asStateFlow()


    fun fetchAllListings(email: String) {
        viewModelScope.launch {
            _allListings.value = repository.getAllListing(email)
        }
    }

    fun fetchMyListing(email: String) {
        viewModelScope.launch {
            _myListing.value = repository.getMyListing(email)
        }
    }

    fun fetchFavoriteListings(listIds: List<String>) {
        viewModelScope.launch {
            _favoriteListings.value = repository.getFavoriteListings(listIds)
        }
    }

    fun addListing(list: Listing, imageUris: List<Uri>, onComplete: (() -> Unit)? = null) {
        viewModelScope.launch {
            repository.createListing(list, imageUris)
            onComplete?.invoke()
        }
    }
}