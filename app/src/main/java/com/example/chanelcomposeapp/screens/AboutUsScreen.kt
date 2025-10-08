package com.example.chanelcomposeapp.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chanelcomposeapp.Footer
import com.example.chanelcomposeapp.R
import androidx.compose.foundation.background





@Composable
fun AboutUsScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        item { HeroSection() }
        item { ContentSection() }
        item {
            Image(
                painter = painterResource(id = R.drawable.about),
                contentDescription = "Fondation Chanel Content",
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.8f),
                contentScale = ContentScale.Crop
            )
        }
        item { ExpandableFooterSections() }
        item { Footer() }
    }
}

@Composable
private fun HeroSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ab),
            contentDescription = "Fondation Chanel",
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1.2f),
            contentScale = ContentScale.Crop
        )
        Text(
            text = "FONDATION\nCHANEL",
            color = Color.White,
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun ContentSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "FONDATION CHANEL IS COMMITTED TO WOMEN AND ADOLESCENT GIRLS",
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Since 2011, Fondation CHANEL has worked in solidarity with its not-for-profit partners to create conditions for women and girls to be free to shape their own destiny.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            lineHeight = 22.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Through multi-year, specialised support, Fondation CHANEL adapts global strategies to local realities, offering tailored resources, connecting critical channels and amplifying community-led solutions.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            lineHeight = 22.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        TextButton(onClick = { /*TODO*/ }) {
            Text("DISCOVER")
        }
    }
}

@Composable
private fun ExpandableFooterSections() {
    Column {
        ExpandableRow(
            title = "CONTACT AN ADVISOR",
            content = "CHANEL Client Care is available Monday to Sunday, 7 AM to 12 AM ET. To answer all your questions, please email us, call 1.800.550.0005 or live chat with a CHANEL Advisor."
        )
        Divider()
        ExpandableRow(
            title = "FIND A STORE",
            content = "Enter a location to find the closest CHANEL stores."
        )
        Divider()
        ExpandableRow(
            title = "NEWSLETTER",
            content = "Subscribe to receive news from CHANEL."
        )
        Divider()
    }
}

@Composable
private fun ExpandableRow(title: String, content: String) {
    var isExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { isExpanded = !isExpanded }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = title, fontWeight = FontWeight.SemiBold)
            Icon(
                imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                contentDescription = if (isExpanded) "Collapse" else "Expand"
            )
        }
        AnimatedVisibility(visible = isExpanded) {
            Text(
                text = content,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
            )
        }
    }
}