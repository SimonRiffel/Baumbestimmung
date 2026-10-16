package simons.baumbestimmung.project

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * Actual Function als viewmodel für Andriod,.
 */

@Composable
actual inline fun <reified VM : ViewModel> createViewModel(): VM {
    return viewModel()
}