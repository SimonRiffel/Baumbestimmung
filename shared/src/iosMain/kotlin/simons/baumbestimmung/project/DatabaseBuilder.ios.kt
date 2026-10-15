package simons.baumbestimmung.project

import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import platform.Foundation.NSHomeDirectory

actual fun getDatabase(): TreeDatabase {
    val dbFile = NSHomeDirectory() + "/treeDatabase.db"
    return Room.databaseBuilder<TreeDatabase>(
        name = dbFile,
    )
        .setDriver(BundledSQLiteDriver())
        .build()
}
