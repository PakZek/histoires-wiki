package io.github.pakzek.histoireswiki

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipe
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.pakzek.histoireswiki.data.Histoire
import io.github.pakzek.histoireswiki.data.JsonContenu
import io.github.pakzek.histoireswiki.ui.Pages
import io.github.pakzek.histoireswiki.ui.SEUIL_GLISSER
import io.github.pakzek.histoireswiki.ui.ThemeHistoires
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import java.io.File

/** Un glissement lent juste au-dessus du seuil change de carte ; juste en dessous, la carte revient. */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [35], qualifiers = "w393dp-h852dp-xxhdpi")
class GesteTest {
    @get:Rule val compose = createComposeRule()

    private val dossier = File(System.getProperty("content.dir") ?: "../../content")
    private val histoire = JsonContenu.decodeFromString(
        Histoire.serializer(), dossier.resolve("stories/tour-eiffel.json").readText(),
    )
    // Carte avec image, hors couverture : geste commencé sur l'image.
    private val carte = histoire.cartes.indexOfFirst { it.image != null && it.image != histoire.couverture }

    private fun carteApres(fraction: Float): Int {
        var vue = carte
        compose.setContent { ThemeHistoires { Pages(histoire, carte, pageVue = { vue = it }) } }
        compose.onRoot().performTouchInput {
            val y0 = height * 0.3f
            swipe(Offset(width / 2f, y0), Offset(width / 2f, y0 - height * fraction), durationMillis = 1500)
        }
        compose.waitForIdle()
        return vue
    }

    @Test fun sousLeSeuilLaCarteReste() = assertEquals(carte, carteApres(SEUIL_GLISSER - 0.04f))

    @Test fun auDessusDuSeuilLaCarteChange() = assertEquals(carte + 1, carteApres(SEUIL_GLISSER + 0.03f))
}
