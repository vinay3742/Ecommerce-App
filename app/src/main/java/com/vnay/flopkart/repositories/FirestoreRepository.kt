package com.vnay.flopkart.repositories

import androidx.compose.animation.core.snap
import com.google.firebase.firestore.FirebaseFirestore
import com.vnay.flopkart.model.Category
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class FirestoreRepository @Inject constructor(
    private val firestore: FirebaseFirestore
){
    // Flow: is a cold stream of asynchronous data
    // in kotlin - It only starts running when
    // collected (think like "Live Updates")

    // callbackFlow: lets you turn callback-based
    // code into a flow
    fun getCategoriesFlow(): Flow<List<Category>> =
        callbackFlow {

            val listenerRegistration = firestore
                .collection("categories")
                .addSnapshotListener { snapshot, error ->
                    if(error!=null){
                        println("Error fetching categories: ${error.message}")
                        return@addSnapshotListener
                    }
                    if(snapshot!=null){
                        val categories = snapshot.toObjects(Category::class.java)
                        trySend(categories)
                    }
                }
            // Close the flow when the listener is no longer needed
            awaitClose {
                listenerRegistration.remove()
            }
        }
}