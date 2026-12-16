package io.github.pakzek.histoireswiki.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EcranFavoris(vm: AccueilViewModel, ouvrir: (String) -> Unit, retour: () -> Unit) {
    val resumes by vm.resumes.collectAsStateWithLifecycle()
    val favoris = resumes.orEmpty().filter { it.estFavori }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Favoris") },
                navigationIcon = {
                    IconButton(onClick = retour) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour") }
                },
            )
        },
    ) { marges ->
        if (favoris.isEmpty()) {
            Text(
                "Aucun favori. Touche le cœur en lisant une histoire pour l'ajouter ici.",
                modifier = Modifier.padding(marges).padding(24.dp),
            )
        } else {
            LazyColumn(
                Modifier.padding(marges).fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                items(favoris, key = { it.id }) { r ->
                    Row(
                        Modifier.fillMaxWidth().clickable { ouvrir(r.id) },
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Couverture(r, Modifier.size(96.dp, 72.dp))
                        Column(Modifier.weight(1f)) {
                            Text(r.titre, style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
                            Text(r.theme, style = MaterialTheme.typography.bodySmall)
                            Statut(r)
                        }
                    }
                }
            }
        }
    }
}
