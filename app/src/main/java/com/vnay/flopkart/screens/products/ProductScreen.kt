package com.vnay.flopkart.screens.products

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.vnay.flopkart.model.Product
import com.vnay.flopkart.screens.navigation.Screens

@Composable
fun ProductScreen(
    categoryId : String,
    navController: NavController
){
    // Fetch Products from viewModel


    // Collect the products from the viewModel
    val products = listOf(
        Product("1","smartphone",999.9,"https://image.pngaaa.com/404/1144404-middle.png"),
        Product("2","laptop",6999.9,"https://www.kindpng.com/picc/m/194-1945580_laptop-windows-10-png-windows-10-laptop-png.png"),
        Product("3","headphone",69.9,"https://www.kindpng.com/picc/m/194-1945580_laptop-windows-10-png-windows-10-laptop-png.png"),
    )

    // Display the products
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "Category Id: $categoryId",
            style = MaterialTheme.typography.titleLarge,
            modifier =Modifier.padding(16.dp)
        )
        // if the is no product
        if(products.isEmpty()){
            Text("No Products Found")
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
                    .padding(8.dp)
            ) {
                items(products){ product->
                    ProductItem(
                        product = product,
                        onClick = {
                            // Navigate to ProductDetailScreen with the product id
                            navController.navigate(Screens.ProductDetail.createRoute(product.id))
                        },
                        onAddToCart = {
                            // Add the product to cart
                            // Room Database Insertion function
                        }
                        )
                }
            }
        }
    }
}