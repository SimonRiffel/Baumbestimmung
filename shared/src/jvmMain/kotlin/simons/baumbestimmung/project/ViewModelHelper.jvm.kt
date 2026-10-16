package simons.baumbestimmung.project

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel

/**
 * unterstützt kein Viewmodel, deshalb wird das Viewmodel als Remember geladen.
 * in ANdriod geht das nicht wegen Bildschirm drehen
 */

@Composable
actual inline fun <reified VM : ViewModel> createViewModel(): VM {
    val constructor = remember { VM::class.java.getDeclaredConstructor() }
    return remember(key1 = constructor) {
        constructor.isAccessible = true
        constructor.newInstance() as VM
    }
}
