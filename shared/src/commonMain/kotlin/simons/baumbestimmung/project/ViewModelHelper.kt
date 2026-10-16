package simons.baumbestimmung.project

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel

/**
 * Expectfunktion fürs laden des Viewmodels, nicht alle Funktionen können Viewmodel, deshalb
 * in Windows als Remember
 */

@Composable
expect inline fun <reified VM : ViewModel> createViewModel(): VM