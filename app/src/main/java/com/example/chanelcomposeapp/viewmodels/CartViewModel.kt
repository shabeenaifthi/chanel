package com.example.chanelcomposeapp.viewmodels

import androidx.lifecycle.ViewModel
import com.example.chanelcomposeapp.R
import com.example.chanelcomposeapp.data.CartItem
import com.example.chanelcomposeapp.data.Product
import com.example.chanelcomposeapp.data.Sample
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Data classes to represent user's choices
data class WrappingOption(val title: String, val description: String, val imageRes: Int)
data class GiftMessageState(val option: Int = 0, val message: String = "")
data class SelectedSamplesState(val include: Boolean = true, val samples: List<Sample> = emptyList())

class CartViewModel : ViewModel() {

    // --- WISHLIST STATE ---
    private val _wishlistItems = MutableStateFlow<Set<Int>>(emptySet())
    val wishlistItems: StateFlow<Set<Int>> = _wishlistItems.asStateFlow()

    // --- CART STATE ---
    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    private val _subtotal = MutableStateFlow(0.0)
    val subtotal: StateFlow<Double> = _subtotal.asStateFlow()

    // --- ORDER OPTIONS STATE ---
    val wrappingOptions = listOf(
        WrappingOption("THE ESSENTIAL", "An organic cotton pouch placed directly in a shipping box.", R.drawable.es),
        WrappingOption("THE CLASSIC", "Presented in a signature black-and-white box or bag.", R.drawable.cl)
    )
    private val _selectedWrappingOption = MutableStateFlow(wrappingOptions[1]) // Default to "The Classic"
    val selectedWrappingOption: StateFlow<WrappingOption> = _selectedWrappingOption.asStateFlow()

    private val _giftMessageState = MutableStateFlow(GiftMessageState())
    val giftMessageState: StateFlow<GiftMessageState> = _giftMessageState.asStateFlow()

    val availableSamples = listOf(
        Sample(1, "CHANCE EAU SPLENDIDE", "Eau de Parfum Spray", R.drawable.s_one),
        Sample(2, "COCO MADEMOISELLE", "Eau de Parfum Spray", R.drawable.s_two),
        Sample(3, "BLEU DE CHANEL", "Parfum Spray", R.drawable.s_three),
        Sample(4, "HYDRA BEAUTY", "Micro Sérum", R.drawable.s_four),
        Sample(5, "N°1 DE CHANEL", "Revitalizing Serum", R.drawable.s_five),
        Sample(6, "LE LIFT", "PRO Crème Volume", R.drawable.s_six)
    )
    private val _selectedSamplesState = MutableStateFlow(SelectedSamplesState())
    val selectedSamplesState: StateFlow<SelectedSamplesState> = _selectedSamplesState.asStateFlow()


    // --- WISHLIST FUNCTIONS ---
    fun isProductInWishlist(product: Product): Boolean {
        return _wishlistItems.value.contains(product.id)
    }

    fun toggleWishlist(product: Product) {
        _wishlistItems.update { currentWishlist ->
            if (currentWishlist.contains(product.id)) {
                currentWishlist - product.id
            } else {
                currentWishlist + product.id
            }
        }
    }

    // --- CART FUNCTIONS ---
    fun addProduct(product: Product) {
        _cartItems.update { currentList ->
            val existingItem = currentList.find { it.product.id == product.id }
            if (existingItem != null) {
                currentList.map {
                    if (it.product.id == product.id) it.copy(quantity = it.quantity + 1) else it
                }
            } else {
                currentList + CartItem(product = product, quantity = 1)
            }
        }
        updateSubtotal()
    }

    fun removeProduct(cartItem: CartItem) {
        _cartItems.update { it.filterNot { item -> item.product.id == cartItem.product.id } }
        updateSubtotal()
    }

    fun increaseQuantity(cartItem: CartItem) {
        _cartItems.update { currentList ->
            currentList.map {
                if (it.product.id == cartItem.product.id) it.copy(quantity = it.quantity + 1) else it
            }
        }
        updateSubtotal()
    }

    fun decreaseQuantity(cartItem: CartItem) {
        _cartItems.update { currentList ->
            val itemToUpdate = currentList.find { it.product.id == cartItem.product.id }
            if (itemToUpdate != null && itemToUpdate.quantity > 1) {
                currentList.map {
                    if (it.product.id == cartItem.product.id) it.copy(quantity = it.quantity - 1) else it
                }
            } else {
                currentList.filterNot { it.product.id == cartItem.product.id }
            }
        }
        updateSubtotal()
    }

    private fun updateSubtotal() {
        val newSubtotal = _cartItems.value.sumOf { item ->
            val price = item.product.price.removePrefix("$").toDoubleOrNull() ?: 0.0
            price * item.quantity
        }
        _subtotal.value = newSubtotal
    }

    // --- ORDER OPTIONS FUNCTIONS ---
    fun selectWrappingOption(option: WrappingOption) {
        _selectedWrappingOption.value = option
    }

    fun updateGiftMessageOption(option: Int) {
        _giftMessageState.update { it.copy(option = option) }
    }

    fun updateGiftMessageText(text: String) {
        _giftMessageState.update { it.copy(message = text) }
    }

    fun setIncludeSamples(include: Boolean) {
        _selectedSamplesState.update {
            if (!include) {
                it.copy(include = false, samples = emptyList())
            } else {
                it.copy(include = true)
            }
        }
    }

    fun toggleSampleSelection(sample: Sample) {
        _selectedSamplesState.update { currentState ->
            val currentSamples = currentState.samples.toMutableList()
            if (currentSamples.contains(sample)) {
                currentSamples.remove(sample)
            } else {
                if (currentSamples.size < 2) {
                    currentSamples.add(sample)
                }
            }
            currentState.copy(samples = currentSamples)
        }
    }
}