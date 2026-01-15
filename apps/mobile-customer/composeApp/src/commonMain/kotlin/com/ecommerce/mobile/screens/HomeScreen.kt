package com.ecommerce.mobile.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.ecommerce.mobile.components.ProductCard
import com.ecommerce.mobile.components.CategoryCard

object HomeScreen : Screen {
    
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Shop") },
                    actions = {
                        IconButton(onClick = { navigator.push(SearchScreen) }) {
                            Icon(Icons.Default.Search, contentDescription = "Search")
                        }
                        IconButton(onClick = { navigator.push(CartScreen) }) {
                            BadgedBox(badge = { Badge { Text("3") } }) {
                                Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
                            }
                        }
                    }
                )
            },
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = true,
                        onClick = { },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                        label = { Text("Home") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = { navigator.push(CategoriesScreen) },
                        icon = { Icon(Icons.Default.Menu, contentDescription = "Categories") },
                        label = { Text("Categories") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = { navigator.push(OrdersScreen) },
                        icon = { Icon(Icons.Default.List, contentDescription = "Orders") },
                        label = { Text("Orders") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = { navigator.push(ProfileScreen) },
                        icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                        label = { Text("Profile") }
                    )
                }
            }
        ) { paddingValues ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Hero banner
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .padding(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "Summer Sale - Up to 50% Off!",
                                style = MaterialTheme.typography.headlineSmall
                            )
                        }
                    }
                }
                
                // Categories section
                item {
                    Column {
                        Text(
                            "Shop by Category",
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                        Spacer(Modifier.height(8.dp))
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            contentPadding = PaddingValues(horizontal = 16.dp)
                        ) {
                            items(sampleCategories) { category ->
                                CategoryCard(
                                    name = category,
                                    onClick = { /* Navigate to category */ }
                                )
                            }
                        }
                    }
                }
                
                // Featured products
                item {
                    Text(
                        "Featured Products",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
                
                items(sampleProducts.chunked(2)) { rowProducts ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowProducts.forEach { product ->
                            ProductCard(
                                modifier = Modifier.weight(1f),
                                name = product.name,
                                price = product.price,
                                imageUrl = product.imageUrl,
                                onClick = { navigator.push(ProductDetailScreen(product.id)) }
                            )
                        }
                        // Fill remaining space if odd number of products
                        if (rowProducts.size == 1) {
                            Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

private val sampleCategories = listOf("Electronics", "Clothing", "Home", "Sports", "Beauty")

private val sampleProducts = listOf(
    SampleProduct("1", "Wireless Mouse", "$29.99", ""),
    SampleProduct("2", "Mechanical Keyboard", "$89.99", ""),
    SampleProduct("3", "USB-C Hub", "$49.99", ""),
    SampleProduct("4", "Webcam HD", "$79.99", ""),
)

private data class SampleProduct(val id: String, val name: String, val price: String, val imageUrl: String)
