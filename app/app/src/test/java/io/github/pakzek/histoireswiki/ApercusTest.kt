package io.github.pakzek.histoireswiki

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.github.takahirom.roborazzi.captureRoboImage
import io.github.pakzek.histoireswiki.data.Histoire
import io.github.pakzek.histoireswiki.data.Index
import io.github.pakzek.histoireswiki.data.JsonContenu
import io.github.pakzek.histoireswiki.data.Resume
import io.github.pakzek.histoireswiki.ui.ListeAccueil
import io.github.pakzek.histoireswiki.ui.Pages
import io.github.pakzek.histoireswiki.ui.ThemeHistoires
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File

/**
 * Captures d'écran des écrans avec le vrai contenu, sans appareil :
 * `./gradlew testDebugUnitTest -Papercus` → images PNG dans `app/build/apercus/`.
 * Sans `-Papercus`, les écrans sont seulement composés (le test vérifie qu'ils ne plantent pas).
 * Les images Wikimedia ne sont pas chargées : leur emplacement apparaît en gris.
 */
@RunWith(AndroidJUnit4::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w393dp-h852dp-xxhdpi")
class ApercusTest {
    @get:Rule val compose = createComposeRule()

    private val dossier = File(System.getProperty("content.dir") ?: "../../content")
    private val sortie = System.getProperty("roborazzi.output.dir") ?: "build/apercus"
    private val index = JsonContenu.decodeFromString(Index.serializer(), dossier.resolve("index.json").readText())

    private fun histoire(id: String) =
        JsonContenu.decodeFromString(Histoire.serializer(), dossier.resolve("stories/$id.json").readText())

    @Test
    fun accueil() {
        val resumes = index.histoires.mapIndexed { i, e ->
            Resume(
                id = e.id, titre = e.titre, theme = e.theme, dureeMin = e.dureeMin, nbCartes = e.nbCartes,
                couvertureUrl = e.couvertureUrl, horsLigne = false,
                derniereCarte = if (i == 1) 6 else 0, lu = i == 0, favori = false, majLe = i.toLong(),
            )
        }
        compose.setContent { ThemeHistoires { ListeAccueil(resumes, ouvrir = {}) } }
        compose.onRoot().captureRoboImage("$sortie/accueil.png")
    }

    @Test
    fun carteAvecImage() {
        val h = histoire("tour-eiffel")
        val page = h.cartes.indexOfFirst { it.image != null }
        compose.setContent { ThemeHistoires { Pages(h, page, pageVue = {}) } }
        compose.onRoot().captureRoboImage("$sortie/carte-image.png")
    }

    @Test
    fun carteSansImage() {
        val h = histoire("tour-eiffel")
        val page = h.cartes.indexOfFirst { it.image == null }
        compose.setContent { ThemeHistoires { Pages(h, page, pageVue = {}) } }
        compose.onRoot().captureRoboImage("$sortie/carte-sans-image.png")
    }

    @Test
    fun credits() {
        val h = histoire("tour-eiffel")
        compose.setContent { ThemeHistoires { Pages(h, h.cartes.size, pageVue = {}) } }
        compose.onRoot().captureRoboImage("$sortie/credits.png")
    }
}
