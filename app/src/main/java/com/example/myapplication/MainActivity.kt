package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.myapplication.data.local.AppDatabase
import com.example.myapplication.data.local.ListingLocalDataSource
import com.example.myapplication.data.local.SessionLocalDataSource
import com.example.myapplication.data.local.sessionDataStore
import com.example.myapplication.data.remote.CategoryRemoteDataSource
import com.example.myapplication.data.remote.ListingRemoteDataSource
import com.example.myapplication.data.remote.PurchaseRemoteDataSource
import com.example.myapplication.data.remote.TermsRemoteDataSource
import com.example.myapplication.data.remote.UserRemoteDataSource
import com.example.myapplication.data.repository.CategoryRepository
import com.example.myapplication.data.repository.ListingRepository
import com.example.myapplication.data.repository.LocationRepository
import com.example.myapplication.data.repository.PurchaseRepository
import com.example.myapplication.data.repository.UserRepository
import com.example.myapplication.viewmodel.HomeViewModel
import com.example.myapplication.viewmodel.MainViewModel
import com.example.myapplication.viewmodel.ProfileViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // sessione e utente
        val sessionDataStore = applicationContext.sessionDataStore
        val sessionLocalDataSource = SessionLocalDataSource(sessionDataStore)
        val userRemoteDataSource = UserRemoteDataSource()
        val termsRemoteDataSource = TermsRemoteDataSource()
        val userRepository = UserRepository(
            sessionLocalDataSource,
            userRemoteDataSource,
            termsRemoteDataSource
        )
        val locationRepository = LocationRepository(applicationContext)

        // categorie
        val categoryRemoteDataSource = CategoryRemoteDataSource()
        val categoryRepository = CategoryRepository(
            sessionLocalDataSource = sessionLocalDataSource,
            categoryRemoteDataSource = categoryRemoteDataSource
        )

        // prodotti
        val database = AppDatabase.create(applicationContext)
        val listingLocalDataSource = ListingLocalDataSource(database.listingDao())
        val listingRemoteDataSource = ListingRemoteDataSource()
        val listingRepository = ListingRepository(
            sessionLocalDataSource = sessionLocalDataSource,
            listingRemoteDataSource = listingRemoteDataSource,
            listingLocalDataSource = listingLocalDataSource
        )

        // acquisti e vendite
        val purchaseRemoteDataSource = PurchaseRemoteDataSource()
        val purchaseRepository = PurchaseRepository(
            sessionLocalDataSource = sessionLocalDataSource,
            purchaseRemoteDataSource = purchaseRemoteDataSource
        )

        // ViewModel
        val mainViewModel = MainViewModel(userRepository, categoryRepository)
        val homeViewModel = HomeViewModel(listingRepository, purchaseRepository, locationRepository)
        val profileViewModel = ProfileViewModel(userRepository, listingRepository, purchaseRepository, locationRepository)
        val sellViewModel = SellViewModel(listingRepository, locationRepository)



        enableEdgeToEdge()
        setContent {
            MyApp(
                mainViewModel = mainViewModel,
                profileViewModel = profileViewModel,
                homeViewModel = homeViewModel,
                sellViewModel = sellViewModel
            )
        }
    }
}