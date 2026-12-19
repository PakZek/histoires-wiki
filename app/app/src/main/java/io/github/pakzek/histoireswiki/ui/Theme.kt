package io.github.pakzek.histoireswiki.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import io.github.pakzek.histoireswiki.R

/*
 * Direction : magazine culturel. Fond papier, encre presque noire, un seul accent terre cuite.
 * Literata (police de lecture sur écran) pour les titres et le texte des cartes,
 * Public Sans pour l'interface. Pas de couleurs dynamiques : l'identité éditoriale prime.
 */

@OptIn(ExperimentalTextApi::class)
private fun literata(poids: Int, opsz: Float) = Font(
    R.font.literata,
    weight = FontWeight(poids),
    variationSettings = FontVariation.Settings(FontVariation.weight(poids), FontVariation.Setting("opsz", opsz)),
)

@OptIn(ExperimentalTextApi::class)
private fun publicSans(poids: Int) = Font(
    R.font.public_sans,
    weight = FontWeight(poids),
    variationSettings = FontVariation.Settings(FontVariation.weight(poids)),
)

/** Literata en taille d'affichage (titres) : dessin plus contrasté. */
val LiterataTitre = FontFamily(literata(400, 36f), literata(600, 36f), literata(700, 36f))

/** Literata en taille de texte (lecture) : dessin plus robuste. */
val LiterataTexte = FontFamily(literata(400, 12f), literata(600, 12f))

val PublicSans = FontFamily(publicSans(400), publicSans(500), publicSans(600), publicSans(700))

private val Clair = lightColorScheme(
    primary = Color(0xFF9A3412),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFF6DCCB),
    onPrimaryContainer = Color(0xFF431407),
    secondary = Color(0xFF44403C),
    onSecondary = Color(0xFFFFFFFF),
    background = Color(0xFFFAF6EF),
    onBackground = Color(0xFF1C1917),
    surface = Color(0xFFFAF6EF),
    onSurface = Color(0xFF1C1917),
    surfaceVariant = Color(0xFFEDE5D9),
    onSurfaceVariant = Color(0xFF57534E),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF5EFE6),
    surfaceContainer = Color(0xFFF1EAE0),
    surfaceContainerHigh = Color(0xFFECE4D8),
    surfaceContainerHighest = Color(0xFFE6DDD0),
    outline = Color(0xFF8A8178),
    outlineVariant = Color(0xFFE2D9CC),
)

private val Sombre = darkColorScheme(
    primary = Color(0xFFF0A878),
    onPrimary = Color(0xFF3B1406),
    primaryContainer = Color(0xFF5A2410),
    onPrimaryContainer = Color(0xFFFCDCC7),
    secondary = Color(0xFFD6CFC6),
    onSecondary = Color(0xFF292524),
    background = Color(0xFF14110F),
    onBackground = Color(0xFFEDE6DC),
    surface = Color(0xFF14110F),
    onSurface = Color(0xFFEDE6DC),
    surfaceVariant = Color(0xFF2A2522),
    onSurfaceVariant = Color(0xFFB8AFA4),
    surfaceContainerLowest = Color(0xFF0F0D0B),
    surfaceContainerLow = Color(0xFF1B1815),
    surfaceContainer = Color(0xFF221E1B),
    surfaceContainerHigh = Color(0xFF2A2522),
    surfaceContainerHighest = Color(0xFF332D29),
    outline = Color(0xFF8E857B),
    outlineVariant = Color(0xFF3A342F),
)

private fun style(famille: FontFamily, poids: Int, taille: Int, interligne: Int, approche: TextUnit = 0.sp) =
    TextStyle(
        fontFamily = famille,
        fontWeight = FontWeight(poids),
        fontSize = taille.sp,
        lineHeight = interligne.sp,
        letterSpacing = approche,
    )

private val Typo = Typography(
    displaySmall = style(LiterataTitre, 600, 34, 40, (-0.01).em),
    headlineMedium = style(LiterataTitre, 600, 28, 34),
    headlineSmall = style(LiterataTitre, 600, 24, 30),
    titleLarge = style(LiterataTitre, 600, 22, 28),
    titleMedium = style(LiterataTitre, 600, 17, 23),
    titleSmall = style(PublicSans, 600, 14, 20),
    bodyLarge = style(PublicSans, 400, 16, 24),
    bodyMedium = style(PublicSans, 400, 14, 21),
    bodySmall = style(PublicSans, 400, 12, 17),
    labelLarge = style(PublicSans, 600, 14, 20),
    labelMedium = style(PublicSans, 500, 12, 16),
    labelSmall = style(PublicSans, 500, 11, 16),
)

/** Texte des cartes : Literata 20 sp, interligne 1,6. */
val StyleLecture = style(LiterataTexte, 400, 20, 32)

/** Sur-titre (thème, rubrique) : petites capitales espacées, couleur d'accent. */
val StyleSurtitre = style(PublicSans, 600, 12, 16, 0.12.em)

/** Teinte de couverture par thème, pour les histoires sans image (texte blanc, contraste ≥ 4,5:1). */
fun teinteTheme(theme: String): Color = when (theme) {
    "Histoire" -> Color(0xFF7C4A2D)
    "Sciences" -> Color(0xFF34536B)
    "Nature" -> Color(0xFF45603C)
    "Arts et culture" -> Color(0xFF6E4463)
    "Architecture" -> Color(0xFF5E554C)
    "Géographie" -> Color(0xFF30605D)
    "Techniques" -> Color(0xFF4E5266)
    "Informatique" -> Color(0xFF3C3A73)
    "Société" -> Color(0xFF6B4F30)
    "Sport" -> Color(0xFF335F43)
    else -> Color(0xFF57534E)
}

@Composable
fun ThemeHistoires(sombre: Boolean = isSystemInDarkTheme(), contenu: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (sombre) Sombre else Clair, typography = Typo, content = contenu)
}
