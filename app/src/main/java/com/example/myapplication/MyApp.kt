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
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.IBuyColors
import com.example.myapplication.view.ModifyProfileScreen
import com.example.myapplication.view.ProductDetailScreen
import com.example.myapplication.view.PurchaseScreen
import com.example.myapplication.view.SellCompletedScreen
import com.example.myapplication.view.UserProductsScreen
import com.example.myapplication.viewmodel.HomeViewModel
import com.example.myapplication.viewmodel.MainViewModel
import com.example.myapplication.viewmodel.ProfileViewModel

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
fun MyApp(mainViewModel: MainViewModel, profileViewModel: ProfileViewModel, homeViewModel: HomeViewModel, sellViewModel: SellViewModel){
    val sessionState = mainViewModel.sessionState
    when {
        // controllo datastore e registro utente
        sessionState.isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        // errore sessione
        sessionState.error != null -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
            ) {
                Text(text = sessionState.error)
                Button(onClick = { mainViewModel.initSession() }) {
                    Text(text = "Riprova")
                }
            }
        }

        // sessione ok
        sessionState.isSessionReady -> {
            LaunchedEffect(Unit) {
                profileViewModel.loadProfile()
                homeViewModel.loadProducts()
            }
            val page = mainViewModel.currentPage
            Scaffold(
                bottomBar = {
                    if (page == "HOME" || page == "SELL" || page == "PROFILE") {
                        IBuyBottomBar(
                            currentPage = page,
                            onSelectTab = { newPage -> mainViewModel.goTo(newPage) }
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
                            homeViewModel = homeViewModel,
                            onProductClick = { product ->
                                mainViewModel.openProductDetail(product)
                            }
                        )
                        "SELL" -> SellScreen(
                            sellViewModel = sellViewModel,
                            canSell = profileViewModel.canSell,
                            categories = mainViewModel.categories,
                            onModifyProfileClick = {
                                profileViewModel.prepareForm()
                                mainViewModel.goTo("EDIT_PROFILE")
                            },
                            onPublishSuccess = {
                                homeViewModel.loadProducts()
                                profileViewModel.loadMyProducts()
                                mainViewModel.goTo("SELL_COMPLETED")
                            }
                            )
                        "PROFILE" -> ProfileScreen(
                            profileViewModel = profileViewModel,
                            onEditClick = {
                                profileViewModel.prepareForm()
                                mainViewModel.goTo("EDIT_PROFILE")
                            },
                            onMyProductsClick = {
                                profileViewModel.loadMyProducts()
                                mainViewModel.goTo("USER_PRODUCTS")
                            }
                        )
                        "EDIT_PROFILE" -> ModifyProfileScreen(
                            profileViewModel = profileViewModel,
                            onBackClick = { mainViewModel.goBack() }
                        )
                        "PRODUCT_DETAIL" -> {
                            val product = mainViewModel.selectedProduct
                            val user = profileViewModel.profile
                            val canBuy = profileViewModel.canBuy

                            if (product != null) {
                                ProductDetailScreen(
                                    product = product,
                                    onBackClick = { mainViewModel.goBack() },
                                    onBuyClick = { mainViewModel.goTo("PURCHASE") },
                                    onModifyProfileClick = {
                                        profileViewModel.prepareForm()
                                        mainViewModel.goTo("EDIT_PROFILE")
                                    },
                                    canBuy = canBuy
                                )
                            }
                        }

                        "SELL_COMPLETED" -> SellCompletedScreen (
                            onBackSellingClick = { mainViewModel.goTo("SELL") },
                            onEditClick = { mainViewModel.goTo("EDIT_PROFILE") }
                        )
                        "PURCHASE" -> PurchaseScreen(
                            onBackHomeClick = { mainViewModel.goTo("HOME") },
                            onEditClick = { mainViewModel.goTo("EDIT_PROFILE") }
                        )
                        "USER_PRODUCTS" -> UserProductsScreen(
                            profileViewModel = profileViewModel,
                            onBackProfileClick = { mainViewModel.goBack() },
                            onProductClick = { product ->
                                mainViewModel.openProductDetail(product)
                            }
                        )
                    }
                }
            }
        }
    }


}
