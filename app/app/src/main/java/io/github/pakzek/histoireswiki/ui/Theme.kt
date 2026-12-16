package io.github.pakzek.histoireswiki.ui

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp

private val Clair = lightColorScheme(
    primary = Color(0xFF1F3A5F),
    secondary = Color(0xFFB5762A),
    background = Color(0xFFFBF8F3),
    surface = Color(0xFFFBF8F3),
)

private val Sombre = darkColorScheme(
    primary = Color(0xFFA9C7F0),
    secondary = Color(0xFFE0A458),
)

/** Style du texte des cartes : serif, grand, interligne aéré. */
val StyleLecture = TextStyle(fontFamily = FontFamily.Serif, fontSize = 21.sp, lineHeight = 32.sp)

@Composable
fun ThemeHistoires(contenu: @Composable () -> Unit) {
    val sombre = isSystemInDarkTheme()
    val couleurs = when {
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->
            if (sombre) dynamicDarkColorScheme(LocalContext.current) else dynamicLightColorScheme(LocalContext.current)
        sombre -> Sombre
        else -> Clair
    }
    MaterialTheme(colorScheme = couleurs, typography = Typography(), content = contenu)
}
