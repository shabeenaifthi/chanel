package com.example.chanelcomposeapp.screens

import android.util.Patterns
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.chanelcomposeapp.data.CartItem
import com.example.chanelcomposeapp.viewmodels.CartViewModel
import java.text.NumberFormat
import java.util.Locale

private enum class CheckoutStep { ACCOUNT, DELIVERY, BILLING }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    navController: NavController,
    cartViewModel: CartViewModel
) {
    var currentStep by remember { mutableStateOf(CheckoutStep.ACCOUNT) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("CHECKOUT", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            item {
                CheckoutStep(
                    title = "1. ACCOUNT",
                    isCurrent = currentStep == CheckoutStep.ACCOUNT
                ) {
                    AccountSection(onContinue = { currentStep = CheckoutStep.DELIVERY })
                }
                Divider()
            }
            item {
                CheckoutStep(
                    title = "2. DELIVERY METHOD",
                    isCurrent = currentStep == CheckoutStep.DELIVERY,
                    isCompleted = currentStep.ordinal > CheckoutStep.DELIVERY.ordinal
                ) {
                    DeliveryMethodSection(onContinue = { currentStep = CheckoutStep.BILLING })
                }
                Divider()
            }
            item {
                CheckoutStep(
                    title = "3. BILLING",
                    isCurrent = currentStep == CheckoutStep.BILLING,
                    isCompleted = currentStep.ordinal > CheckoutStep.BILLING.ordinal
                ) {
                    // Placeholder for Billing UI
                    Text("Billing information goes here.", modifier = Modifier.padding(16.dp))
                }
                Divider()
            }
            item {
                OrderSummarySection(cartViewModel = cartViewModel)
            }
        }
    }
}

// --- NEW COMPOSABLE FOR A SINGLE PRODUCT ROW IN THE SUMMARY ---
@Composable
fun SummaryProductRow(item: CartItem) {
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale.US)
    val totalItemPrice = (item.product.price.removePrefix("$").toDoubleOrNull() ?: 0.0) * item.quantity

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = item.product.imageRes),
            contentDescription = item.product.name,
            modifier = Modifier.size(80.dp),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(item.product.name, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
            Text("QTY: ${item.quantity}", style = MaterialTheme.typography.bodySmall)
        }
        Text(currencyFormat.format(totalItemPrice), fontWeight = FontWeight.SemiBold)
    }
}


// --- UPDATED OrderSummarySection with IMAGES ---
@Composable
fun OrderSummarySection(cartViewModel: CartViewModel) {
    val cartItems by cartViewModel.cartItems.collectAsStateWithLifecycle()
    val subtotal by cartViewModel.subtotal.collectAsStateWithLifecycle()
    val wrapping by cartViewModel.selectedWrappingOption.collectAsStateWithLifecycle()
    val samples by cartViewModel.selectedSamplesState.collectAsStateWithLifecycle()
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale.US)

    Column(modifier = Modifier.padding(vertical = 16.dp)) {
        Text("ORDER SUMMARY", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        // Display each product with an image
        cartItems.forEach { item ->
            SummaryProductRow(item = item)
        }
        Divider(modifier = Modifier.padding(vertical = 16.dp))

        // Subtotal and Total
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Subtotal")
            Text(currencyFormat.format(subtotal))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("TOTAL", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
            Text(currencyFormat.format(subtotal), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
        }
        Spacer(modifier = Modifier.height(24.dp))

        // Display wrapping option with image
        Text("WRAPPING", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = wrapping.imageRes),
                contentDescription = wrapping.title,
                modifier = Modifier.size(60.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(wrapping.title, fontWeight = FontWeight.SemiBold)
                Text(wrapping.description, style = MaterialTheme.typography.bodySmall)
            }
        }
        Spacer(modifier = Modifier.height(24.dp))

        // Display selected samples with images
        if (samples.include && samples.samples.isNotEmpty()) {
            Text("COMPLIMENTARY SAMPLES", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
            Spacer(modifier = Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                samples.samples.forEach { sample ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = sample.imageRes),
                            contentDescription = sample.name,
                            modifier = Modifier.size(50.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(sample.name, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

// --- Other composables for CheckoutScreen are unchanged ---
@Composable
fun CheckoutStep(
    title: String,
    isCurrent: Boolean,
    isCompleted: Boolean = false,
    content: @Composable () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = if (isCurrent || isCompleted) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        AnimatedVisibility(visible = isCurrent) {
            content()
        }
    }
}

@Composable
fun AccountSection(onContinue: () -> Unit) {
    var email by remember { mutableStateOf("") }
    Column(modifier = Modifier.padding(bottom = 16.dp)) {
        Text("Enter your email to continue as a guest or log in to your personal account.")
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onContinue,
            modifier = Modifier.fillMaxWidth(),
            enabled = email.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
        ) {
            Text("CONTINUE")
        }
    }
}

@Composable
fun DeliveryMethodSection(onContinue: () -> Unit) {
    Column(modifier = Modifier.padding(bottom = 16.dp)) {
        Text("Please select a delivery method below.")
        // Placeholder for Delivery UI
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onContinue, modifier = Modifier.fillMaxWidth()) {
            Text("CONTINUE TO BILLING")
        }
    }
}