package io.github.pakzek.histoireswiki.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import io.github.pakzek.histoireswiki.HistoiresApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val depot = (application as HistoiresApp).depot

        setContent {
            ThemeHistoires {
                val nav = rememberNavController()
                // Un seul ViewModel d'accueil, partagé avec les favoris (lié à l'activité).
                val accueil: AccueilViewModel = viewModel(factory = viewModelFactory { initializer { AccueilViewModel(depot) } })

                NavHost(nav, startDestination = "flux") {
                    composable("flux") {
                        EcranFlux(
                            vm = accueil,
                            ouvrir = { id -> nav.navigate("lecteur/$id") },
                            ouvrirCatalogue = { nav.navigate("catalogue") },
                            ouvrirFavoris = { nav.navigate("favoris") },
                        )
                    }
                    composable("catalogue") {
                        EcranCatalogue(
                            vm = accueil,
                            ouvrir = { id -> nav.navigate("lecteur/$id") },
                            retour = { nav.popBackStack() },
                        )
                    }
                    composable("favoris") {
                        EcranFavoris(
                            vm = accueil,
                            ouvrir = { id -> nav.navigate("lecteur/$id") },
                            retour = { nav.popBackStack() },
                        )
                    }
                    composable("lecteur/{id}") { entree ->
                        val id = entree.arguments?.getString("id").orEmpty()
                        val lecteur: LecteurViewModel = viewModel(
                            factory = viewModelFactory { initializer { LecteurViewModel(depot, id) } },
                        )
                        EcranLecteur(lecteur, retour = { nav.popBackStack() })
                    }
                }
            }
        }
    }
}
