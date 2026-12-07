package com.example.myapplication

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.IBuyColors
import com.example.myapplication.ui.theme.IBuyColors.Surface
import com.example.myapplication.view.ModifyProfileScreen
import com.example.myapplication.view.PurchaseScreen
import com.example.myapplication.view.SellCompletedScreen
import com.example.myapplication.view.UserProductsScreen

@Composable
fun MyApp(viewModel: MainViewModel){
    val page = viewModel.currentPage

    Scaffold(
        bottomBar = {
            if (page == "HOME" || page == "SELL" || page == "PROFILE") {
                NavigationBar {
                    NavigationBarItem(
                        selected = page == "HOME",
                        onClick = { viewModel.goTo("HOME") },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Vetrina") },

                    )
                    NavigationBarItem(
                        selected = page == "SELL",
                        onClick = { viewModel.goTo("SELL") },
                        icon = { Icon(Icons.Default.AddCircle, contentDescription = "Vendi") }
                    )
                    NavigationBarItem(
                        selected = page == "PROFILE",
                        onClick = { viewModel.goTo("PROFILE") },
                        icon = { Icon(Icons.Default.Person, contentDescription = "Profilo") },
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (page) {
                "HOME" -> HomeScreen(
                    onProductClick = { viewModel.goTo("PRODUCT_DETAIL") }
                )
                "SELL" -> SellScreen(
                    onSellingClick = { viewModel.goTo("SELL_COMPLETED") }
                )
                "PROFILE" -> ProfileScreen(
                    onEditClick = { viewModel.goTo("EDIT_PROFILE") },
                    onMyProductsClick = { viewModel.goTo("USER_PRODUCTS") }
                )
                "EDIT_PROFILE" -> ModifyProfileScreen(
                    onBackProfileClick = { viewModel.goTo("PROFILE") },
                    onBackSellingClick = { viewModel.goTo("SELL") },
                    onBackPurchaseClick = { viewModel.goTo("PRODUCT_DETAIL") }
                )
                "PRODUCT_DETAIL" -> ProductDetailScreen(
                    onBackHomeClick = { viewModel.goTo("HOME") },
                    onPurchaseClick = { viewModel.goTo("PURCHASE") },
                    onBackMyProductsClick = { viewModel.goTo("USER_PRODUCTS") }
                )
                "SELL_COMPLETED" -> SellCompletedScreen (
                    onBackSellingClick = { viewModel.goTo("SELL") },
                    onEditClick = { viewModel.goTo("EDIT_PROFILE") }
                )
                "PURCHASE" -> PurchaseScreen(
                    onBackHomeClick = { viewModel.goTo("HOME") },
                    onEditClick = { viewModel.goTo("EDIT_PROFILE") }
                )
                "USER_PRODUCTS" -> UserProductsScreen (
                    onProductClick = { viewModel.goTo("PRODUCT_DETAIL") },
                    onBackProfileClick = { viewModel.goTo("PROFILE") }
                )
            }
        }
    }
}
