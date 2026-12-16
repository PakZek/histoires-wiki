package io.github.pakzek.histoireswiki.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import io.github.pakzek.histoireswiki.data.Resume
import io.github.pakzek.histoireswiki.data.rangTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EcranAccueil(vm: AccueilViewModel, ouvrir: (String) -> Unit, ouvrirFavoris: () -> Unit) {
    val resumes by vm.resumes.collectAsStateWithLifecycle()
    val sync by vm.sync.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }

    LaunchedEffect(sync.erreur, resumes?.isNotEmpty()) {
        // Hors ligne avec des histoires déjà en base : on le signale sans bloquer.
        val erreur = sync.erreur
        if (erreur != null && resumes?.isNotEmpty() == true) {
            snackbar.showSnackbar("Mise à jour impossible : $erreur")
            vm.erreurVue()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Histoires") },
                actions = {
                    IconButton(onClick = ouvrirFavoris) { Icon(Icons.Filled.Favorite, contentDescription = "Favoris") }
                },
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { marges ->
        PullToRefreshBox(
            isRefreshing = sync.enCours,
            onRefresh = vm::synchroniser,
            modifier = Modifier.padding(marges).fillMaxSize(),
        ) {
            val liste = resumes
            when {
                liste == null -> Centre { CircularProgressIndicator() }
                liste.isEmpty() && sync.enCours -> Centre { CircularProgressIndicator() }
                liste.isEmpty() -> Centre {
                    Text(
                        "Les histoires se chargent au premier lancement, avec une connexion Internet.",
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(24.dp),
                    )
                    Button(onClick = vm::synchroniser) { Text("Réessayer") }
                }
                else -> ListeAccueil(liste, ouvrir)
            }
        }
    }
}

@Composable
internal fun ListeAccueil(resumes: List<Resume>, ouvrir: (String) -> Unit) {
    val enCours = resumes.filter { it.enCours }.sortedByDescending { it.majLe ?: 0 }
    val parTheme = resumes.groupBy { it.theme }.toList().sortedBy { rangTheme(it.first) }

    LazyColumn(contentPadding = PaddingValues(vertical = 8.dp)) {
        if (enCours.isNotEmpty()) item(key = "reprendre") { Rangee("Reprendre", enCours, ouvrir) }
        items(parTheme, key = { it.first }) { (theme, liste) -> Rangee(theme, liste, ouvrir) }
    }
}

@Composable
private fun Rangee(titre: String, resumes: List<Resume>, ouvrir: (String) -> Unit) {
    Column(Modifier.padding(vertical = 8.dp)) {
        Text(
            titre,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
        )
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(resumes, key = { it.id }) { CarteResume(it, onClick = { ouvrir(it.id) }) }
        }
    }
}

@Composable
fun CarteResume(resume: Resume, onClick: () -> Unit, modifier: Modifier = Modifier.width(200.dp)) {
    Column(modifier.clickable(onClick = onClick)) {
        Couverture(resume, Modifier.fillMaxWidth().aspectRatio(4f / 3f))
        Spacer(Modifier.height(6.dp))
        Text(
            resume.titre,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
        )
        Statut(resume)
    }
}

@Composable
fun Couverture(resume: Resume, modifier: Modifier) {
    val forme = RoundedCornerShape(12.dp)
    if (resume.couvertureUrl != null) {
        AsyncImage(
            model = resume.couvertureUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = modifier.clip(forme).background(MaterialTheme.colorScheme.surfaceVariant),
        )
    } else {
        Box(
            modifier.clip(forme).background(MaterialTheme.colorScheme.secondaryContainer),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                resume.theme,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
            )
        }
    }
}

@Composable
fun Statut(resume: Resume) {
    val style = MaterialTheme.typography.bodySmall
    val couleur = MaterialTheme.colorScheme.onSurfaceVariant
    Row(verticalAlignment = Alignment.CenterVertically) {
        when {
            resume.estLue -> {
                Icon(
                    Icons.Filled.CheckCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(14.dp),
                )
                Text(" Lue · ${resume.dureeMin} min", style = style, color = couleur)
            }
            resume.enCours ->
                Text("Carte ${(resume.derniereCarte ?: 0) + 1}/${resume.nbCartes}", style = style, color = couleur)
            else -> Text("${resume.dureeMin} min · ${resume.nbCartes} cartes", style = style, color = couleur)
        }
    }
}

@Composable
private fun Centre(contenu: @Composable () -> Unit) {
    Column(
        Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) { contenu() }
}
