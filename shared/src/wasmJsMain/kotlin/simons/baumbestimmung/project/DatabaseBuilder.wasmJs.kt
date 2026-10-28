package simons.baumbestimmung.project

import androidx.room3.Room
import androidx.room3.RoomDatabaseConstructor
import androidx.sqlite.driver.web.WebWorkerSQLiteDriver
import kotlinx.browser.window
import kotlinx.coroutines.Dispatchers
import org.w3c.dom.Worker

actual fun getDatabase(): TreeDatabase {

    return Room.databaseBuilder<TreeDatabase>(name = "treeDatabase.db")
        .setDriver(WebWorkerSQLiteDriver(createWorker()))
        .setQueryCoroutineContext(Dispatchers.Default)
        .fallbackToDestructiveMigration(true)
        .build()
}


@OptIn(ExperimentalWasmJsInterop::class)
@JsFun("() => new Worker(new URL('sqlite-wasm-worker/worker.js', import.meta.url), {type: 'module'})")
private external fun createWorker(): Worker

