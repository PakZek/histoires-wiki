package io.github.pakzek.histoireswiki.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import io.github.pakzek.histoireswiki.data.Resume

/** Part de l'écran à glisser pour changer de page, dans le fil comme dans le lecteur (défaut Compose : 0,5). */
const val SEUIL_GLISSER = 0.15f

@Composable
fun flingSensible(state: PagerState) = PagerDefaults.flingBehavior(state = state, snapPositionalThreshold = SEUIL_GLISSER)

/** Écran d'accueil : une couverture plein écran par histoire, en boucle. */
@Composable
fun EcranFlux(vm: AccueilViewModel, ouvrir: (String) -> Unit, ouvrirCatalogue: () -> Unit, ouvrirFavoris: () -> Unit) {
    val flux by vm.flux.collectAsStateWithLifecycle()
    val sync by vm.sync.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }

    LaunchedEffect(sync.erreur, flux?.isNotEmpty()) {
        if (sync.erreur != null && flux?.isNotEmpty() == true) {
            snackbar.showSnackbar("Mise à jour impossible, lecture des histoires déjà chargées.")
            vm.erreurVue()
        }
    }

    // Pas de marges du Scaffold : les couvertures passent sous les barres système.
    Scaffold(snackbarHost = { SnackbarHost(snackbar) }, contentWindowInsets = androidx.compose.foundation.layout.WindowInsets(0)) { _ ->
        val liste = flux
        when {
            liste == null || (liste.isEmpty() && sync.enCours) ->
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            liste.isEmpty() ->
                Column(
                    Modifier.fillMaxSize().padding(32.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text("Aucune histoire pour l'instant", style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Les histoires se chargent au premier lancement, avec une connexion Internet.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = vm::synchroniser) { Text("Réessayer") }
                }
            else -> Flux(liste, ouvrir, ouvrirCatalogue, ouvrirFavoris)
        }
    }
}

@Composable
internal fun Flux(resumes: List<Resume>, ouvrir: (String) -> Unit, ouvrirCatalogue: () -> Unit, ouvrirFavoris: () -> Unit) {
    val n = resumes.size
    // Boucle « infinie » : un très grand nombre de pages, départ au milieu, sur la 1re histoire.
    val milieu = Int.MAX_VALUE / 2
    val pager = rememberPagerState(initialPage = milieu - milieu % n) { if (n > 1) Int.MAX_VALUE else n }

    Box(Modifier.fillMaxSize()) {
        VerticalPager(
            state = pager,
            modifier = Modifier.fillMaxSize(),
            flingBehavior = flingSensible(pager),
            beyondViewportPageCount = 1, // la couverture suivante se charge d'avance
        ) { page ->
            val resume = resumes[page % n]
            PageFlux(resume, onClick = { ouvrir(resume.id) })
        }

        // Barre du haut, par-dessus les couvertures.
        Row(
            Modifier
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(Color.Black.copy(alpha = 0.45f), Color.Transparent)))
                .statusBarsPadding()
                .padding(start = 20.dp, end = 4.dp, top = 4.dp, bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("Histoires", style = MaterialTheme.typography.titleLarge, color = Color.White, modifier = Modifier.weight(1f))
            IconButton(onClick = ouvrirCatalogue) {
                Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Toutes les histoires", tint = Color.White)
            }
            IconButton(onClick = ouvrirFavoris) {
                Icon(Icons.Filled.FavoriteBorder, contentDescription = "Favoris", tint = Color.White)
            }
        }
    }
}

@Composable
private fun PageFlux(resume: Resume, onClick: () -> Unit) {
    Box(Modifier.fillMaxSize().background(teinteTheme(resume.theme)).clickable(onClick = onClick)) {
        if (resume.couvertureUrl != null) {
            AsyncImage(
                model = resume.couvertureUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
        }
        Box(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(0.45f to Color.Transparent, 1f to Color.Black.copy(alpha = 0.85f)),
            ),
        )
        Column(
            Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(start = 24.dp, end = 24.dp, bottom = 28.dp),
        ) {
            Text(resume.theme.uppercase(), style = StyleSurtitre, color = Color.White.copy(alpha = 0.85f))
            Spacer(Modifier.height(10.dp))
            Text(
                resume.titre,
                style = MaterialTheme.typography.displaySmall,
                color = Color.White,
                maxLines = 5,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(10.dp))
            Text(
                when {
                    resume.estLue -> "Déjà lue · ${resume.dureeMin} min"
                    resume.enCours -> "En cours · carte ${(resume.derniereCarte ?: 0) + 1} sur ${resume.nbCartes}"
                    else -> "${resume.dureeMin} min de lecture · ${resume.nbCartes} cartes"
                },
                style = MaterialTheme.typography.labelLarge,
                color = Color.White.copy(alpha = 0.85f),
            )
            Spacer(Modifier.height(20.dp))
            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color(0xFF1C1917)),
                modifier = Modifier.height(48.dp),
            ) {
                Text(if (resume.enCours) "Reprendre" else "Lire l'histoire")
            }
            Spacer(Modifier.height(16.dp))
            Text(
                "Glisse vers le haut pour une autre histoire",
                style = MaterialTheme.typography.labelMedium,
                color = Color.White.copy(alpha = 0.7f),
                modifier = Modifier.width(320.dp),
            )
        }
    }
}
