package com.vnay.flopkart.screens.products

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.rememberAsyncImagePainter
import com.vnay.flopkart.model.Product
import com.vnay.flopkart.screens.navigation.Screens

@Composable
fun ProductDetailScreen(
    productId:String
){
    // Fetch the product details when the screen is
    // first displayed


    // Collect the product details from the viewModel
    val myDummyProduct = Product("1","smartphone",999.9,"https://image.pngaaa.com/404/1144404-middle.png")

    if(myDummyProduct == null){
        Text("Product Not Found!")
    } else{
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp)
        ) {
            // Product Image
            Image(
                painter = rememberAsyncImagePainter(
                    model = myDummyProduct.imageUrl,
                    contentScale = ContentScale.Crop
                ),
                contentDescription = "Product Image",
                modifier = Modifier.fillMaxWidth().height(300.dp)
                    .clip(RoundedCornerShape(12.dp))
            )
            Spacer(modifier = Modifier.height(16.dp))
            // Product Name
            Text(
                text = myDummyProduct.name,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            // Product Price
            Text(
                text = "${myDummyProduct.price}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))
            // Product Description
            Text(
                text = myDummyProduct.categoryId ?: "No Description found",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        IconButton(
            onClick = {},  // Handle add to cart event
            modifier = Modifier.padding(16.dp)
                .background(color= MaterialTheme.colorScheme.primary, shape = CircleShape)
        ) {
            Icon(
                imageVector = Icons.Default.ShoppingBag,
                contentDescription = "Add To Cart",
                tint = Color.White
            )
        }
    }
}