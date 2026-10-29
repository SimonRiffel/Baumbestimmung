import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

dependencies {
    implementation(project(":shared"))

    implementation(compose.desktop.currentOs)
    implementation(libs.kotlinx.coroutinesSwing)

    implementation(libs.compose.uiToolingPreview)
}

compose.desktop {
    application {
        mainClass = "simons.baumbestimmung.project.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb, TargetFormat.Exe)
            packageName = "baumbestimmung"
            packageVersion = "0.0.1"

            windows{
                shortcut = true
                menu = true
                iconFile.set(project.file("icon2.ico"))
            }

            linux{
                shortcut = true
                iconFile.set(project.file("icon2.png"))
            }
        }
    }
}