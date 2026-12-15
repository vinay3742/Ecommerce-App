package com.vnay.flopkart.screens.cart

import android.widget.Button
import android.widget.Space
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.vnay.flopkart.model.Product

@Composable
fun CartScreen(navController: NavController){
    val cartItems = listOf(
        Product("3","smartphone",999.9,"https://image.pngaaa.com/404/1144404-middle.png")
    )
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text(
            text = "Your Cart",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
            )
        if(cartItems.isEmpty()){
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Your cart is empty",
                    style = MaterialTheme.typography.bodyLarge
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = {
                    /** Handle Button Click **/
                }) {
                    Text("Continue Shopping")
                }
            }
        } else{
            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(cartItems){ item->
                    CartItemCard(
                        item = item,
                        onRemoveItem = {/** Handle Remove Item **/}
                    )
                }
            }
            // Total and checkout section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top=16.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = "Total:", style = MaterialTheme.typography.titleMedium)
                    // call the viewModel to get total price
                    Text(text = "...$",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = {/** Handle Checkout **/},
                    modifier = Modifier.fillMaxWidth().height(50.dp)){
                    Text("CheckOut")
                }
            }
        }
    }
}