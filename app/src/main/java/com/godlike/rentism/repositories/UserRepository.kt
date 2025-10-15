package com.godlike.rentism.repositories

import android.net.Uri
import com.godlike.rentism.models.User
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await

class UserRepository() {

    private val db = FirebaseFirestore.getInstance().collection("users")
    private val storage = FirebaseStorage.getInstance()

    suspend fun createUser(user: User, imageUri: Uri): User {
        val fileName = "${user.email}.jpg"
        val reference = storage.reference.child("users/images/$fileName")
        reference.putFile(imageUri).await()
        val imageUrl = reference.downloadUrl.await().toString()
        val updatedUser = User(
            firstName = user.firstName,
            lastName = user.lastName,
            email = user.email,
            imageUrl = imageUrl
        )
        db.document(user.email).set(updatedUser).await()
        return updatedUser
    }

    fun getUser(email: String, onResult: (User?) -> Unit) {
        db.document(email).get()
            .addOnSuccessListener { doc -> onResult(doc.toObject(User::class.java)) }
            .addOnFailureListener { onResult(null) }
    }

    fun removeUserFavoriteListing(email: String, id: String, onResult: (Boolean) -> Unit) {
        db.document(email).update("favorites", FieldValue.arrayRemove(id))
            .addOnSuccessListener { onResult(true) }
            .addOnFailureListener { onResult(false) }
    }

    suspend fun getUserFavorites(email: String): List<String> {
        val snapshot = db.document(email).get().await()
        return snapshot.get("favorites") as? List<String> ?: emptyList()
    }
}