package com.godlike.rentism.repositories

import android.util.Log
import com.godlike.rentism.models.Chat
import com.godlike.rentism.models.Message
import com.godlike.rentism.models.User
import com.google.android.gms.common.util.CollectionUtils.mapOf
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class ChatRepository {

    private val db = FirebaseFirestore.getInstance().collection("chats")
    private val dbUser = FirebaseFirestore.getInstance().collection("users")

    suspend fun getChatListForUser(email: String): List<User> {

        val chats = db.whereArrayContains("participants", email).get().await()
        val usersSnapshot = mutableListOf<User>()
        for (chat in chats) {
            val participants = chat.get("participants") as? List<String> ?: emptyList()
            val otherId = participants.find { it != email }
            if (otherId == null) return emptyList()
            val documentSnapshot = dbUser.document(otherId).get().await()
            val user = documentSnapshot.toObject(User::class.java)
            if (user != null) usersSnapshot.add(user)
        }
        return usersSnapshot
    }

    fun getMessages(chatId: String): Flow<List<Message>> = callbackFlow {
        val query = db.document(chatId).collection("messages")
            .orderBy("timestamp", Query.Direction.DESCENDING)

        val listener = query.addSnapshotListener { value, error ->
            if (error != null) close(error)
            else trySend(value?.toObjects(Message::class.java) ?: emptyList())
        }
        awaitClose { listener.remove() }
    }

    suspend fun sendMessage(chatId: String, message: Message) {
        val snapshot = db.document(chatId).get().await()
        if (!snapshot.exists()) {
            db.document(chatId)
        }
        db.document(chatId).collection("messages").add(message).await()

    }
}