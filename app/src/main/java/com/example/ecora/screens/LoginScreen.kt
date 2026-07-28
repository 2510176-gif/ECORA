package com.example.ecora.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ecora.components.EcoraButton
import com.example.ecora.components.EcoraTextField
import com.example.ecora.ui.theme.NegroPrincipal
import com.example.ecora.ui.theme.VerdePrincipal
import com.example.ecora.ui.theme.Blanco

@Composable
fun LoginScreen(onLoginClick: () -> Unit)
    {

    var correo by remember {
        mutableStateOf("")
    }

    var contraseña by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NegroPrincipal)
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "ECORA",
            style = MaterialTheme.typography.displayLarge,
            color = VerdePrincipal
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(
            text = "Iniciar sesión",
            style = MaterialTheme.typography.headlineLarge,
            color = Blanco
        )

        Spacer(
            modifier = Modifier.height(32.dp)
        )

        EcoraTextField(
            value = correo,
            onValueChange = {
                correo = it
            },
            label = "Correo electrónico"
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        EcoraTextField(
            value = contraseña,
            onValueChange = {
                contraseña = it
            },
            label = "Contraseña",
            isPassword = true
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        EcoraButton(
            text = "INICIAR SESIÓN",
            onClick = onLoginClick
        )
    }
}