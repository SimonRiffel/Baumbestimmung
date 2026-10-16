package simons.baumbestimmung.project

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.collections.emptyList
import androidx.compose.runtime.*
import kotlinx.coroutines.flow.StateFlow

class QuestionViewModel (
    val logicController : LogicController = LogicController()
) : ViewModel() {


    private val _uiState = MutableStateFlow(QuestionUiState())
    val uiState: StateFlow<QuestionUiState> = _uiState.asStateFlow()


    init {
        /**
         * Setzt die Werte auf "Alle mögliche werte", sodass direkt alle Bäume verfügbar sind.
         */
        viewModelScope.launch {
            val _posibleTreeCharacteristicList = logicController.loadAllTreeCharacters()
            val _nextQuestion = logicController.findNextQuestion(_posibleTreeCharacteristicList)

            _uiState.value = _uiState.value.copy(
                possibleTreeCharacteristic = _posibleTreeCharacteristicList,
                nextQuestion = _nextQuestion.question
            )
            println(_nextQuestion.question)
        }
    }

    fun databaseCheck(
        characteristicId: Int, hasCharacteristic: Boolean
    ) {
        viewModelScope.launch {
            val database = getDatabase()
            val dao = database.getDao()

            val result: List<TreeCharacteristicEntity> =
                dao.getTreesWithIdAndCharacteristic(characteristicId, hasCharacteristic)
            var treeList = result.toMutableList()
            _uiState.value = _uiState.value.copy(
                treeListDBTest = treeList
            )
        }
    }

    fun setAnswer(answer: Boolean) {
        _uiState.value = _uiState.value.copy(
            answer = answer
        )
    }


    suspend fun searchNextQuestion() {}

    suspend fun showNextQuestion() {}

    suspend fun eliminateTrees() {}
}