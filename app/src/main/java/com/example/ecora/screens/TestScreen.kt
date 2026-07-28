package com.example.ecora.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.ecora.ui.theme.NegroPrincipal

@Composable
fun TestScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NegroPrincipal),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Test ecológico"
        )
    }
}