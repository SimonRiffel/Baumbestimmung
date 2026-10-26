package simons.baumbestimmung.project

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers
import java.io.File

lateinit var appContext: Context

/**
 * Funkion um erhalten der der DB und "aufbauen"  in Andriod
 * getDatabase: Methode um die DB zu erhalten
 */
actual fun getDatabase(): TreeDatabase {


    val dbFile = appContext.getDatabasePath("treeDatabase.db")

    //weil immer kaputt wenn DBfile getauscht - daten aus temp löschen!
    if (dbFile.exists()) {
        dbFile.delete()
        File(dbFile.parent, "treeDatabase.db-journal").delete()
        File(dbFile.parent, "treeDatabase.db-shm").delete()
        File(dbFile.parent, "treeDatabase.db-wal").delete()
    }


    val builder = Room.databaseBuilder<TreeDatabase>(
        context = appContext,
        name = dbFile.absolutePath
    )

    builder.createFromAsset("treeDatabase.db")
    builder.fallbackToDestructiveMigration()
    builder.setQueryCoroutineContext(Dispatchers.IO)
    builder.setDriver(BundledSQLiteDriver())

    val database = builder.build()

    return database
}