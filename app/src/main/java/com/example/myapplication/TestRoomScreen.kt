package com.example.myapplication

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.local.AppDatabase
import com.example.myapplication.data.local.UserEntity
import com.example.myapplication.data.local.UserLocalDataSource
import kotlinx.coroutines.launch

@Composable
fun TestRoomScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val userLocalDataSource = remember {
        val db = AppDatabase.create(context)
        UserLocalDataSource(db.userDao())
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Button(onClick = {
            scope.launch {
                Log.d("TestRoom", "Click su Salva utente")
                val mockUser = UserEntity(
                    id = 12345,
                    firstName = "Giulia",
                    lastName = "Bianchi",
                    phoneNumber = "+39 333 1234567"
                )
                userLocalDataSource.saveUser(mockUser)
            }
        }) {
            Text(text = "Salva utente nel DB")
        }

        Button(onClick = {
            scope.launch {
                Log.d("TestRoom", "Click su Leggi utente")
                val result = userLocalDataSource.getUser(12345)
                Log.d("TestRoom", "Risultato letto in TestRoomScreen: $result")
            }
        }) {
            Text(text = "Leggi utente dal DB")
        }
    }
}