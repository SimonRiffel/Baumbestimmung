package simons.baumbestimmung.project

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers

lateinit var appContext: Context

/**
 * Funkion um erhalten der der DB und "aufbauen"  in Andriod
 * getDatabase: Methode um die DB zu erhalten
 */
actual fun getDatabase(): TreeDatabase {


    val dbFile = appContext.getDatabasePath("treeDatabase.db")

    val builder = Room.databaseBuilder<TreeDatabase>(
        context = appContext,
        name = dbFile.absolutePath
    )

    try { builder.createFromAsset("treeDatabase.db")

    } catch (e: Exception) {
        println("FEHLER bei createFromAsset:")
        e.printStackTrace()
    }

    builder.setQueryCoroutineContext(Dispatchers.IO)
    builder.setDriver(BundledSQLiteDriver())

    val database = builder.build()

    return database
}