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
        TreeEntity::class,
        CharacteristicEntity::class,
        TreeCharacteristicEntity::class,
    ],
    version = 1,
)


@ConstructedBy(DatabaseBuilder::class)
abstract class TreeDatabase : RoomDatabase() {
    abstract fun getDao(): DatabaseDao
}

expect object DatabaseBuilder : RoomDatabaseConstructor<TreeDatabase> {
    override fun initialize(): TreeDatabase
}


/**
 * expect funktion zu getten der Datenbank
 */
expect fun getDatabase(): TreeDatabase