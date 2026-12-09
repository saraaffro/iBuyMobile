package com.example.myapplication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.remote.UpdateProfileRequest
import com.example.myapplication.data.remote.UserRemoteDataSource
import kotlinx.coroutines.launch

@Composable
fun TestNetworkScreen() {
    val scope = rememberCoroutineScope()
    val userRemote = remember { UserRemoteDataSource() }

    var currentSid by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
    ) {
        Button(onClick = {
            scope.launch {
                val res = userRemote.registerUser()
                if (res != null) currentSid = res.sessionId
            }
        }) {
            Text(text = "Registra utente (POST /users)")
        }

        Button(onClick = {
            scope.launch {
                userRemote.getMyProfile(currentSid)
            }
        }) {
            Text(text = "Il mio profilo (GET /users/me)")
        }

        Button(onClick = {
            scope.launch {
                val update = UpdateProfileRequest(
                    firstName = "Giulia",
                    lastName = "Bianchi",
                    phoneNumber = "+393331234567"
                )
                userRemote.updateMyProfile(currentSid, update)
            }
        }) {
            Text(text = "Aggiorna profilo (PATCH /users/me)")
        }

        Button(onClick = {
            scope.launch {
                userRemote.getPublicUser(currentSid, userId = 2)
            }
        }) {
            Text(text = "Leggi utente 2 (GET /users/2)")
        }
    }
}