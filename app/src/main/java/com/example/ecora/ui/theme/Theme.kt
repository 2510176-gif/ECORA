package com.example.ecora.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val EcoraDarkColorScheme = darkColorScheme(

    primary = VerdePrincipal,

    secondary = Dorado,

    tertiary = Azul,

    background = NegroPrincipal,

    surface = GrisOscuro,

    onPrimary = NegroPrincipal,

    onSecondary = NegroPrincipal,

    onTertiary = Blanco,

    onBackground = Blanco,

    onSurface = Blanco
)

@Composable
fun EcoraTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = EcoraDarkColorScheme,
        typography = Typography,
        content = content
    )
}