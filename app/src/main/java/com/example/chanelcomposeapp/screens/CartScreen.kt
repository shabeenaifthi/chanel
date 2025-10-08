package com.example.chanelcomposeapp.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.chanelcomposeapp.R
import com.example.chanelcomposeapp.Screen
import com.example.chanelcomposeapp.data.CartItem
import com.example.chanelcomposeapp.data.Sample
import com.example.chanelcomposeapp.viewmodels.CartViewModel
import com.example.chanelcomposeapp.viewmodels.WrappingOption
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    navController: NavController,
    cartViewModel: CartViewModel
) {
    val cartItems by cartViewModel.cartItems.collectAsStateWithLifecycle()
    val subtotal by cartViewModel.subtotal.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("SHOPPING BAG", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        bottomBar = {
            Column(modifier = Modifier.background(MaterialTheme.colorScheme.background)) {
                CartSummarySection(subtotal = subtotal)
                Button(
                    onClick = { navController.navigate(Screen.Checkout.route) }, // Updated Action
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = MaterialTheme.shapes.small
                ) {
                    Text("CONTINUE TO CHECKOUT")
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(bottom = 80.dp)
        ) {
            if (cartItems.isEmpty()) {
                item {
                    Text(
                        text = "Your shopping bag is empty.",
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp)
                    )
                }
            } else {
                items(cartItems) { item ->
                    CartItemRow(
                        item = item,
                        onIncrease = { cartViewModel.increaseQuantity(item) },
                        onDecrease = { cartViewModel.decreaseQuantity(item) },
                        onRemove = { cartViewModel.removeProduct(item) }
                    )
                    Divider()
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
            item { WrappingOptionsSection(cartViewModel = cartViewModel) }
            item { Divider(modifier = Modifier.padding(vertical = 16.dp)) }
            item { GiftMessageSection(cartViewModel = cartViewModel) }
            item { Divider(modifier = Modifier.padding(vertical = 16.dp)) }
            item { ExclusiveSamplesSection(cartViewModel = cartViewModel) }
        }
    }
}

@Composable
fun WrappingOptionsSection(cartViewModel: CartViewModel) {
    val options = cartViewModel.wrappingOptions
    val selectedOption by cartViewModel.selectedWrappingOption.collectAsStateWithLifecycle()

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text("WRAPPING OPTIONS", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        options.forEach { option ->
            SelectableOptionRow(
                isSelected = selectedOption == option,
                onClick = { cartViewModel.selectWrappingOption(option) },
                imageRes = option.imageRes,
                title = option.title,
                description = option.description
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun GiftMessageSection(cartViewModel: CartViewModel) {
    val giftState by cartViewModel.giftMessageState.collectAsStateWithLifecycle()

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text("GIFT MESSAGE", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        RadioOption(text = "Do not include a card", selected = giftState.option == 0, onClick = { cartViewModel.updateGiftMessageOption(0) })
        RadioOption(text = "Include a blank card", selected = giftState.option == 1, onClick = { cartViewModel.updateGiftMessageOption(1) })
        RadioOption(text = "Write a message", selected = giftState.option == 2, onClick = { cartViewModel.updateGiftMessageOption(2) })
        if (giftState.option == 2) {
            OutlinedTextField(
                value = giftState.message,
                onValueChange = { cartViewModel.updateGiftMessageText(it) },
                label = { Text("Enter your message here") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                maxLines = 4
            )
        }
    }
}

@Composable
fun ExclusiveSamplesSection(cartViewModel: CartViewModel) {
    val samplesState by cartViewModel.selectedSamplesState.collectAsStateWithLifecycle()
    val allSamples = cartViewModel.availableSamples

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text("EXCLUSIVE SAMPLES", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text(
            "Choose up to 2 complimentary samples with every order.",
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        RadioOption(
            text = "Do not include samples", selected = !samplesState.include,
            onClick = { cartViewModel.setIncludeSamples(false) }
        )
        RadioOption(
            text = "Select your samples (${samplesState.samples.size}/2)", selected = samplesState.include,
            onClick = { cartViewModel.setIncludeSamples(true) }
        )

        if (samplesState.include) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                allSamples.take(2).forEach { sample ->
                    SampleCard(
                        sample = sample,
                        isSelected = samplesState.samples.contains(sample),
                        onSelect = { cartViewModel.toggleSampleSelection(sample) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}


// --- HELPER COMPOSABLES THAT WERE MISSING ---

@Composable
fun CartItemRow(
    item: CartItem,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onRemove: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = item.product.imageRes),
            contentDescription = item.product.name,
            modifier = Modifier.size(100.dp),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = item.product.name, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyLarge)
            Text(text = item.product.price, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedIconButton(onClick = onDecrease, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.Remove, contentDescription = "Decrease quantity")
                }
                Text(
                    text = "${item.quantity}",
                    modifier = Modifier.padding(horizontal = 12.dp),
                    fontWeight = FontWeight.Bold
                )
                OutlinedIconButton(onClick = onIncrease, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.Add, contentDescription = "Increase quantity")
                }
            }
        }
        TextButton(onClick = onRemove) {
            Text("Remove", color = MaterialTheme.colorScheme.error)
        }
    }
}

@Composable
fun CartSummarySection(subtotal: Double) {
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale.US)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Subtotal", style = MaterialTheme.typography.bodyLarge)
            Text(currencyFormat.format(subtotal), style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("TOTAL", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold)
            Text(currencyFormat.format(subtotal), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold)
        }
    }
}


@Composable
fun SelectableOptionRow(isSelected: Boolean, onClick: () -> Unit, imageRes: Int, title: String, description: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                BorderStroke(
                    1.dp,
                    if (isSelected) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.outline
                ),
                shape = MaterialTheme.shapes.small
            )
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = isSelected, onClick = onClick)
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = title,
            modifier = Modifier.size(60.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(title, fontWeight = FontWeight.Bold)
            Text(description, style = MaterialTheme.typography.bodySmall)
            Text("COMPLIMENTARY", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }
    }
}

@Composable
fun RadioOption(text: String, selected: Boolean, onClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        RadioButton(selected = selected, onClick = onClick)
        Text(text, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun SampleCard(sample: Sample, isSelected: Boolean, onSelect: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .border(
                BorderStroke(
                    1.dp,
                    if (isSelected) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.outline
                ), shape = MaterialTheme.shapes.small
            )
            .alpha(if (isSelected) 1f else 0.7f)
            .clickable(onClick = onSelect)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = sample.imageRes),
            contentDescription = sample.name,
            modifier = Modifier
                .height(80.dp)
                .padding(bottom = 8.dp)
        )
        Text(sample.name, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold, fontSize = 12.sp, lineHeight = 14.sp)
        Text(sample.description, textAlign = TextAlign.Center, fontSize = 10.sp)
    }
}