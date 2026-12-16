package io.github.pakzek.histoireswiki.data

/**
 * Logique pure (sans Android), testée en JVM.
 */

/** Ce que la synchronisation doit faire, d'après l'index distant et l'état local. */
data class PlanSync(
    val aTelecharger: List<String>,
    val aSupprimer: Set<String>,
) {
    val rienAFaire: Boolean get() = aTelecharger.isEmpty() && aSupprimer.isEmpty()
}

/**
 * - Nouvelle version d'index : on retélécharge toutes les histoires (une histoire corrigée
 *   garde le même id, seul le numéro de version de l'index change).
 * - Même version : on ne télécharge que les histoires dont le texte manque en local
 *   (échec lors d'une synchronisation précédente).
 * - Une histoire retirée de l'index est supprimée (sa progression est conservée à part).
 */
fun planifierSync(
    versionDistante: Int,
    versionLocale: Int?,
    idsIndex: List<String>,
    idsLocaux: Set<String>,
    idsAvecTexte: Set<String>,
): PlanSync {
    val aSupprimer = idsLocaux - idsIndex.toSet()
    val aTelecharger = if (versionDistante != versionLocale) idsIndex else idsIndex.filter { it !in idsAvecTexte }
    return PlanSync(aTelecharger, aSupprimer)
}

/** Page où rouvrir une histoire : la dernière carte vue, sauf si l'histoire est finie. */
fun pageInitiale(derniereCarte: Int, lu: Boolean, nbCartes: Int): Int =
    if (lu || nbCartes <= 0) 0 else derniereCarte.coerceIn(0, nbCartes - 1)

/** Une histoire est lue quand le lecteur atteint sa dernière carte. */
fun estDerniereCarte(page: Int, nbCartes: Int): Boolean = nbCartes > 0 && page >= nbCartes - 1

/** URL des images à mettre en cache pour la lecture hors ligne (couverture comprise). */
fun urlsImages(histoire: Histoire): List<String> = histoire.images.map { it.url }.distinct()
