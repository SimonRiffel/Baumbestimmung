package simons.baumbestimmung.project

import androidx.room3.Room
import androidx.room3.RoomDatabaseConstructor
import androidx.sqlite.driver.web.WebWorkerSQLiteDriver
import kotlinx.coroutines.Dispatchers
import org.w3c.dom.Worker

actual fun getDatabase(): TreeDatabase {
    return Room.databaseBuilder<TreeDatabase>(name = "treeDatabase.db")
        .setDriver(WebWorkerSQLiteDriver(worker = Worker("sqlite-worker.js")))
        .setQueryCoroutineContext(Dispatchers.Default)
        .build()

}
