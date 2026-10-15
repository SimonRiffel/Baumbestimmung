package simons.baumbestimmung.project

actual fun getDatabase(): TreeDatabase {
    error("Database is not supported on JS")
}
