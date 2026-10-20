package simons.baumbestimmung.project

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.StateFlow

class QuestionViewModel (
    val logicController : LogicController = LogicController()
) : ViewModel() {


    private val _uiState = MutableStateFlow(QuestionUiState())
    val uiState: StateFlow<QuestionUiState> = _uiState.asStateFlow()
    var _dbTest = false
    var _possibleTreeList: List<Tree> = emptyList()
    var _askedQuestions: List<Characteristic> = emptyList()

    var _nextQuestion : Characteristic? = null





    init {
        /**
         * Setzt die Werte auf "Alle mögliche werte", sodass direkt alle Bäume verfügbar sind.
         */
        _dbTest = false
        _uiState.value = _uiState.value.copy(
            dbTest = _dbTest
        )

        viewModelScope.launch {

            onClickRestart()
            setAskedQuestions()

        }
    }


    /**
     * Methode um ANtwort in UI-State zu setzen
     */
    fun setAnswer(answer: Boolean) {
        _uiState.value = _uiState.value.copy(
            answer = answer
        )
        println("Gewählte Antwort im UIState:  ${uiState.value.answer}")
        _dbTest = false
        _uiState.value = _uiState.value.copy(
            dbTest = _dbTest
        )
        println("DBTEST: ${uiState.value.dbTest}")
    }

    /**
     * Methode um die Gefragte Fragen in UI-State zu setzen
     */
    fun setAskedQuestions() {
        _uiState.value = _uiState.value.copy(
            askedQuestions = logicController.askedQuestionList
        )
        println("Asked Questions: ${uiState.value.askedQuestions.size}")
    }

    fun handleAnswer(userAnswer: Boolean) {

        viewModelScope.launch {
            val _posibleTreeList= logicController.eliminateTreesByAnswer(userAnswer)
            val _nextQuestion = logicController.actualQuestion

            _uiState.value = _uiState.value.copy(
                possibleTreeList = _posibleTreeList,
                nextQuestion = _nextQuestion!!.question
            )
            if (_posibleTreeList.size == 1) {
                _uiState.value = _uiState.value.copy(
                    treeFound = true
                )
            }
            setAskedQuestions()
        }
    }

    fun handleSkip() {
        viewModelScope.launch {
            logicController.findNextQuestion()
            _uiState.value = _uiState.value.copy(
                nextQuestion = logicController.actualQuestion!!.question
            )
        }
    }

    fun onClickRestart() {
        viewModelScope.launch {

            logicController.onRestart()

            _askedQuestions = emptyList<Characteristic>()
            _possibleTreeList = logicController.treeListForUI
            _nextQuestion = logicController.actualQuestion

            _uiState.value = _uiState.value.copy(
                treeFound = false,
                possibleTreeList = _possibleTreeList,
                nextQuestion = _nextQuestion!!.question,
                askedQuestions = _askedQuestions
                )
            setAskedQuestions()
        }
    }



    /**
     * Methode zum testen der DB
     */
    fun databaseCheck(
        characteristicId: Int, hasCharacteristic: Boolean
    ) {
        _dbTest = true
        _uiState.value = _uiState.value.copy(
            dbTest = _dbTest
        )
        println("DBTEST: ${uiState.value.dbTest}")

        viewModelScope.launch {
            val database = getDatabase()
            val dao = database.getDao()

            val result: List<TreeChars> =
                dao.getTreesWithIdAndCharacteristic(characteristicId, hasCharacteristic)
            var treeList = result.toMutableList()
            _uiState.value = _uiState.value.copy(
                treeListDBTest = treeList
            )
        }
    }
}