package com.example.ecora.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ecora.ui.theme.GrisOscuro
import com.example.ecora.ui.theme.NegroPrincipal
import com.example.ecora.ui.theme.VerdePrincipal

@Composable
fun ActivitiesScreen()

{
    data class ActivityItem(
        val type: String,
        val description: String,
        val emissions: String
    )
    @Composable
    fun ActivityCard(
        activity: ActivityItem
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),

            colors = CardDefaults.cardColors(
                containerColor = GrisOscuro
            )
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),

                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column {

                    Text(
                        text = activity.type,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = activity.description,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                Text(
                    text = activity.emissions,
                    color = VerdePrincipal
                )
            }
        }
    }

    val activities = listOf(
        ActivityItem(
            type = "Transporte",
            description = "Viaje en automóvil",
            emissions = "12.5 kg CO₂"
        ),

        ActivityItem(
            type = "Alimentación",
            description = "Consumo de carne",
            emissions = "8.2 kg CO₂"
        ),

        ActivityItem(
            type = "Consumo de energía",
            description = "Uso de electricidad",
            emissions = "15.7 kg CO₂"
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NegroPrincipal)
            .padding(24.dp)
    ) {

        Text(
            text = "Mis actividades",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(activities) { activity ->

                ActivityCard(
                    activity = activity
                )
            }
        }
    }
}