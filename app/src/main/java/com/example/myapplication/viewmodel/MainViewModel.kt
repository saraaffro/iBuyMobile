package com.example.myapplication


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel(){
    var currentPage by mutableStateOf("HOME")
        private set

    fun goTo(page: String) {
        currentPage = page
    }
}
