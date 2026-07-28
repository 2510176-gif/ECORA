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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import com.example.ecora.ui.theme.Blanco
@Composable
fun HomeScreen(
    onRegisterActivityClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NegroPrincipal)
            .padding(24.dp)
    ) {

        // Encabezado
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "ECORA",
                style = MaterialTheme.typography.headlineLarge,
                color = VerdePrincipal
            )

            Text(
                text = "Perfil",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        // Saludo
        Text(
            text = "Hola, Angel",
            style = MaterialTheme.typography.headlineMedium,
            color = Blanco
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = "Este es el resumen de tu impacto ambiental.",
            style = MaterialTheme.typography.bodyMedium,
            color = Blanco
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        // Resumen de emisiones
        Text(
            text = "Tu impacto ambiental",
            style = MaterialTheme.typography.titleLarge,
            color = Blanco
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = GrisOscuro
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "125.4 kg CO₂",
                    style = MaterialTheme.typography.headlineLarge,
                    color = VerdePrincipal
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text = "Emisiones acumuladas",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        // Acción rápida
        Text(
            text = "Acciones rápidas",
            style = MaterialTheme.typography.titleLarge,
            color = Blanco
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Button(
            onClick = onRegisterActivityClick,

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(12.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = VerdePrincipal,
                contentColor = NegroPrincipal
            )
        ) {

            Text(
                text = "REGISTRAR ACTIVIDAD"
            )
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        // Actividad reciente
        Text(
            text = "Actividad reciente",
            style = MaterialTheme.typography.titleLarge,
            color = Blanco
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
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
                        text = "Transporte",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Text(
                        text = "Actividad registrada",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Text(
                    text = "-12.5 kg CO₂",
                    color = VerdePrincipal
                )
            }
        }
    }
}