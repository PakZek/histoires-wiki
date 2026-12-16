package io.github.pakzek.histoireswiki

import io.github.pakzek.histoireswiki.data.Histoire
import io.github.pakzek.histoireswiki.data.Index
import io.github.pakzek.histoireswiki.data.JsonContenu
import io.github.pakzek.histoireswiki.data.ORDRE_THEMES
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/**
 * Lit le vrai contenu du dépôt (`content/`) avec les modèles de l'app : un changement de format
 * côté pipeline qui casserait l'app fait échouer ce test.
 */
class ContenuTest {
    private val dossier = File(System.getProperty("content.dir") ?: "../../content")

    private val index: Index by lazy {
        JsonContenu.decodeFromString(Index.serializer(), dossier.resolve("index.json").readText())
    }

    @Test
    fun `l'index se lit et n'est pas vide`() {
        assertTrue(index.version > 0)
        assertTrue(index.histoires.isNotEmpty())
    }

    @Test
    fun `chaque histoire indexée se lit et correspond à son entrée`() {
        for (entree in index.histoires) {
            val fichier = dossier.resolve("stories/${entree.id}.json")
            assertTrue("fichier manquant : $fichier", fichier.exists())
            val h = JsonContenu.decodeFromString(Histoire.serializer(), fichier.readText())
            assertEquals(entree.id, h.id)
            assertEquals(entree.nbCartes, h.cartes.size)
            assertTrue("thème inconnu de l'app : ${h.theme}", h.theme in ORDRE_THEMES)
        }
    }

    @Test
    fun `chaque image citée par une carte existe dans l'histoire`() {
        for (entree in index.histoires) {
            val h = JsonContenu.decodeFromString(Histoire.serializer(), dossier.resolve("stories/${entree.id}.json").readText())
            h.cartes.mapNotNull { it.image }.forEach { assertNotNull("${h.id} : image $it absente", h.image(it)) }
            h.couverture?.let { assertNotNull("${h.id} : couverture $it absente", h.image(it)) }
        }
    }
}
