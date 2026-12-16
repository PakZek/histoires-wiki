package io.github.pakzek.histoireswiki

import android.app.Application
import android.content.Context
import androidx.room.Room
import coil3.ImageLoader
import coil3.PlatformContext
import coil3.SingletonImageLoader
import coil3.disk.DiskCache
import coil3.network.okhttp.OkHttpNetworkFetcherFactory
import coil3.request.CachePolicy
import coil3.request.ImageRequest
import coil3.request.SuccessResult
import io.github.pakzek.histoireswiki.data.BaseHistoires
import io.github.pakzek.histoireswiki.data.Depot
import io.github.pakzek.histoireswiki.data.Distant
import okhttp3.OkHttpClient
import okio.Path.Companion.toOkioPath
import java.util.concurrent.TimeUnit

class HistoiresApp : Application(), SingletonImageLoader.Factory {

    /**
     * Wikimedia exige un User-Agent qui identifie l'application et donne un contact
     * (https://meta.wikimedia.org/wiki/User-Agent_policy) : on donne l'adresse du dépôt.
     */
    private val client: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .addInterceptor { chaine ->
                chaine.proceed(
                    chaine.request().newBuilder()
                        .header("User-Agent", "histoires-wiki-android/${BuildConfig.VERSION_NAME} (https://github.com/PakZek/histoires-wiki)")
                        .build(),
                )
            }
            .build()
    }

    val depot: Depot by lazy {
        Depot(
            base = Room.databaseBuilder(this, BaseHistoires::class.java, "histoires.db").build(),
            distant = Distant(client, BuildConfig.CONTENT_BASE_URL),
            prefs = getSharedPreferences("sync", Context.MODE_PRIVATE),
            prechargerImage = { url ->
                val requete = ImageRequest.Builder(this).data(url)
                    .memoryCachePolicy(CachePolicy.DISABLED)
                    .build()
                SingletonImageLoader.get(this).execute(requete) is SuccessResult
            },
        )
    }

    override fun newImageLoader(context: PlatformContext): ImageLoader =
        ImageLoader.Builder(context)
            .components { add(OkHttpNetworkFetcherFactory(callFactory = { client })) }
            .diskCache {
                // Assez grand pour garder les images des histoires téléchargées hors ligne.
                DiskCache.Builder()
                    .directory(context.cacheDir.resolve("images").toOkioPath())
                    .maxSizeBytes(512L * 1024 * 1024)
                    .build()
            }
            .build()
}
