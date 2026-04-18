package com.example.apprevhabana

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.work.*
import java.util.concurrent.TimeUnit

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppRevHabanaApp()
        }
    }
}

@Composable
fun AppRevHabanaApp() {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isLoggedIn by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (!isLoggedIn) {
            TextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Usuario") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                // Aquí simular login y guardar credenciales
                isLoggedIn = true
            }) {
                Text("Iniciar Sesión")
            }
        } else {
            Text("Sesión iniciada. Configura renovación.")
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                // Simular renovación manual
            }) {
                Text("Renovar Anuncios")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                // Programar renovación automática cada 24 horas
                scheduleRenewal()
            }) {
                Text("Programar Renovación Automática")
            }
        }
    }
}

fun scheduleRenewal() {
    val workRequest = PeriodicWorkRequestBuilder<RenewalWorker>(24, TimeUnit.HOURS)
        .build()
    WorkManager.getInstance().enqueueUniquePeriodicWork(
        "renewal_work",
        ExistingPeriodicWorkPolicy.REPLACE,
        workRequest
    )
}