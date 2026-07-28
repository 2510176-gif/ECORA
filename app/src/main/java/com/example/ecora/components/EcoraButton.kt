package com.example.ecora.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ecora.ui.theme.NegroPrincipal
import com.example.ecora.ui.theme.VerdePrincipal

@Composable
fun EcoraButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = VerdePrincipal,
            contentColor = NegroPrincipal
        )
    ) {
        Text(
            text = text,
            style = androidx.compose.material3.MaterialTheme
                .typography
                .labelLarge
        )
    }
}