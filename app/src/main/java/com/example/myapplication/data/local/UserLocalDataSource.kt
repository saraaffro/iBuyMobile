package com.example.myapplication.data.local

import android.util.Log

class UserLocalDataSource(private val userDao: UserDao) {

    suspend fun saveUser(user: UserEntity) {
        Log.d("USERLOCALDATASOURCE", "Salvataggio utente nel DB: $user")
        userDao.insertUser(user)
        Log.d("USERLOCALDATASOURCE", "Utente salvato correttamente")
    }

    suspend fun getUser(userId: Int): UserEntity? {
        Log.d("USERLOCALDATASOURCE", "Ricerca utente con userId=$userId nel DB...")
        val user = userDao.getUserById(userId)
        Log.d("USERLOCALDATASOURCE", "Utente trovato: $user")
        return user
    }
}