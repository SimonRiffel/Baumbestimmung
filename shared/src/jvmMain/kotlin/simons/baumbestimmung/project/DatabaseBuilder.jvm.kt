package simons.baumbestimmung.project

import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers
import java.io.File

/**
 * Klasse zum holen der DB für Windows, getDatabaseBuilder: methode um den Builder zu erhalten
 */
actual fun getDatabase(): TreeDatabase {
    val dbFile = File(System.getProperty("java.io.tmpdir"), "treeDatabase.db")


    //weil immer kaputt wenn DBfile getauscht - daten aus temp löschen!
    if (dbFile.exists()) {
        dbFile.delete()
        File(dbFile.parent, "treeDatabase.db-journal").delete()
        File(dbFile.parent, "treeDatabase.db-shm").delete()
        File(dbFile.parent, "treeDatabase.db-wal").delete()
    }

    if (!dbFile.exists() || dbFile.length() == 0L) {
        val resourceStream = Thread.currentThread().contextClassLoader?.getResourceAsStream("treeDatabase.db")
            ?: object {}.javaClass.classLoader?.getResourceAsStream("treeDatabase.db")

        resourceStream?.use { input ->
            dbFile.outputStream().use { output ->
                input.copyTo(output)
            }
        }
    }

    return Room.databaseBuilder<TreeDatabase>(
        name = dbFile.absolutePath,
    )
        .setQueryCoroutineContext(Dispatchers.IO)
        .setDriver(BundledSQLiteDriver())
        .fallbackToDestructiveMigration()
        .build()
}
