package com.example.ecora.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ecora.components.EcoraButton
import com.example.ecora.components.EcoraTextField
import com.example.ecora.ui.theme.NegroPrincipal
import com.example.ecora.ui.theme.Blanco

@Composable
fun RegisterActivityScreen(
    onBackClick: () -> Unit
) {

    var activityType by remember {
        mutableStateOf("")
    }

    var description by remember {
        mutableStateOf("")
    }

    var expanded by remember {
        mutableStateOf(false)
    }

    val activityOptions = listOf(
        "Transporte",
        "Alimentación",
        "Consumo de energía",
        "Consumo de agua",
        "Residuos"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NegroPrincipal)
            .padding(24.dp),

        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Registrar actividad",
            style = MaterialTheme.typography.headlineLarge,
            color = Blanco
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Box(
            modifier = Modifier.fillMaxWidth()
        ) {

            OutlinedButton(
                onClick = {
                    expanded = true
                },

                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = if (activityType.isEmpty()) {
                        "Selecciona una actividad"
                    } else {
                        activityType
                    }
                )
            }

            DropdownMenu(
                expanded = expanded,

                onDismissRequest = {
                    expanded = false
                }
            ) {

                activityOptions.forEach { activity ->

                    DropdownMenuItem(

                        text = {
                            Text(activity)
                        },

                        onClick = {

                            activityType = activity
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        EcoraTextField(
            value = description,

            onValueChange = {
                description = it
            },

            label = "Descripción"
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        EcoraButton(
            text = "GUARDAR ACTIVIDAD",

            onClick = {
                // Más adelante guardaremos la actividad
            }
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        EcoraButton(
            text = "VOLVER",

            onClick = onBackClick
        )
    }
}