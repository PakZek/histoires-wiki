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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import io.github.pakzek.histoireswiki.data.Resume
import io.github.pakzek.histoireswiki.data.rangTheme

private val MARGE = 20.dp
private val FORME_COUVERTURE = RoundedCornerShape(10.dp)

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
            snackbar.showSnackbar("Mise à jour impossible, lecture des histoires déjà chargées.")
            vm.erreurVue()
        }
    }

    Scaffold(snackbarHost = { SnackbarHost(snackbar) }) { marges ->
        PullToRefreshBox(
            isRefreshing = sync.enCours,
            onRefresh = vm::synchroniser,
            modifier = Modifier.padding(marges).fillMaxSize(),
        ) {
            val liste = resumes
            when {
                liste == null || (liste.isEmpty() && sync.enCours) -> Centre { CircularProgressIndicator() }
                liste.isEmpty() -> Centre {
                    Text("Aucune histoire pour l'instant", style = MaterialTheme.typography.titleLarge)
                    Text(
                        "Les histoires se chargent au premier lancement, avec une connexion Internet.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 32.dp, vertical = 12.dp),
                    )
                    Button(onClick = vm::synchroniser) { Text("Réessayer") }
                }
                else -> ListeAccueil(liste, ouvrir, ouvrirFavoris)
            }
        }
    }
}

@Composable
internal fun ListeAccueil(resumes: List<Resume>, ouvrir: (String) -> Unit, ouvrirFavoris: () -> Unit = {}) {
    val enCours = resumes.filter { it.enCours }.sortedByDescending { it.majLe ?: 0 }
    val une = resumes.firstOrNull { !it.estLue && !it.enCours }
    val parTheme = resumes.groupBy { it.theme }.toList().sortedBy { rangTheme(it.first) }

    LazyColumn(contentPadding = PaddingValues(bottom = 32.dp)) {
        item(key = "entete") { Entete(resumes.size, ouvrirFavoris) }
        if (une != null) item(key = "une") { ALaUne(une, onClick = { ouvrir(une.id) }) }
        if (enCours.isNotEmpty()) {
            item(key = "reprendre") { Rangee("Reprendre", null, enCours, ouvrir) }
        }
        items(parTheme, key = { it.first }) { (theme, liste) -> Rangee(theme, liste.size, liste, ouvrir) }
    }
}

@Composable
private fun Entete(total: Int, ouvrirFavoris: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(start = MARGE, end = 8.dp, top = 20.dp, bottom = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text("Histoires", style = MaterialTheme.typography.displaySmall)
            Text(
                "$total récits de Wikipédia · 5 min chacun",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        IconButton(onClick = ouvrirFavoris, modifier = Modifier.size(48.dp)) {
            Icon(Icons.Filled.FavoriteBorder, contentDescription = "Favoris")
        }
    }
}

/** Grande carte de l'histoire suggérée : image pleine largeur, titre sur dégradé. */
@Composable
private fun ALaUne(resume: Resume, onClick: () -> Unit) {
    Column(Modifier.padding(horizontal = MARGE).padding(bottom = 12.dp)) {
        Text("À LA UNE", style = StyleSurtitre, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(8.dp))
        Box(
            Modifier
                .fillMaxWidth()
                .aspectRatio(4f / 3f)
                .clip(RoundedCornerShape(14.dp))
                .clickable(onClick = onClick),
        ) {
            if (resume.couvertureUrl != null) {
                Couverture(resume, Modifier.fillMaxSize(), forme = RoundedCornerShape(0.dp))
            } else {
                Box(Modifier.fillMaxSize().background(teinteTheme(resume.theme)))
            }
            Box(
                Modifier.fillMaxSize().background(
                    Brush.verticalGradient(0.35f to Color.Transparent, 1f to Color.Black.copy(alpha = 0.78f)),
                ),
            )
            Column(Modifier.align(Alignment.BottomStart).padding(18.dp)) {
                Text(resume.theme.uppercase(), style = StyleSurtitre, color = Color.White.copy(alpha = 0.85f))
                Spacer(Modifier.height(6.dp))
                Text(
                    resume.titre,
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    maxLines = 4,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    "${resume.dureeMin} min de lecture · ${resume.nbCartes} cartes",
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White.copy(alpha = 0.85f),
                )
            }
        }
    }
}

@Composable
private fun Rangee(titre: String, nombre: Int?, resumes: List<Resume>, ouvrir: (String) -> Unit) {
    Column(Modifier.padding(top = 20.dp)) {
        Row(Modifier.padding(horizontal = MARGE), verticalAlignment = Alignment.Bottom) {
            Text(titre, style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
            if (nombre != null) {
                Text(
                    if (nombre > 1) "$nombre histoires" else "1 histoire",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        Spacer(Modifier.height(12.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = MARGE),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            items(resumes, key = { it.id }) { CarteResume(it, onClick = { ouvrir(it.id) }) }
        }
    }
}

@Composable
fun CarteResume(resume: Resume, onClick: () -> Unit, modifier: Modifier = Modifier.width(156.dp)) {
    Column(
        modifier
            .clickable(onClick = onClick)
            .semantics(mergeDescendants = true) {},
    ) {
        Box {
            Couverture(resume, Modifier.fillMaxWidth().aspectRatio(3f / 4f))
            if (resume.estLue) PastilleLue(Modifier.align(Alignment.TopEnd).padding(8.dp))
        }
        if (resume.enCours) {
            Spacer(Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = { ((resume.derniereCarte ?: 0) + 1f) / resume.nbCartes.coerceAtLeast(1) },
                modifier = Modifier.fillMaxWidth().height(3.dp),
                strokeCap = StrokeCap.Round,
                gapSize = 0.dp,
                drawStopIndicator = {},
                trackColor = MaterialTheme.colorScheme.outlineVariant,
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(
            resume.titre,
            style = MaterialTheme.typography.titleMedium,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
        )
        Spacer(Modifier.height(4.dp))
        Statut(resume)
    }
}

@Composable
private fun PastilleLue(modifier: Modifier) {
    Box(
        modifier
            .size(26.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primary)
            .semantics { contentDescription = "Lue" },
        contentAlignment = Alignment.Center,
    ) {
        Icon(Icons.Filled.Check, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(16.dp))
    }
}

@Composable
fun Couverture(
    resume: Resume,
    modifier: Modifier,
    forme: RoundedCornerShape = FORME_COUVERTURE,
    afficherTheme: Boolean = true,
) {
    if (resume.couvertureUrl != null) {
        AsyncImage(
            model = resume.couvertureUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = modifier.clip(forme).background(MaterialTheme.colorScheme.surfaceContainerHigh),
        )
    } else {
        // Pas d'image libre adaptée : une couverture typographique teintée selon le thème.
        Box(modifier.clip(forme).background(teinteTheme(resume.theme)).padding(14.dp)) {
            if (afficherTheme) {
                Text(
                    resume.theme.uppercase(),
                    style = StyleSurtitre,
                    color = Color.White.copy(alpha = 0.9f),
                    modifier = Modifier.align(Alignment.TopStart),
                )
            }
            Text(
                resume.titre.substringBefore(" :").substringBefore(",").take(40),
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                maxLines = 4,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.align(Alignment.BottomStart),
            )
        }
    }
}

@Composable
fun Statut(resume: Resume) {
    val texte = when {
        resume.estLue -> "Lue · ${resume.dureeMin} min"
        resume.enCours -> "Carte ${(resume.derniereCarte ?: 0) + 1} sur ${resume.nbCartes}"
        else -> "${resume.dureeMin} min · ${resume.nbCartes} cartes"
    }
    Text(
        texte,
        style = MaterialTheme.typography.labelMedium,
        color = if (resume.enCours) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

@Composable
private fun Centre(contenu: @Composable () -> Unit) {
    Column(
        Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) { contenu() }
}
