package simons.baumbestimmung.project

import androidx.room3.ConstructedBy
import androidx.room3.Database
import androidx.room3.RoomDatabase
import androidx.room3.RoomDatabaseConstructor

/**
 * Konstruktor für datenbank.
 * fun: getDao: holt den DBDao
 */
@Database(
    entities = [
        Tree::class,
        Characteristic::class,
        TreeChars::class,
    ],
    version = 1,
)


/**
 * Room-Datenbank - Room generiert TreeDatabase_Impl automatisch
 * fun: getDao: Room holt den DBDao
 */
@ConstructedBy(DatabaseBuilder::class)
abstract class TreeDatabase : RoomDatabase() {
    abstract fun getDao(): DatabaseDao
}

/**
 * Expect DatenbankKonstruktor
 */
expect object DatabaseBuilder : RoomDatabaseConstructor<TreeDatabase> {
    override fun initialize(): TreeDatabase
}


/**
 * expect funktion, erstellt und liefert Datenbank-Instanz
 */
expect fun getDatabase(): TreeDatabase