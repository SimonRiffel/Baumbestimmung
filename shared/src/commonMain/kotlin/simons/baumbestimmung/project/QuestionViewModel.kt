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


    /**
     * Initialisierung
     */
    init {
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
     * Methode um die gefragten Fragen in UI-State zu Speichern (Kommt noch)
     */
    fun setAskedQuestions() {
        _askedQuestions = logicController.askedQuestionList
        _uiState.value = _uiState.value.copy(
            askedQuestions = _askedQuestions
        )
        println("Asked Questions: ${uiState.value.askedQuestions.size}")
        println("Asked Questions: ${logicController.askedQuestionList.size}")
    }

    /**
     * Methode um die Antwort auf die Frage zu verarbeiten
     */
    fun handleAnswer(userAnswer: Boolean) {
        println("Klick: Answer: $userAnswer")
        viewModelScope.launch {
            _possibleTreeList= logicController.eliminateTreesByAnswer(userAnswer)
            _nextQuestion = logicController.actualQuestion

            _uiState.value = _uiState.value.copy(
                dbTest = false,
                possibleTreeList = _possibleTreeList,
                nextQuestion = _nextQuestion!!.question,
                backPossible = true
            )
            setAskedQuestions()
            if (_possibleTreeList.size == 1) {
                _uiState.value = _uiState.value.copy(
                    treeFound = true
                )
            } else if (logicController.askedQuestionList.size == logicController.maxQuestions) {
                _uiState.value = _uiState.value.copy(
                    allQuestionsAsked = true
                )
            }
        }
    }

    /**
     * Verarbeitet "überspringen"
     */
    fun handleSkip() {
        println("Klick: Skip")
        viewModelScope.launch {
            logicController.onSkip()
            if (uiState.value.askedQuestions.size == logicController.maxQuestions) {
                _uiState.value = _uiState.value.copy(
                    allQuestionsAsked = true,
                )
            } else {
                _uiState.value = _uiState.value.copy(
                    nextQuestion = logicController.actualQuestion!!.question,
                    backPossible = true
                )
                setAskedQuestions()
            }
        }
    }

    /**
     * Verarbeiten von Restart oder Start
     */
    fun onClickRestart() {
        viewModelScope.launch {
            logicController.onRestart()
            _askedQuestions = emptyList<Characteristic>()
            _possibleTreeList = logicController.treeListForUI
            _nextQuestion = logicController.actualQuestion

            _uiState.value = _uiState.value.copy(
                treeFound = false,
                allQuestionsAsked = false,
                backPossible = false,
                possibleTreeList = _possibleTreeList,
                nextQuestion = _nextQuestion!!.question,
                askedQuestions = _askedQuestions
            )
        }
    }

    /**
     * verarbeitet zurück
     */
    fun onBack() {
        println("Klick: Back")
        viewModelScope.launch {
            logicController.onBack()
            _uiState.value = _uiState.value.copy(
                possibleTreeList = logicController.treeListForUI,
                askedQuestions = logicController.askedQuestionList,
                nextQuestion = logicController.actualQuestion!!.question,
                allQuestionsAsked = false,
                treeFound = false
            )
            setAskedQuestions()
            if (uiState.value.askedQuestions.size == 0) {
                _uiState.value = _uiState.value.copy(
                    backPossible = false
                )
            }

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