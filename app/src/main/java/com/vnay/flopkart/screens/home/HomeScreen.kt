package com.vnay.flopkart.screens.home

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.vnay.flopkart.model.Category
import com.vnay.flopkart.model.Product
import com.vnay.flopkart.screens.navigation.Screens

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeScreen(
    navController: NavController,
    onProfileClick:()-> Unit,
    onCartClick:()-> Unit
    ){

    Scaffold(
        topBar = {MyTopAppBar(onProfileClick, onCartClick)},
        bottomBar = {BottomNavigationBar()}
    ) { paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues)

        ) {
            // Search Section
            val searchQuery = remember { mutableStateOf("") }
            val focusManager = LocalFocusManager.current
            SearchBar(
                query = searchQuery.value,
                onQueryChange = {searchQuery.value = it},
                onSearch = {
                    /** Do the search logic **/
                },
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            )

            // Search Results Section

            // Categories Section
            SectionTitle("Categories","View All") {
                navController.navigate(Screens.CategoryList.route)
            }
            // Mocking the categories
            val categories:List<Category> = listOf(
                Category(1,"Electronics","https://cdn-icons-png.flaticon.com/512/1555/1555401.png"),
                Category(2,"Clothing","https://cdn-icons-png.flaticon.com/512/2935/2935183.png")
            )
            // The Selected Category
            val selectedCategory = remember { mutableStateOf(0) }

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories.size){
                    CategoryChip(
                        icon = categories[it].iconUrl,
                        text = categories[it].name,
                        isSelected = selectedCategory.value == it,
                        onClick = {
                            selectedCategory.value =it
                            /* Do the navigation logic */
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            // Featured Product Section
            Spacer(modifier = Modifier.height(16.dp))
            SectionTitle("Featured","View All") {
                /*TODO() add navigation*/
            }

            val productsList = listOf(
                Product("1","smartphone",999.9,"https://image.pngaaa.com/404/1144404-middle.png"),
                Product("2","laptop",6999.9,"https://www.kindpng.com/picc/m/194-1945580_laptop-windows-10-png-windows-10-laptop-png.png"),
            )

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(productsList){product->
                    FeaturedProductCard(product) {
                        /**  Handle the click event here **/
                    }
                }
            }
        }
    }

}