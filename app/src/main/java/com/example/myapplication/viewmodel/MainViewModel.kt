package com.example.myapplication


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel(){
    private val history = mutableListOf("HOME")
    var currentPage by mutableStateOf("HOME")
        private set

    fun goTo(page: String) {
        history.add(page)
        currentPage = page
    }

    fun goBack() {
        if (history.size > 1) {
            history.removeAt(history.lastIndex)
            currentPage = history.last()
        }
    }

    fun selectTab(tab: String) {
        history.clear()
        history.add(tab)
        currentPage = tab
    }
}
