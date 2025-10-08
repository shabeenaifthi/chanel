package com.example.chanelcomposeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.chanelcomposeapp.data.DataSource
import com.example.chanelcomposeapp.data.Product
import com.example.chanelcomposeapp.screens.*
import com.example.chanelcomposeapp.ui.theme.ChanelComposeAppTheme
import com.example.chanelcomposeapp.ui.theme.ChanelGrey
import com.example.chanelcomposeapp.viewmodels.CartViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ChanelComposeAppTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ChanelApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChanelApp() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val cartViewModel: CartViewModel = viewModel()

    val navigationItems = listOf(
        Screen.Home,
        Screen.Exclusives,
        Screen.Wishlist,
        Screen.Cart,
        Screen.AboutUs,
        Screen.Login
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(Modifier.height(12.dp))
                navigationItems.forEach { screen ->
                    NavigationDrawerItem(
                        label = { Text(screen.title) },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController.navigate(screen.route)
                        },
                        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                    )
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    onMenuClick = {
                        scope.launch {
                            if (drawerState.isClosed) drawerState.open() else drawerState.close()
                        }
                    },
                    onProfileClick = { navController.navigate(Screen.Login.route) }
                )
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Screen.Home.route,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(Screen.Home.route) {
                    HomePage(
                        onProductClick = { productId ->
                            navController.navigate(Screen.ProductDetails.createRoute(productId))
                        },
                        cartViewModel = cartViewModel
                    )
                }
                composable(Screen.ProductDetails.route) { backStackEntry ->
                    val productId = backStackEntry.arguments?.getString("productId")?.toIntOrNull()
                    val product = (DataSource.allProducts + DataSource.exclusiveFragrances +
                            DataSource.exclusiveMakeup + DataSource.exclusiveSkincare)
                        .find { it.id == productId }

                    if (product != null) {
                        ProductDetailsScreen(
                            product = product,
                            navController = navController,
                            cartViewModel = cartViewModel
                        )
                    } else {
                        PlaceholderScreen("Product not found")
                    }
                }
                composable(Screen.Exclusives.route) {
                    ExclusivesScreen(
                        navController = navController,
                        cartViewModel = cartViewModel
                    )
                }
                composable(Screen.Cart.route) {
                    CartScreen(
                        navController = navController,
                        cartViewModel = cartViewModel
                    )
                }
                composable(Screen.Checkout.route) {
                    CheckoutScreen(
                        navController = navController,
                        cartViewModel = cartViewModel
                    )
                }
                composable(Screen.AboutUs.route) {
                    AboutUsScreen()
                }
                composable(Screen.Login.route) {
                    LoginScreen()
                }
                composable(Screen.Wishlist.route) {
                    WishlistScreen(navController = navController, cartViewModel = cartViewModel)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBar(onMenuClick: () -> Unit, onProfileClick: () -> Unit) {
    CenterAlignedTopAppBar(
        title = { Text("C H A N E L", fontWeight = FontWeight.Bold) },
        navigationIcon = {
            IconButton(onClick = onMenuClick) {
                Icon(painter = painterResource(id = R.drawable.ic_menu), contentDescription = "Menu")
            }
        },
        actions = {
            IconButton(onClick = { /*TODO*/ }) {
                Icon(painter = painterResource(id = R.drawable.ic_search), contentDescription = "Search")
            }
            IconButton(onClick = onProfileClick) {
                Icon(painter = painterResource(id = R.drawable.ic_person), contentDescription = "Profile")
            }
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.background
        )
    )
}

@Composable
fun HomePage(onProductClick: (Int) -> Unit, cartViewModel: CartViewModel) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            FullWidthPromoCard(
                imageRes = R.drawable.front_cover,
                title = "BLEU DE CHANEL",
                subtitle = "THE NEW EAU DE PARFUM",
                buttonText = "DISCOVER THE NEW FRAGRANCE"
            )
        }
        item {
            BestsellersSection(
                products = DataSource.allProducts,
                onProductClick = onProductClick,
                cartViewModel = cartViewModel
            )
        }
        item {
            FullWidthPromoCard(
                imageRes = R.drawable.img_two,
                title = "LES FRAGRANCE DE CHANEL",
                subtitle = "A fragrance collection that embodies the House...",
                buttonText = "SHOP NOW"
            )
        }
        item {
            FullWidthPromoCard(
                imageRes = R.drawable.img_one,
                title = "COCO MADEMOISELLE FRAGRANCE PRIMER",
                subtitle = "A water-based body mist...",
                buttonText = "DISCOVER"
            )
        }
        item { ShopByCategorySection() }
        item { Footer() }
    }
}

@Composable
fun FullWidthPromoCard(imageRes: Int, title: String, subtitle: String, buttonText: String) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = title,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1.5f),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedButton(
            onClick = { /* TODO */ },
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurfaceVariant)
        ) {
            Text(buttonText, color = MaterialTheme.colorScheme.onBackground)
        }
    }
}

@Composable
fun BestsellersSection(
    products: List<Product>,
    onProductClick: (Int) -> Unit,
    cartViewModel: CartViewModel
) {
    val wishlistItems by cartViewModel.wishlistItems.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "FRAGRANCE BESTSELLERS",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(products) { product ->
                ProductCard(
                    product = product,
                    isWishlisted = wishlistItems.contains(product.id),
                    onProductClick = { onProductClick(product.id) },
                    onAddToCartClick = { cartViewModel.addProduct(product) },
                    onToggleWishlist = { cartViewModel.toggleWishlist(product) }
                )
            }
        }
    }
}

@Composable
fun ProductCard(
    product: Product,
    isWishlisted: Boolean,
    onProductClick: () -> Unit,
    onAddToCartClick: () -> Unit,
    onToggleWishlist: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(150.dp)
            .clickable(onClick = onProductClick)
    ) {
        Box {
            Image(
                painter = painterResource(id = product.imageRes),
                contentDescription = product.name,
                modifier = Modifier.size(150.dp),
                contentScale = ContentScale.Crop
            )
            IconButton(
                onClick = onToggleWishlist,
                modifier = Modifier.align(Alignment.TopEnd)
            ) {
                Icon(
                    imageVector = if (isWishlisted) Icons.Filled.Star else Icons.Outlined.StarBorder,
                    contentDescription = "Add to Wishlist",
                    tint = if (isWishlisted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = product.name, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Text(
            text = product.price,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(vertical = 4.dp)
        )
        Button(
            onClick = onAddToCartClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.onBackground,
                contentColor = MaterialTheme.colorScheme.background
            ),
            shape = MaterialTheme.shapes.small
        ) {
            Text("Add to bag")
        }
    }
}

@Composable
fun ShopByCategorySection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "SHOP BY CATEGORY",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            CategoryItem(imageRes = R.drawable.women, name = "WOMEN", modifier = Modifier.weight(1f))
            CategoryItem(imageRes = R.drawable.men, name = "MEN", modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun CategoryItem(imageRes: Int, name: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = name,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = name,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
fun Footer() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.onBackground)
            .padding(16.dp)
    ) {
        Text(
            text = "CHANEL",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.background,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Row(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.weight(1f)) {
                FooterLinkColumn(
                    title = "EXPLORE CHANEL.COM",
                    links = listOf("Haute Couture", "Fashion", "High Jewelry", "Fine Jewelry", "Watches")
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                FooterLinkColumn(
                    title = "ONLINE SERVICES",
                    links = listOf("Payment Methods", "Shipping Options", "My Account", "Returns", "FAQ")
                )
            }
        }
        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun FooterLinkColumn(title: String, links: List<String>) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.background
        )
        Spacer(modifier = Modifier.height(8.dp))
        links.forEach { link ->
            Text(
                text = link,
                style = MaterialTheme.typography.bodyMedium,
                color = ChanelGrey,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    ChanelComposeAppTheme {
        ChanelApp()
    }
}




