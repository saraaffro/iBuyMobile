package com.example.myapplication.test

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
import com.example.myapplication.data.local.SessionLocalDataSource
import com.example.myapplication.data.local.sessionDataStore
import kotlinx.coroutines.launch

@Composable
fun TestDataStoreScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val sessionLocalDataSource = remember {
        SessionLocalDataSource(context.applicationContext.sessionDataStore)
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Button(onClick = {
            scope.launch {
                Log.d("TestDataStore", "Click su Salva")
                sessionLocalDataSource.saveSession(
                    userId = 12345,
                    sessionId = "sid-di-prova-999"
                )
            }
        }) {
            Text(text = "Salva sessione di prova")
        }

        Button(onClick = {
            scope.launch {
                Log.d("TestDataStore", "Click su Leggi")
                val uid = sessionLocalDataSource.getUserId()
                val sid = sessionLocalDataSource.getSessionId()
                Log.d("TestDataStore", "Risultato letto -> userId=$uid, sessionId=$sid")
            }
        }) {
            Text(text = "Leggi sessione salvata")
        }
    }
}