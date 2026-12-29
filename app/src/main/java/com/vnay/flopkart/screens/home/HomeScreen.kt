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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.vnay.flopkart.model.Category
import com.vnay.flopkart.model.Product
import com.vnay.flopkart.screens.navigation.Screens
import com.vnay.flopkart.viewmodel.CategoryViewModel
import com.vnay.flopkart.viewmodel.ProductViewModel
import com.vnay.flopkart.viewmodel.SearchViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeScreen(
    navController: NavController,
    onProfileClick:()-> Unit,
    onCartClick:()-> Unit,
    productViewModel: ProductViewModel = hiltViewModel(),
    categoryViewModel: CategoryViewModel = hiltViewModel(),
    searchViewModel: SearchViewModel = hiltViewModel()
    ){

    Scaffold(
        topBar = {MyTopAppBar(onProfileClick, onCartClick)},
        bottomBar = {BottomNavigationBar(navController)}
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
                    searchViewModel.searchProducts(searchQuery.value)
                    focusManager.clearFocus()
                },
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            )

            // Search Results Section
            if(searchQuery.value.isNotBlank()){
                SearchResultSection(navController)
            }

            // Categories Section
            SectionTitle("Categories","View All") {
                navController.navigate(Screens.CategoryList.route)
            }
            // Mocking the categories
            val categoriesState = categoryViewModel.categories.collectAsState()
            val categories = categoriesState.value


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
                            selectedCategory.value = categories[it].id
                            /* Do the navigation logic */
                            navController.navigate(
                                Screens.ProductList.createRoute(selectedCategory.value.toString())
                            )
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            // Featured Product Section
            Spacer(modifier = Modifier.height(16.dp))
            SectionTitle("Featured","View All") {
                navController.navigate(
                    Screens.CategoryList.route
                )
            }

            // fetch products when the screen is first displayed
            productViewModel.getAllProductsInFirestore()
            val allProductsState = productViewModel.allProducts.collectAsState()
            val allProductsFound = allProductsState.value

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(allProductsFound){product->
                    FeaturedProductCard(product) {
                        /**  Handle the click event here **/
                        navController.navigate(
                            Screens.ProductDetail.createRoute(product.id)
                        )
                    }
                }
            }
        }
    }

}