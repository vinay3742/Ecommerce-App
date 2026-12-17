package com.vnay.flopkart.screens.navigation

sealed class Screens(val route:String) {

    // Define screen routes for navigation in Compose
    // Each object represents a screen in the app's nav graph
    object Home:Screens("Home")
    object Cart: Screens("Cart")

    object ProductDetail: Screens("product_detail/{productId}"){
        fun createRoute(productId:String) = "product_detail/$productId"
    }

    object Profile: Screens("Profile")

    object ProductList: Screens("product_list/{categoryId}"){
        fun createRoute(categoryId:String) = "product_list/$categoryId"
    }

    object CategoryList: Screens("category_list")

    object Login: Screens("Login")
    object SignUp: Screens("SignUp")
}