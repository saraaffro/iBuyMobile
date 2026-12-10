package com.example.myapplication.data.local

import androidx.room3.Dao
import androidx.room3.Entity
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.PrimaryKey
import androidx.room3.Query


@Entity(tableName = "listings")
data class ListingEntity(
    @PrimaryKey val id: Int,
    val sellerId: Int,
    val category: String,
    val title: String,
    val description: String? = null,
    val price: Double,
    val image: String,
    val deliveryMethod: String,
    val deliveryLatitude: Double? = null,
    val deliveryLongitude: Double? = null,
    val createdAt: String
)

@Dao
interface ListingDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertListing(listing: ListingEntity)

    @Query("SELECT * FROM listings WHERE id = :id")
    suspend fun getListingById(id: Int): ListingEntity?

    @Query("SELECT * FROM listings ORDER BY createdAt DESC")
    suspend fun getAllListings(): List<ListingEntity>

    @Query("DELETE FROM listings WHERE id = :id")
    suspend fun deleteListingById(id: Int)
}