package io.github.pakzek.histoireswiki

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.github.takahirom.roborazzi.captureRoboImage
import io.github.pakzek.histoireswiki.data.Histoire
import io.github.pakzek.histoireswiki.data.Index
import io.github.pakzek.histoireswiki.data.JsonContenu
import io.github.pakzek.histoireswiki.data.Resume
import io.github.pakzek.histoireswiki.ui.Flux
import io.github.pakzek.histoireswiki.ui.ListeAccueil
import io.github.pakzek.histoireswiki.ui.ListeFavoris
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
 * Les images Wikimedia ne sont pas chargées : leur emplacement apparaît en aplat.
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

    private val resumes = index.histoires.mapIndexed { i, e ->
        Resume(
            id = e.id, titre = e.titre, theme = e.theme, dureeMin = e.dureeMin, nbCartes = e.nbCartes,
            couvertureUrl = e.couvertureUrl, horsLigne = false,
            derniereCarte = if (i == 1) 6 else 0, lu = i == 0, favori = i % 4 == 0, majLe = i.toLong(),
        )
    }

    private fun capturer(nom: String, sombre: Boolean = false, ecran: @Composable () -> Unit) {
        compose.setContent {
            ThemeHistoires(sombre = sombre) {
                // Dans l'app, le Scaffold peint le fond ; ici on le pose nous-mêmes.
                Surface(color = MaterialTheme.colorScheme.background) { ecran() }
            }
        }
        compose.onRoot().captureRoboImage("$sortie/$nom.png")
    }

    @Test fun flux() = capturer("flux") { Flux(resumes.filter { it.couvertureUrl == null } + resumes, {}, {}, {}) }

    @Test fun accueil() = capturer("accueil") { ListeAccueil(resumes, ouvrir = {}) }

    @Test fun accueilSombre() = capturer("accueil-sombre", sombre = true) { ListeAccueil(resumes, ouvrir = {}) }

    @Test fun accroche() = capturer("carte-accroche") { Pages(histoire("tour-eiffel"), 0, pageVue = {}) }

    @Test fun carteSansImage() {
        val h = histoire("tour-eiffel")
        capturer("carte-sans-image") { Pages(h, h.cartes.indexOfFirst { it.image == null }, pageVue = {}) }
    }

    @Test fun carteSombre() {
        val h = histoire("tour-eiffel")
        capturer("carte-sombre", sombre = true) { Pages(h, h.cartes.indexOfFirst { it.image == null }, pageVue = {}) }
    }

    @Test fun fin() {
        val h = histoire("tour-eiffel")
        capturer("fin") { Pages(h, h.cartes.size, pageVue = {}) }
    }

    @Test fun favoris() = capturer("favoris") { ListeFavoris(resumes.filter { it.estFavori }, ouvrir = {}) }

    @Test fun favorisVide() = capturer("favoris-vide") { ListeFavoris(emptyList(), ouvrir = {}) }
}
