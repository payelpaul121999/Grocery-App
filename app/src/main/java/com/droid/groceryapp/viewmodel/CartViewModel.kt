package com.egrocery.app.viewmodel

import androidx.lifecycle.ViewModel
import com.egrocery.app.model.CartItem
import com.egrocery.app.model.Product
import com.egrocery.app.model.Samples
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CartViewModel : ViewModel() {

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems = _cartItems.asStateFlow()

    val cartCount get() = _cartItems.value.sumOf { it.quantity }

    fun addToCart(product: Product) {
        _cartItems.update { list ->
            val existing = list.find { it.product.id == product.id }
            if (existing != null) {
                list.map { if (it.product.id == product.id) it.copy(quantity = it.quantity + 1) else it }
            } else {
                list + CartItem(product, 1)
            }
        }
    }

    fun updateQty(productId: String, qty: Int) {
        _cartItems.update { list ->
            if (qty <= 0) list.filter { it.product.id != productId }
            else list.map { if (it.product.id == productId) it.copy(quantity = qty) else it }
        }
    }

    fun clearCart() { _cartItems.value = emptyList() }

    // Pre-populate for demo
    init {
        Samples.products.take(4).forEach { addToCart(it) }
    }
}
