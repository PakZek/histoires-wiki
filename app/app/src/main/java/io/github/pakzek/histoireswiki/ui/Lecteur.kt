package io.github.pakzek.histoireswiki.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import io.github.pakzek.histoireswiki.R
import io.github.pakzek.histoireswiki.data.Carte
import io.github.pakzek.histoireswiki.data.Histoire
import io.github.pakzek.histoireswiki.data.ImageWiki

/** Largeur maximale du texte : garde une longueur de ligne lisible sur tablette. */
private val MESURE = 600.dp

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
                title = {
                    Text(
                        resume?.titre ?: "",
                        style = MaterialTheme.typography.titleSmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
                navigationIcon = {
                    IconButton(onClick = retour) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour") }
                },
                actions = {
                    when {
                        resume?.horsLigne == true ->
                            Box(Modifier.size(48.dp), contentAlignment = Alignment.Center) {
                                Icon(
                                    Icons.Filled.CheckCircle,
                                    contentDescription = "Disponible hors ligne",
                                    tint = MaterialTheme.colorScheme.primary,
                                )
                            }
                        telechargement ->
                            Box(Modifier.size(48.dp), contentAlignment = Alignment.Center) {
                                CircularProgressIndicator(Modifier.size(22.dp), strokeWidth = 2.dp)
                            }
                        etat is LecteurViewModel.Etat.Pret ->
                            IconButton(onClick = vm::rendreHorsLigne) {
                                Icon(painterResource(R.drawable.ic_download), contentDescription = "Télécharger pour lire hors ligne")
                            }
                    }
                    IconButton(onClick = vm::basculerFavori) {
                        if (resume?.estFavori == true) {
                            Icon(Icons.Filled.Favorite, contentDescription = "Retirer des favoris", tint = MaterialTheme.colorScheme.primary)
                        } else {
                            Icon(Icons.Filled.FavoriteBorder, contentDescription = "Ajouter aux favoris")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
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
                        Modifier.align(Alignment.Center).padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text("Histoire indisponible", style = MaterialTheme.typography.titleLarge)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            e.message,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(Modifier.height(16.dp))
                        Button(onClick = vm::charger) { Text("Réessayer") }
                    }
                is LecteurViewModel.Etat.Pret -> Pages(e.histoire, e.pageInitiale, vm::pageVue, retour)
            }
        }
    }
}

@Composable
internal fun Pages(histoire: Histoire, pageInitiale: Int, pageVue: (Int) -> Unit, terminer: () -> Unit = {}) {
    val nbCartes = histoire.cartes.size
    val pager = rememberPagerState(initialPage = pageInitiale) { nbCartes + 1 } // + page des sources
    var extrait by rememberSaveable { mutableStateOf<String?>(null) }

    LaunchedEffect(pager) {
        snapshotFlow { pager.settledPage }.collect(pageVue)
    }

    Column(Modifier.fillMaxSize()) {
        LinearProgressIndicator(
            progress = { ((pager.currentPage + 1f) / nbCartes).coerceAtMost(1f) },
            modifier = Modifier.fillMaxWidth().height(3.dp),
            strokeCap = StrokeCap.Butt,
            gapSize = 0.dp,
            drawStopIndicator = {},
            trackColor = MaterialTheme.colorScheme.outlineVariant,
        )
        VerticalPager(
            state = pager,
            modifier = Modifier.fillMaxSize(),
            key = { it },
            flingBehavior = flingSensible(pager),
        ) { page ->
            if (page < nbCartes) {
                val carte = histoire.cartes[page]
                // Sur la 1re carte, la couverture vient d'être vue en plein écran : on ne la répète pas.
                val image = histoire.image(carte.image).takeUnless { page == 0 && carte.image == histoire.couverture }
                PageCarte(
                    histoire = histoire,
                    carte = carte,
                    image = image,
                    page = page,
                    voirSource = { extrait = carte.extraitSource },
                )
            } else {
                PageFin(histoire, terminer)
            }
        }
    }

    extrait?.let { SourceCarte(it, fermer = { extrait = null }) }
}

@Composable
private fun PageCarte(histoire: Histoire, carte: Carte, image: ImageWiki?, page: Int, voirSource: () -> Unit) {
    val nbCartes = histoire.cartes.size
    Column(Modifier.fillMaxSize()) {
        if (image != null) ImageCarte(image)
        Column(
            Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = if (image == null) Arrangement.Center else Arrangement.Top,
        ) {
            Column(Modifier.widthIn(max = MESURE).fillMaxWidth().padding(vertical = 24.dp)) {
                if (page == 0) {
                    Text(histoire.theme.uppercase(), style = StyleSurtitre, color = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.height(8.dp))
                    Text(histoire.titre, style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "${histoire.dureeMin} min de lecture · $nbCartes cartes",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(20.dp))
                    Box(Modifier.width(40.dp).height(2.dp).background(MaterialTheme.colorScheme.primary))
                    Spacer(Modifier.height(20.dp))
                }
                Text(carte.texte, style = StyleLecture, color = MaterialTheme.colorScheme.onSurface)
            }
        }
        // Pied de carte fixé en bas de l'écran, hors de la zone qui défile.
        if (page == 0) IndiceGeste()
        Row(
            Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 12.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                "${page + 1} / $nbCartes",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f),
            )
            TextButton(onClick = voirSource) {
                Icon(Icons.Outlined.Info, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Source")
            }
        }
    }
}

/** Image de carte, pleine largeur, avec son crédit (exigé par les licences CC BY). */
@Composable
private fun ImageCarte(image: ImageWiki) {
    Box(
        Modifier
            .fillMaxWidth()
            .height(240.dp)
            .background(MaterialTheme.colorScheme.surfaceContainerHigh),
    ) {
        AsyncImage(
            model = image.url,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        Box(
            Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f))))
                .padding(start = 12.dp, end = 12.dp, top = 18.dp, bottom = 6.dp),
        ) {
            Text(
                "${image.auteur} · ${image.licence}",
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.92f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.align(Alignment.BottomEnd),
            )
        }
    }
}

/** Indique le geste attendu sur la première carte. */
@Composable
private fun IndiceGeste() {
    Column(
        Modifier.fillMaxWidth().padding(top = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(Icons.Filled.KeyboardArrowUp, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(
            "Glisse vers le haut pour continuer",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SourceCarte(extrait: String, fermer: () -> Unit) {
    ModalBottomSheet(onDismissRequest = fermer) {
        Column(
            Modifier
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .padding(bottom = 24.dp)
                .navigationBarsPadding(),
        ) {
            Text("PASSAGE DE WIKIPÉDIA", style = StyleSurtitre, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(6.dp))
            Text(
                "Le texte de la carte repose sur ce passage de l'article, cité tel quel.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(16.dp))
            Row(Modifier.height(IntrinsicSize.Min)) {
                Box(Modifier.width(3.dp).fillMaxHeight().background(MaterialTheme.colorScheme.primary))
                Spacer(Modifier.width(14.dp))
                Text(
                    extrait,
                    style = StyleLecture.copy(fontSize = 17.sp, lineHeight = 27.sp, fontStyle = FontStyle.Italic),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

@Composable
private fun PageFin(histoire: Histoire, terminer: () -> Unit) {
    val liens = LocalUriHandler.current
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(Modifier.widthIn(max = MESURE).fillMaxWidth()) {
            Text("Fin", style = MaterialTheme.typography.displaySmall, modifier = Modifier.align(Alignment.CenterHorizontally))
            Spacer(Modifier.height(8.dp))
            Box(
                Modifier.align(Alignment.CenterHorizontally).width(40.dp).height(2.dp)
                    .background(MaterialTheme.colorScheme.primary),
            )
            Spacer(Modifier.height(24.dp))
            Button(onClick = terminer, modifier = Modifier.fillMaxWidth().height(52.dp)) { Text("Retour aux histoires") }
            Spacer(Modifier.height(36.dp))

            Text("SOURCE", style = StyleSurtitre, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(8.dp))
            Text(
                "Écrit à partir de l'article Wikipédia « ${titreArticle(histoire.urlSource)} » " +
                    "(révision ${histoire.revisionWiki}), texte sous licence ${histoire.licenceTexte}. " +
                    "Chaque carte a été vérifiée contre le passage de l'article qu'elle cite.",
                style = MaterialTheme.typography.bodyMedium,
            )
            Spacer(Modifier.height(12.dp))
            OutlinedButton(onClick = { liens.openUri(histoire.urlSource) }) { Text("Lire l'article sur Wikipédia") }

            if (histoire.images.isNotEmpty()) {
                Spacer(Modifier.height(32.dp))
                Text("IMAGES", style = StyleSurtitre, color = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(4.dp))
                histoire.images.forEach { img ->
                    HorizontalDivider(Modifier.padding(vertical = 8.dp), color = MaterialTheme.colorScheme.outlineVariant)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(img.auteur, style = MaterialTheme.typography.bodyMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                            Text(img.licence, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        TextButton(onClick = { liens.openUri(img.pageCommons) }) { Text("Commons") }
                    }
                }
            }

            Spacer(Modifier.height(32.dp))
            Text(
                "Polices Literata et Public Sans, sous licence SIL Open Font License.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

private fun titreArticle(url: String): String =
    java.net.URLDecoder.decode(url.substringAfterLast("/wiki/"), "UTF-8").replace('_', ' ')
