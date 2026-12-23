package com.vnay.flopkart.repositories

import android.util.Log
import android.widget.Toast
import com.vnay.flopkart.model.Product
import com.vnay.flopkart.room.CartDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


// Acts as a bridge between ViewModel and Room Database
class CartRepository @Inject constructor(
    private val cartDao: CartDao
) {
    val allCartItems: Flow<List<Product>> = cartDao.getAllCartItems()

    suspend fun addToCart(product: Product){
        val existingItem = cartDao.getCartItemById(product.id)

        if(existingItem!=null){
            Log.v("TAGY", "Product Already Added!")
            cartDao.updateCartItem(product)
        } else{
            cartDao.insertCartItem(product)
            Log.v("TAGY", "Product Added!")
        }
    }

    suspend fun removeFromCart(product: Product){
        cartDao.deleteCartItem(product)
        Log.v("TAGY","Product Removed!")
    }
    suspend fun clearCart(){
        cartDao.clearCart()
    }
}