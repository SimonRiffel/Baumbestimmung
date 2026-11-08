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
 * Expected RoomDatabaseBuilder
 */
expect object DatabaseBuilder : RoomDatabaseConstructor<TreeDatabase> {
    override fun initialize(): TreeDatabase
}


/**
 * expect funktion zu getten der Datenbank für den Konstruktor
 */
expect fun getDatabase(): TreeDatabase


/**
 * Roomaufruf
 * fun: getDao: Room holt den DBDao
 */
@ConstructedBy(DatabaseBuilder::class)
abstract class TreeDatabase : RoomDatabase() {
    abstract fun getDao(): DatabaseDao
}



