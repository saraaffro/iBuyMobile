package com.example.myapplication.data.local


import android.util.Log

class CategoryLocalDataSource(private val categoryDao: CategoryDao) {

    suspend fun saveCategories(categories: List<CategoryEntity>) {
        Log.d("CATEGORYLOCALDATASOURCE", "Salvataggio di ${categories.size} categorie nel DB...")
        categoryDao.insertCategories(categories)
        Log.d("CATEGORYLOCALDATASOURCE", "Categorie salvate!")
    }

    suspend fun getCategories(): List<CategoryEntity> {
        Log.d("CATEGORYLOCALDATASOURCE", "Lettura categorie dal DB...")
        val list = categoryDao.getAllCategories()
        Log.d("CATEGORYLOCALDATASOURCE", "Categorie trovate (${list.size}): $list")
        return list
    }
}