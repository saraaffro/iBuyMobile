package com.example.myapplication.data.local


import androidx.room3.Dao
import androidx.room3.Entity
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.PrimaryKey
import androidx.room3.Query

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: Int,

    // dati pubblici (GET /users/me - GET /users/{userId})
    val firstName: String? = null,
    val lastName: String? = null,
    val profilePicture: String? = null, // Immagine in formato Base64
    val phoneNumber: String? = null,

    // dati privati (solo per il proprio profilo, null per gli altri utenti)
    val payoutIban: String? = null,

    // paymentCard
    val cardNumber: String? = null,
    val cardholderName: String? = null,
    val cardExpirationMonth: Int? = null,
    val cardExpirationYear: Int? = null,

    // shippingAddress
    val street: String? = null,
    val postalCode: String? = null,
    val city: String? = null,
    val province: String? = null,
    val country: String? = null,

    // condizioni d'uso
    val buyerTermsAccepted: Boolean = false,
    val sellerTermsAccepted: Boolean = false
)

@Dao
interface UserDao {

    // POST e PATCH /users
    // inserisce un utente (se esiste già lo aggiorna)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    // GET /users/id
    // cerca un utente specifico
    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUserById(id: Int): UserEntity?
}