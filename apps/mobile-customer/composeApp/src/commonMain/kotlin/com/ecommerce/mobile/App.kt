package com.ecommerce.mobile

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.navigator.Navigator
import com.ecommerce.mobile.screens.HomeScreen
import com.ecommerce.mobile.theme.AppTheme

@Composable
fun App() {
    AppTheme {
        Navigator(HomeScreen)
    }
}
