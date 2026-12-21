package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import com.example.myapplication.data.repository.PurchaseRepository
import com.example.myapplication.data.repository.UserRepository
import com.example.myapplication.test.TestUserRepositoryScreen
import com.example.myapplication.viewmodel.MainViewModel
import com.example.myapplication.viewmodel.ProfileViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val sessionDataStore = applicationContext.sessionDataStore
        val sessionLocalDataSource = SessionLocalDataSource(sessionDataStore)
        val userRemoteDataSource = UserRemoteDataSource()
        val termsRemoteDataSource = TermsRemoteDataSource()
        val userRepository = UserRepository(
            sessionLocalDataSource,
            userRemoteDataSource,
            termsRemoteDataSource
        )
        val categoryRemoteDataSource = CategoryRemoteDataSource()
        val categoryRepository = CategoryRepository(
            sessionLocalDataSource = sessionLocalDataSource,
            categoryRemoteDataSource = categoryRemoteDataSource
        )

        val mainViewModel = MainViewModel(userRepository, categoryRepository)
        val profileViewModel = ProfileViewModel(userRepository)
        enableEdgeToEdge()
        setContent {

            MyApp(mainViewModel = mainViewModel, profileViewModel)

        }
    }
}