package com.example.chanelcomposeapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.chanelcomposeapp.Footer
import com.example.chanelcomposeapp.data.DataSource
import com.example.chanelcomposeapp.data.Product
import com.example.chanelcomposeapp.viewmodels.CartViewModel

@Composable
fun WishlistScreen(
    navController: NavController,
    cartViewModel: CartViewModel
) {
    val wishlistProductIds by cartViewModel.wishlistItems.collectAsStateWithLifecycle()
    // Get the full product objects from the IDs
    val allProducts = (DataSource.allProducts + DataSource.exclusiveFragrances +
            DataSource.exclusiveMakeup + DataSource.exclusiveSkincare)
    val wishlistProducts = allProducts.filter { wishlistProductIds.contains(it.id) }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(2) }) {
            WishlistHeader()
        }

        if (wishlistProducts.isEmpty()) {
            item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(2) }) {
                Text(
                    text = "Your wishlist is currently empty.",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 48.dp)
                )
            }
        } else {
            items(wishlistProducts) { product ->
                WishlistItemCard(
                    product = product,
                    onAddToCart = { cartViewModel.addProduct(product) },
                    onRemoveFromWishlist = { cartViewModel.toggleWishlist(product) }
                )
            }
        }

        item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(2) }) {
            // This is a placeholder for the expandable sections.
            // You can reuse the ExpandableFooterSections() from AboutUsScreen here if you want.
            Spacer(modifier = Modifier.height(32.dp))
        }

        item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(2) }) {
            Footer()
        }
    }
}

@Composable
private fun WishlistHeader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("WISHLIST", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Sign in or create an account to access your wishlist from anywhere.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            TextButton(onClick = { /* TODO: Share Wishlist */ }) {
                Text("Share your wishlist")
            }
            TextButton(onClick = { /* TODO: Print Wishlist */ }) {
                Text("Print your wishlist")
            }
        }
    }
}

@Composable
private fun WishlistItemCard(
    product: Product,
    onAddToCart: () -> Unit,
    onRemoveFromWishlist: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box {
            // Using the same ProductCard from MainActivity for consistency
            // but we'll build a simpler one as seen in the video
            com.example.chanelcomposeapp.ProductCard(
                product = product,
                isWishlisted = true,
                onProductClick = { /* Can navigate to product details */ },
                onAddToCartClick = onAddToCart,
                onToggleWishlist = onRemoveFromWishlist
            )
        }
    }
}