package simons.baumbestimmung.project

import platform.posix.exit

/**
 * TODO: IOS erlaubt beenden eigentlich nicht - bei Release für IOS anpassen!
 */
actual fun exitApplication() {
    exit(0)
}