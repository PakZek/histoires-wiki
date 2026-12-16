package io.github.pakzek.histoireswiki.data

import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

/** Histoire connue de l'index. `json` est le texte complet, null tant qu'il n'est pas téléchargé. */
@Entity(tableName = "histoires")
data class HistoireEntite(
    @PrimaryKey val id: String,
    val titre: String,
    val theme: String,
    val dureeMin: Int,
    val nbCartes: Int,
    val couvertureUrl: String?,
    val ordre: Int,
    val json: String?,
    /** Images préchargées pour la lecture hors ligne. */
    val horsLigne: Boolean,
)

/** Progression du lecteur, séparée pour survivre aux synchronisations. */
@Entity(tableName = "progression")
data class ProgressionEntite(
    @PrimaryKey val id: String,
    val derniereCarte: Int = 0,
    val lu: Boolean = false,
    val favori: Boolean = false,
    /** Dernière lecture, en millisecondes. */
    val majLe: Long = 0,
)

/** Ligne de l'accueil : métadonnées + progression, sans le texte. */
data class Resume(
    val id: String,
    val titre: String,
    val theme: String,
    val dureeMin: Int,
    val nbCartes: Int,
    val couvertureUrl: String?,
    val horsLigne: Boolean,
    @ColumnInfo(name = "derniereCarte") val derniereCarte: Int?,
    @ColumnInfo(name = "lu") val lu: Boolean?,
    @ColumnInfo(name = "favori") val favori: Boolean?,
    @ColumnInfo(name = "majLe") val majLe: Long?,
) {
    val estLue: Boolean get() = lu == true
    val estFavori: Boolean get() = favori == true
    val enCours: Boolean get() = !estLue && (derniereCarte ?: 0) > 0
}

@Dao
interface HistoireDao {
    @Query(
        """SELECT h.id, h.titre, h.theme, h.dureeMin, h.nbCartes, h.couvertureUrl, h.horsLigne,
                  p.derniereCarte, p.lu, p.favori, p.majLe
           FROM histoires h LEFT JOIN progression p ON p.id = h.id
           ORDER BY h.ordre""",
    )
    fun observerResumes(): Flow<List<Resume>>

    @Query(
        """SELECT h.id, h.titre, h.theme, h.dureeMin, h.nbCartes, h.couvertureUrl, h.horsLigne,
                  p.derniereCarte, p.lu, p.favori, p.majLe
           FROM histoires h LEFT JOIN progression p ON p.id = h.id
           WHERE h.id = :id""",
    )
    fun observerResume(id: String): Flow<Resume?>

    @Query("SELECT * FROM histoires WHERE id = :id")
    suspend fun histoire(id: String): HistoireEntite?

    @Query("SELECT * FROM histoires")
    suspend fun toutes(): List<HistoireEntite>

    @Upsert
    suspend fun enregistrer(histoires: List<HistoireEntite>)

    @Query("DELETE FROM histoires WHERE id IN (:ids)")
    suspend fun supprimer(ids: List<String>)

    @Query("UPDATE histoires SET json = :json, horsLigne = 0 WHERE id = :id")
    suspend fun enregistrerTexte(id: String, json: String)

    @Query("UPDATE histoires SET horsLigne = :horsLigne WHERE id = :id")
    suspend fun marquerHorsLigne(id: String, horsLigne: Boolean)

    @Query("INSERT OR IGNORE INTO progression (id, derniereCarte, lu, favori, majLe) VALUES (:id, 0, 0, 0, 0)")
    suspend fun assurerProgression(id: String)

    @Query("UPDATE progression SET derniereCarte = :carte, majLe = :maintenant WHERE id = :id")
    suspend fun enregistrerPosition(id: String, carte: Int, maintenant: Long)

    @Query("UPDATE progression SET lu = 1 WHERE id = :id")
    suspend fun marquerLu(id: String)

    @Query("UPDATE progression SET favori = NOT favori WHERE id = :id")
    suspend fun basculerFavori(id: String)
}

@Database(entities = [HistoireEntite::class, ProgressionEntite::class], version = 1, exportSchema = false)
abstract class BaseHistoires : RoomDatabase() {
    abstract fun dao(): HistoireDao
}
