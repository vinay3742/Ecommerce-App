package com.vnay.flopkart.repositories

import android.util.Log
import androidx.compose.animation.core.snap
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.toObjects
import com.vnay.flopkart.model.Category
import com.vnay.flopkart.model.Product
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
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

    suspend fun getProductsByCategory(categoryId:String):List<Product>{
        return try {
            // result will contain a QuerySnapshot of all documents
            // in "products" where "categoryId" matches the
            // provided value
            val result = firestore.collection("products")
                .whereEqualTo("categoryId",categoryId)
                .get()
                .await()

            result.toObjects(Product::class.java).also {
                Log.v("TAGY", "Mapped products: $it")
            }
        } catch (e: Exception){
            emptyList()
        }
    }

    suspend fun getProductById(productId:String): Product?{
        return try {
            val result = firestore.collection("products")
                .document(productId)
                .get()
                .await()

            result.toObject(Product::class.java)
        } catch (e: Exception){
            null
        }
    }

    suspend fun getAllProductsInFirestore():List<Product>{
        return try {
            // Get all products and filter locally(for small datasets)
            val allProducts = firestore.collection("products")
                .get()
                .await()
                .documents
                .mapNotNull { it.toObject(Product::class.java) }

            allProducts
        } catch (e: Exception){
            emptyList()
        }
    }

    suspend fun searchProducts(query:String): List<Product>{
        return try {
            // convert query to lowercase for case-insensitive search
            val searchQuery = query.lowercase()

            // Get all products and filter locally
            val allProducts = firestore.collection("products")
                .get()
                .await()
                .documents
                .mapNotNull { it.toObject(Product::class.java) }

            // Filter products where name contains the query
            allProducts.filter { product->
                product.name.lowercase().contains(searchQuery)
            }
        } catch (e: Exception){
            Log.e("TAGY","Error search product ${e.message}")
            emptyList()
        }
    }
}