package com.example.myapplication

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.IBuyColors
import com.example.myapplication.ui.theme.IBuyColors.Surface
import com.example.myapplication.view.ModifyProfileScreen
import com.example.myapplication.view.PurchaseScreen
import com.example.myapplication.view.SellCompletedScreen
import com.example.myapplication.view.UserProductsScreen
@Composable
fun IBuyBottomBar(
    currentPage: String,
    onSelectTab: (String) -> Unit
) {
    Surface(
        color = IBuyColors.Surface,
        shadowElevation = 4.dp,
        border = BorderStroke(1.dp, IBuyColors.Border)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Tab Home
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onSelectTab("HOME") }
            ) {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Home",
                    tint = if (currentPage == "HOME") IBuyColors.SageDark else IBuyColors.TextSecondary
                )
            }

            // Tab centrale Vendi (+)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onSelectTab("SELL") }
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(IBuyColors.SageDark),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Vendi",
                        tint = Color.White
                    )
                }
            }

            // Tab Profilo
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onSelectTab("PROFILE") }
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Profilo",
                    tint = if (currentPage == "PROFILE") IBuyColors.SageDark else IBuyColors.TextSecondary
                )

            }
        }
    }
}
@Composable
fun MyApp(viewModel: MainViewModel){
    val page = viewModel.currentPage

    Scaffold(
        bottomBar = {
            if (page == "HOME" || page == "SELL" || page == "PROFILE") {
                IBuyBottomBar(
                    currentPage = page,
                    onSelectTab = { newPage -> viewModel.goTo(newPage) }
                )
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
