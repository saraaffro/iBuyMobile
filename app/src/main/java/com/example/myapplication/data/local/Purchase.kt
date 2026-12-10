package com.example.myapplication.data.local

import androidx.room3.Dao
import androidx.room3.Entity
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.PrimaryKey
import androidx.room3.Query


@Entity(tableName = "purchases")
data class PurchaseEntity(
    @PrimaryKey val listingId: Int,
    val soldAt: String,
    val sellerPhoneNumber: String? = null
)

@Dao
interface PurchaseDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPurchase(purchase: PurchaseEntity)

    @Query("SELECT * FROM purchases WHERE listingId = :listingId")
    suspend fun getPurchaseByListingId(listingId: Int): PurchaseEntity?

    @Query("SELECT * FROM purchases ORDER BY soldAt DESC")
    suspend fun getAllPurchases(): List<PurchaseEntity>
}