package io.github.pakzek.histoireswiki.data

import android.content.SharedPreferences
import androidx.core.content.edit
import androidx.room.withTransaction
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException

/** Lecture du contenu publié sur GitHub (index et histoires). */
class Distant(private val client: OkHttpClient, private val baseUrl: String) {

    suspend fun index(): Index = JsonContenu.decodeFromString(Index.serializer(), texte("index.json"))

    /** Renvoie le JSON brut, stocké tel quel en base. */
    suspend fun histoireJson(id: String): String = texte("stories/$id.json").also {
        JsonContenu.decodeFromString(Histoire.serializer(), it) // refuse un fichier illisible
    }

    private suspend fun texte(chemin: String): String = withContext(Dispatchers.IO) {
        client.newCall(Request.Builder().url(baseUrl + chemin).build()).execute().use { reponse ->
            if (!reponse.isSuccessful) throw IOException("HTTP ${reponse.code} sur $chemin")
            reponse.body?.string() ?: throw IOException("Réponse vide sur $chemin")
        }
    }
}

sealed interface ResultatSync {
    data object AJour : ResultatSync
    data class MisAJour(val telechargees: Int, val echecs: Int) : ResultatSync
    data class Erreur(val message: String) : ResultatSync
}

class Depot(
    private val base: BaseHistoires,
    private val distant: Distant,
    private val prefs: SharedPreferences,
    /** Met une image en cache disque ; renvoie false en cas d'échec. */
    private val prechargerImage: suspend (String) -> Boolean,
) {
    private val dao = base.dao()

    val resumes: Flow<List<Resume>> = dao.observerResumes()

    fun resume(id: String): Flow<Resume?> = dao.observerResume(id)

    suspend fun synchroniser(): ResultatSync {
        val index = try {
            distant.index()
        } catch (e: Exception) {
            return ResultatSync.Erreur(e.message ?: e.javaClass.simpleName)
        }
        val locales = dao.toutes().associateBy { it.id }
        val versionLocale = prefs.getInt(CLE_VERSION, -1).takeIf { it >= 0 }
        val plan = planifierSync(
            versionDistante = index.version,
            versionLocale = versionLocale,
            idsIndex = index.histoires.map { it.id },
            idsLocaux = locales.keys,
            idsAvecTexte = locales.values.filter { it.json != null }.map { it.id }.toSet(),
        )
        if (plan.rienAFaire) return ResultatSync.AJour

        val textes = mutableMapOf<String, String>()
        var echecs = 0
        for (id in plan.aTelecharger) {
            try {
                textes[id] = distant.histoireJson(id)
            } catch (e: Exception) {
                echecs++
            }
        }

        base.withTransaction {
            dao.enregistrer(
                index.histoires.mapIndexed { rang, entree ->
                    val ancienne = locales[entree.id]
                    val json = textes[entree.id] ?: ancienne?.json
                    HistoireEntite(
                        id = entree.id,
                        titre = entree.titre,
                        theme = entree.theme,
                        dureeMin = entree.dureeMin,
                        nbCartes = entree.nbCartes,
                        couvertureUrl = entree.couvertureUrl,
                        ordre = rang,
                        json = json,
                        // Texte inchangé : les images en cache restent valables.
                        horsLigne = ancienne?.horsLigne == true && ancienne.json == json,
                    )
                },
            )
            if (plan.aSupprimer.isNotEmpty()) dao.supprimer(plan.aSupprimer.toList())
        }
        // La version n'est retenue que si tout est arrivé : sinon on réessaiera au prochain lancement.
        if (echecs == 0) prefs.edit { putInt(CLE_VERSION, index.version) }
        return ResultatSync.MisAJour(textes.size, echecs)
    }

    /** Texte d'une histoire, téléchargé à la demande s'il manque. */
    suspend fun histoire(id: String): Histoire {
        val json = dao.histoire(id)?.json ?: distant.histoireJson(id).also { dao.enregistrerTexte(id, it) }
        return JsonContenu.decodeFromString(Histoire.serializer(), json)
    }

    /** Précharge toutes les images de l'histoire. Renvoie le nombre d'images en échec. */
    suspend fun rendreHorsLigne(histoire: Histoire): Int {
        val echecs = urlsImages(histoire).count { !prechargerImage(it) }
        dao.marquerHorsLigne(histoire.id, echecs == 0)
        return echecs
    }

    suspend fun enregistrerPosition(id: String, carte: Int, nbCartes: Int) {
        base.withTransaction {
            dao.assurerProgression(id)
            dao.enregistrerPosition(id, carte, System.currentTimeMillis())
            if (estDerniereCarte(carte, nbCartes)) dao.marquerLu(id)
        }
    }

    suspend fun basculerFavori(id: String) {
        base.withTransaction {
            dao.assurerProgression(id)
            dao.basculerFavori(id)
        }
    }

    private companion object {
        const val CLE_VERSION = "version_index"
    }
}
