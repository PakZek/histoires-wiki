package io.github.pakzek.histoireswiki.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.pakzek.histoireswiki.data.Depot
import io.github.pakzek.histoireswiki.data.Histoire
import io.github.pakzek.histoireswiki.data.Resume
import io.github.pakzek.histoireswiki.data.ResultatSync
import io.github.pakzek.histoireswiki.data.ordreFlux
import io.github.pakzek.histoireswiki.data.pageInitiale
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AccueilViewModel(private val depot: Depot) : ViewModel() {

    data class EtatSync(val enCours: Boolean = false, val erreur: String? = null)

    /** null tant que la base n'a pas répondu (évite d'afficher « vide » au démarrage). */
    val resumes: StateFlow<List<Resume>?> =
        depot.resumes.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    /**
     * Fil de découverte : l'ordre est tiré une fois, puis gardé tant que la liste des histoires
     * ne change pas (lire une histoire ne la déplace pas sous les doigts du lecteur).
     */
    private var ordre: List<String> = emptyList()

    val flux: StateFlow<List<Resume>?> = depot.resumes
        .map { liste ->
            if (ordre.toSet() != liste.map { it.id }.toSet()) ordre = ordreFlux(liste, System.nanoTime())
            val parId = liste.associateBy { it.id }
            ordre.mapNotNull { parId[it] }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    private val _sync = MutableStateFlow(EtatSync())
    val sync: StateFlow<EtatSync> = _sync.asStateFlow()

    init {
        synchroniser()
    }

    fun synchroniser() {
        if (_sync.value.enCours) return
        _sync.value = EtatSync(enCours = true)
        viewModelScope.launch {
            val erreur = when (val r = depot.synchroniser()) {
                is ResultatSync.Erreur -> r.message
                is ResultatSync.MisAJour -> if (r.echecs > 0) "${r.echecs} histoire(s) non téléchargée(s)" else null
                ResultatSync.AJour -> null
            }
            _sync.value = EtatSync(enCours = false, erreur = erreur)
        }
    }

    fun erreurVue() = _sync.update { it.copy(erreur = null) }
}

class LecteurViewModel(private val depot: Depot, private val id: String) : ViewModel() {

    sealed interface Etat {
        data object Chargement : Etat
        data class Erreur(val message: String) : Etat
        data class Pret(val histoire: Histoire, val pageInitiale: Int) : Etat
    }

    private val _etat = MutableStateFlow<Etat>(Etat.Chargement)
    val etat: StateFlow<Etat> = _etat.asStateFlow()

    val resume: StateFlow<Resume?> =
        depot.resume(id).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    private val _telechargement = MutableStateFlow(false)
    val telechargement: StateFlow<Boolean> = _telechargement.asStateFlow()

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    init {
        charger()
    }

    fun charger() {
        _etat.value = Etat.Chargement
        viewModelScope.launch {
            _etat.value = try {
                val histoire = depot.histoire(id)
                // La page de reprise est figée à l'ouverture : la lecture la modifie ensuite.
                val r = depot.resume(id).first()
                Etat.Pret(histoire, pageInitiale(r?.derniereCarte ?: 0, r?.estLue == true, histoire.cartes.size))
            } catch (e: Exception) {
                Etat.Erreur("Histoire indisponible hors connexion. Réessaie avec Internet.")
            }
        }
    }

    fun pageVue(page: Int) {
        val pret = _etat.value as? Etat.Pret ?: return
        if (page >= pret.histoire.cartes.size) return // page des crédits
        viewModelScope.launch { depot.enregistrerPosition(id, page, pret.histoire.cartes.size) }
    }

    fun basculerFavori() {
        viewModelScope.launch { depot.basculerFavori(id) }
    }

    fun rendreHorsLigne() {
        val pret = _etat.value as? Etat.Pret ?: return
        if (_telechargement.value) return
        _telechargement.value = true
        viewModelScope.launch {
            val echecs = depot.rendreHorsLigne(pret.histoire)
            _message.value = if (echecs == 0) "Disponible hors ligne" else "$echecs image(s) non téléchargée(s), réessaie plus tard"
            _telechargement.value = false
        }
    }

    fun messageVu() {
        _message.value = null
    }
}
