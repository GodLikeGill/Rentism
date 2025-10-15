package com.godlike.rentism.repositories

import android.net.Uri
import android.util.Log
import com.godlike.rentism.models.Listing
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import java.lang.Exception
import java.util.UUID

class ListingRepository {

    private val db = FirebaseFirestore.getInstance().collection("listings")
    private val storage = FirebaseStorage.getInstance()

    suspend fun getAllListing(email: String): List<Listing> {
        val document = db.get().await()
        val listings = document.toObjects(Listing::class.java)
        val filteredListings = listings.filter { it.creatorId != email }
        return filteredListings
    }

    suspend fun getMyListing(email: String): List<Listing> {
        val document = db.whereEqualTo("creatorId", email).get().await()
        return document.toObjects(Listing::class.java)
    }

    suspend fun getFavoriteListings(listIds: List<String>): List<Listing> {
        val result = mutableListOf<Listing>()
        for (listId in listIds) {
            val documentSnapshot = db.document(listId).get().await()
            val listing = documentSnapshot.toObject(Listing::class.java)
            listing?.let { result.add(it) }
        }
        return result
    }

    suspend fun createListing(list: Listing, imageUris: List<Uri>) {
        try {
            val listingId = db.document()
            val imageUrls = mutableListOf<String>()
            for (uri in imageUris) {
                val fileName = "${UUID.randomUUID()}.jpg"
                val reference = storage.reference.child("listings/images/${listingId.id}/$fileName")
                reference.putFile(uri).await()
                val downloadUrl = reference.downloadUrl.await().toString()
                imageUrls.add(downloadUrl)
            }
            val listing = Listing(
                id = listingId.id,
                title = list.title,
                price = list.price,
                description = list.description,
                creatorId = list.creatorId,
                imageUrls = imageUrls
            )
            listingId.set(listing).await()
        } catch (e: Exception) {
            Log.d("TAG", "createListing: $e")
        }
    }
}