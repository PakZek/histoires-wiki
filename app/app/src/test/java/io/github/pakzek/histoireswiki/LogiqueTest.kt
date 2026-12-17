package io.github.pakzek.histoireswiki

import io.github.pakzek.histoireswiki.data.Resume
import io.github.pakzek.histoireswiki.data.estDerniereCarte
import io.github.pakzek.histoireswiki.data.ordreFlux
import io.github.pakzek.histoireswiki.data.pageInitiale
import io.github.pakzek.histoireswiki.data.planifierSync
import io.github.pakzek.histoireswiki.data.rangTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LogiqueTest {

    @Test
    fun `premier lancement — tout télécharger`() {
        val plan = planifierSync(3, null, listOf("a", "b"), emptySet(), emptySet())
        assertEquals(listOf("a", "b"), plan.aTelecharger)
        assertTrue(plan.aSupprimer.isEmpty())
    }

    @Test
    fun `même version et textes présents — rien à faire`() {
        val plan = planifierSync(3, 3, listOf("a", "b"), setOf("a", "b"), setOf("a", "b"))
        assertTrue(plan.rienAFaire)
    }

    @Test
    fun `même version — ne retélécharge que les textes manquants`() {
        val plan = planifierSync(3, 3, listOf("a", "b"), setOf("a", "b"), setOf("a"))
        assertEquals(listOf("b"), plan.aTelecharger)
    }

    @Test
    fun `nouvelle version — tout retélécharger et supprimer les histoires retirées`() {
        val plan = planifierSync(4, 3, listOf("a", "c"), setOf("a", "b"), setOf("a", "b"))
        assertEquals(listOf("a", "c"), plan.aTelecharger)
        assertEquals(setOf("b"), plan.aSupprimer)
    }

    @Test
    fun `reprise à la dernière carte, bornée`() {
        assertEquals(6, pageInitiale(6, lu = false, nbCartes = 18))
        assertEquals(17, pageInitiale(40, lu = false, nbCartes = 18))
        assertEquals(0, pageInitiale(-3, lu = false, nbCartes = 18))
    }

    @Test
    fun `histoire lue — on repart du début`() {
        assertEquals(0, pageInitiale(17, lu = true, nbCartes = 18))
    }

    @Test
    fun `lue à la dernière carte seulement`() {
        assertTrue(estDerniereCarte(17, 18))
        assertFalse(estDerniereCarte(16, 18))
        assertFalse(estDerniereCarte(0, 0))
    }

    @Test
    fun `thème inconnu classé en dernier`() {
        assertEquals(0, rangTheme("Histoire"))
        assertEquals(Int.MAX_VALUE, rangTheme("Cuisine"))
    }

    private fun resume(id: String, carte: Int = 0, lu: Boolean = false, majLe: Long = 0) =
        Resume(id, id, "Histoire", 5, 18, null, false, carte, lu, false, majLe)

    @Test
    fun `fil — en cours d'abord, puis non lues, puis lues`() {
        val liste = listOf(
            resume("lue", lu = true), resume("neuve1"), resume("encours-ancien", carte = 3, majLe = 1),
            resume("neuve2"), resume("encours-recent", carte = 5, majLe = 9),
        )
        val ordre = ordreFlux(liste, graine = 42)
        assertEquals(listOf("encours-recent", "encours-ancien"), ordre.take(2))
        assertEquals(setOf("neuve1", "neuve2"), ordre.subList(2, 4).toSet())
        assertEquals("lue", ordre.last())
    }

    @Test
    fun `fil — même graine, même ordre`() {
        val liste = (1..10).map { resume("h$it") }
        assertEquals(ordreFlux(liste, 7), ordreFlux(liste, 7))
    }
}
