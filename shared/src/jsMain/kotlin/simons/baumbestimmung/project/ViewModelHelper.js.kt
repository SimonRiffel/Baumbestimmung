package simons.baumbestimmung.project

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
actual inline fun <reified VM : ViewModel> createViewModel(): VM {
    return viewModel {
        val instance = when (VM::class) {
            QuestionViewModel::class -> QuestionViewModel()
            else -> throw IllegalArgumentException("ViewModel ${VM::class} ist nicht in der Web-Factory registriert!")
        }
        instance as VM
    }
}