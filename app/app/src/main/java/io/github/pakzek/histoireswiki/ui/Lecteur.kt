package io.github.pakzek.histoireswiki.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import io.github.pakzek.histoireswiki.R
import io.github.pakzek.histoireswiki.data.Carte
import io.github.pakzek.histoireswiki.data.Histoire
import io.github.pakzek.histoireswiki.data.ImageWiki

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EcranLecteur(vm: LecteurViewModel, retour: () -> Unit) {
    val etat by vm.etat.collectAsStateWithLifecycle()
    val resume by vm.resume.collectAsStateWithLifecycle()
    val telechargement by vm.telechargement.collectAsStateWithLifecycle()
    val message by vm.message.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }

    LaunchedEffect(message) {
        message?.let {
            snackbar.showSnackbar(it)
            vm.messageVu()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(resume?.titre ?: "", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                navigationIcon = {
                    IconButton(onClick = retour) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour") }
                },
                actions = {
                    when {
                        resume?.horsLigne == true ->
                            Icon(
                                Icons.Filled.CheckCircle,
                                contentDescription = "Disponible hors ligne",
                                modifier = Modifier.padding(12.dp),
                            )
                        telechargement -> CircularProgressIndicator(Modifier.padding(12.dp).size(24.dp), strokeWidth = 2.dp)
                        etat is LecteurViewModel.Etat.Pret ->
                            IconButton(onClick = vm::rendreHorsLigne) {
                                Icon(painterResource(R.drawable.ic_download), contentDescription = "Télécharger pour lecture hors ligne")
                            }
                    }
                    IconButton(onClick = vm::basculerFavori) {
                        if (resume?.estFavori == true) {
                            Icon(Icons.Filled.Favorite, contentDescription = "Retirer des favoris")
                        } else {
                            Icon(Icons.Filled.FavoriteBorder, contentDescription = "Ajouter aux favoris")
                        }
                    }
                },
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { marges ->
        Box(Modifier.padding(marges).fillMaxSize()) {
            when (val e = etat) {
                LecteurViewModel.Etat.Chargement ->
                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                is LecteurViewModel.Etat.Erreur ->
                    Column(
                        Modifier.align(Alignment.Center).padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(e.message)
                        Spacer(Modifier.height(12.dp))
                        Button(onClick = vm::charger) { Text("Réessayer") }
                    }
                is LecteurViewModel.Etat.Pret -> Pages(e.histoire, e.pageInitiale, vm::pageVue)
            }
        }
    }
}

@Composable
internal fun Pages(histoire: Histoire, pageInitiale: Int, pageVue: (Int) -> Unit) {
    val nbPages = histoire.cartes.size + 1 // + page des sources et crédits
    val pager = rememberPagerState(initialPage = pageInitiale) { nbPages }

    LaunchedEffect(pager) {
        snapshotFlow { pager.settledPage }.collect(pageVue)
    }

    Column(Modifier.fillMaxSize()) {
        LinearProgressIndicator(
            progress = { (pager.currentPage + 1f) / nbPages },
            modifier = Modifier.fillMaxWidth(),
        )
        VerticalPager(state = pager, modifier = Modifier.fillMaxSize(), key = { it }) { page ->
            if (page < histoire.cartes.size) {
                PageCarte(histoire.cartes[page], histoire.image(histoire.cartes[page].image), page, histoire.cartes.size)
            } else {
                PageCredits(histoire)
            }
        }
    }
}

@Composable
private fun PageCarte(carte: Carte, image: ImageWiki?, page: Int, nbCartes: Int) {
    var extraitOuvert by rememberSaveable { mutableStateOf(false) }

    Column(Modifier.fillMaxSize()) {
        if (image != null) {
            AsyncImage(
                model = image.url,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
            )
        }
        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp),
            verticalArrangement = if (image == null) Arrangement.Center else Arrangement.Top,
        ) {
            Text(carte.texte, style = StyleLecture)
            Spacer(Modifier.height(16.dp))
            Text(
                "${page + 1} / $nbCartes",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            TextButton(onClick = { extraitOuvert = true }, modifier = Modifier.padding(top = 4.dp)) {
                Text("Voir le passage de Wikipédia")
            }
        }
    }

    if (extraitOuvert) {
        AlertDialog(
            onDismissRequest = { extraitOuvert = false },
            confirmButton = { TextButton(onClick = { extraitOuvert = false }) { Text("Fermer") } },
            title = { Text("Passage source") },
            text = { Text(carte.extraitSource, modifier = Modifier.verticalScroll(rememberScrollState())) },
        )
    }
}

@Composable
private fun PageCredits(histoire: Histoire) {
    val liens = LocalUriHandler.current
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Sources", style = MaterialTheme.typography.headlineSmall)
        Text(
            "Histoire écrite à partir de l'article Wikipédia « ${titreArticle(histoire.urlSource)} » " +
                "(révision ${histoire.revisionWiki}), dont le texte est sous licence ${histoire.licenceTexte}. " +
                "Chaque carte a été vérifiée contre le passage de l'article qu'elle cite.",
            style = MaterialTheme.typography.bodyMedium,
        )
        OutlinedButton(onClick = { liens.openUri(histoire.urlSource) }) { Text("Lire l'article sur Wikipédia") }

        if (histoire.images.isNotEmpty()) {
            HorizontalDivider()
            Text("Images", style = MaterialTheme.typography.titleMedium)
            histoire.images.forEach { img ->
                Column {
                    Text("${img.auteur} — ${img.licence}", style = MaterialTheme.typography.bodySmall)
                    TextButton(onClick = { liens.openUri(img.pageCommons) }) { Text("Page Wikimedia Commons") }
                }
            }
        }
    }
}

private fun titreArticle(url: String): String =
    java.net.URLDecoder.decode(url.substringAfterLast("/wiki/"), "UTF-8").replace('_', ' ')
