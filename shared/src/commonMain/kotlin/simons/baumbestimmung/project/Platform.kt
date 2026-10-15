package simons.baumbestimmung.project

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform