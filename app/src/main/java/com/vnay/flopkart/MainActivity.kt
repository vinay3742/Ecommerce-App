package com.vnay.flopkart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vnay.flopkart.screens.cart.CartScreen
import com.vnay.flopkart.screens.catergory.CategoryScreen
import com.vnay.flopkart.screens.home.HomeScreen
import com.vnay.flopkart.screens.navigation.Screens
import com.vnay.flopkart.screens.products.ProductDetailScreen
import com.vnay.flopkart.screens.products.ProductScreen
import com.vnay.flopkart.screens.profile.ProfileScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Navigation System
            val navController = rememberNavController()

            // Nav Host: Manages navigation between screens
            NavHost(
                navController = navController,
                startDestination  = "Home"
            ){
                // define routes using composable(){}
                // for each screen you want to support
                composable("Home"){
                    HomeScreen(
                        navController = navController,
                        onProfileClick = { navController.navigate(Screens.ProductDetail.route) },
                        onCartClick = { navController.navigate(Screens.Cart.route) }
                        )
                }
                composable(Screens.Cart.route){
                    CartScreen(navController = navController)
                }
                composable(Screens.Profile.route){
                    ProfileScreen(navController = navController, onSignOut = {})
                }
                composable(Screens.CategoryList.route){
                    CategoryScreen(navController)
                }
                composable(Screens.ProductDetail.route){
                    val productId = it.arguments?.getString("productId")
                    if(productId != null){
                        ProductDetailScreen(productId)
                    }
                }
                composable(Screens.ProductList.route){
                    val categoryId = it.arguments?.getString("categoryId")
                    if(categoryId!=null){
                        ProductScreen(categoryId, navController)
                    }
                }
            }
        }
    }
}
