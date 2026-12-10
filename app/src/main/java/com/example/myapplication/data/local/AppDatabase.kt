package com.example.myapplication.data.local

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase

@Database(entities = [UserEntity::class, CategoryEntity::class, ListingEntity::class, PurchaseEntity::class], version = 4)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun categoryDao(): CategoryDao
    abstract fun listingDao(): ListingDao
    abstract fun purchaseDao(): PurchaseDao
    companion object {
        // funzione comoda per creare il database
        fun create(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "ibuy-database"
            )
                .fallbackToDestructiveMigration()
                .build()
        }
    }
}