package com.vnay.flopkart.viewmodel

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vnay.flopkart.model.Product
import com.vnay.flopkart.repositories.FirestoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: FirestoreRepository
): ViewModel() {
    private val _searchResults = MutableStateFlow<List<Product>>(emptyList())
    val searchResult: MutableStateFlow<List<Product>> = _searchResults

    private val _isSearching = MutableStateFlow(false)
    val isSearching: MutableStateFlow<Boolean> get() = _isSearching

    fun searchProducts(query: String){
        if(query.isBlank()){
            _searchResults.value = emptyList()
            _isSearching.value = false
            return
        }

        _isSearching.value = true
        viewModelScope.launch {
            _searchResults.value = repository.searchProducts(query)
            _isSearching.value = false
        }
    }
}