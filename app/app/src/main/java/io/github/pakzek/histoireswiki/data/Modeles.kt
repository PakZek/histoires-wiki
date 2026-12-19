package io.github.pakzek.histoireswiki.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

/** Format de `content/index.json` (produit par `pipeline/build_index.py`). */
@Serializable
data class Index(
    val version: Int,
    val histoires: List<EntreeIndex>,
)

@Serializable
data class EntreeIndex(
    val id: String,
    val titre: String,
    val theme: String,
    @SerialName("duree_min") val dureeMin: Int,
    @SerialName("nb_cartes") val nbCartes: Int,
    @SerialName("couverture_url") val couvertureUrl: String? = null,
)

/** Format de `content/stories/<id>.json` (schéma `pipeline/schema/story.schema.json`). */
@Serializable
data class Histoire(
    val id: String,
    val titre: String,
    val theme: String,
    @SerialName("url_source") val urlSource: String,
    @SerialName("revision_wiki") val revisionWiki: Long,
    @SerialName("licence_texte") val licenceTexte: String,
    @SerialName("duree_min") val dureeMin: Int,
    val couverture: String? = null,
    val cartes: List<Carte>,
    val images: List<ImageWiki>,
) {
    fun image(id: String?): ImageWiki? = id?.let { cle -> images.firstOrNull { it.id == cle } }
}

@Serializable
data class Carte(
    val texte: String,
    @SerialName("extrait_source") val extraitSource: String,
    val image: String? = null,
)

@Serializable
data class ImageWiki(
    val id: String,
    val url: String,
    val auteur: String,
    val licence: String,
    @SerialName("page_commons") val pageCommons: String,
)

val JsonContenu = Json { ignoreUnknownKeys = true }

/** Ordre d'affichage des thèmes (liste fermée du schéma). Un thème inconnu passe à la fin. */
val ORDRE_THEMES = listOf(
    "Histoire", "Sciences", "Nature", "Arts et culture", "Architecture",
    "Géographie", "Techniques", "Informatique", "Société", "Sport",
)

fun rangTheme(theme: String): Int = ORDRE_THEMES.indexOf(theme).let { if (it < 0) Int.MAX_VALUE else it }
