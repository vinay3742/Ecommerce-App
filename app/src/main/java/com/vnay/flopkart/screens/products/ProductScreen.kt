package com.vnay.flopkart.screens.products

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.vnay.flopkart.model.Product
import com.vnay.flopkart.screens.navigation.Screens
import com.vnay.flopkart.viewmodel.CartViewModel
import com.vnay.flopkart.viewmodel.ProductViewModel

@Composable
fun ProductScreen(
    categoryId : String,
    navController: NavController,
    productViewModel: ProductViewModel = hiltViewModel(),
    cartViewModel: CartViewModel = hiltViewModel()
){
    // Fetch Products from viewModel
    LaunchedEffect(categoryId) {
        productViewModel.fetchProducts(categoryId)
    }


    // Collect the products from the viewModel
    val productState = productViewModel.products.collectAsState()
    val products = productState.value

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
                            cartViewModel.addToCart(product)
                        }
                        )
                }
            }
        }
    }
}