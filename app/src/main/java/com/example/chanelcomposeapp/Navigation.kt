// In Navigation.kt
package com.example.chanelcomposeapp

sealed class Screen(val route: String, val title: String) {
    object Home : Screen("home", "Home")
    object ProductDetails : Screen("product_details/{productId}", "Product Details") {
        fun createRoute(productId: Int) = "product_details/$productId"
    }
    object Exclusives : Screen("exclusives", "Exclusives")
    object AboutUs : Screen("about_us", "About Us")
    object Cart : Screen("cart", "Cart")
    object Checkout : Screen("checkout", "Checkout")
    object Login : Screen("login", "Login")
    object Wishlist : Screen("wishlist", "Wishlist")
}
