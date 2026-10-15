package simons.baumbestimmung.project

import androidx.room3.RoomDatabaseConstructor

actual fun getDatabase(): TreeDatabase {
    error("Database is not supported on WasmJS")
}

actual object DatabaseBuilder : RoomDatabaseConstructor<TreeDatabase> {
    actual override fun initialize(): TreeDatabase {
        error("Database is not supported on WasmJS")
    }
}
