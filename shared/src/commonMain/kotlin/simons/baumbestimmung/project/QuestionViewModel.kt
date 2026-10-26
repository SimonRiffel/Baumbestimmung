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

    /**
     * Initialisierung
     */
    init {
        _uiState.value = _uiState.value.copy(
            dbTest = false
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
        _uiState.value = _uiState.value.copy(
            askedQuestions = logicController.askedQuestionList
        )
    }

    /**
     * Methode um die Antwort auf die Frage zu verarbeiten
     */
    fun handleAnswer(userAnswer: Boolean) {
        println("Klick: Answer: $userAnswer")
        println("UIKlick:AskedQuestions: ${uiState.value.askedQuestions.size}")
        println("UIKlick: MaxQuestions: ${logicController.maxQuestions}")
        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                dbTest = false,
                possibleTreeList = logicController.eliminateTreesByAnswer(userAnswer),
                nextQuestion = logicController.currentQuestion!!.question,
                questionImage = logicController.currentQuestion!!.pictureURL!!,
                backPossible = true
            )
            setAskedQuestions()
            if (uiState.value.possibleTreeList.size == 1) {
                _uiState.value = _uiState.value.copy(
                    treeFound = true
                )
            } else if (uiState.value.askedQuestions.size == logicController.maxQuestions+1) {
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
        println("UISkip:AskedQuestions: ${uiState.value.askedQuestions.size}")
        println("UISkip: MaxQuestions: ${logicController.maxQuestions}")
        viewModelScope.launch {
            logicController.onSkip()
            if (uiState.value.askedQuestions.size == logicController.maxQuestions) {
                _uiState.value = _uiState.value.copy(
                    allQuestionsAsked = true,
                )
            } else {
                _uiState.value = _uiState.value.copy(
                    nextQuestion = logicController.currentQuestion!!.question,
                    questionImage = logicController.currentQuestion!!.pictureURL!!,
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
            _uiState.value = _uiState.value.copy(
                treeFound = false,
                allQuestionsAsked = false,
                backPossible = false,
                possibleTreeList = logicController.treeListForUI,
                nextQuestion = logicController.currentQuestion!!.question,
                questionImage = logicController.currentQuestion!!.pictureURL!!,
                askedQuestions = emptyList<Characteristic>()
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
                nextQuestion = logicController.currentQuestion!!.question,
                questionImage = logicController.currentQuestion!!.pictureURL!!,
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

    fun onShowPossibleAnswers(){
        _uiState.value = _uiState.value.copy(
            showPossibleAnswers = !uiState.value.showPossibleAnswers
        )
    }


    /**
     * Methode zum testen der DB
     */
    fun databaseCheck(
        characteristicId: Int, hasCharacteristic: Boolean
    ) {
        _uiState.value = _uiState.value.copy(
            dbTest = !uiState.value.dbTest
        )
        println("DBTEST: ${uiState.value.dbTest}")

        viewModelScope.launch {
            val database = getDatabase()
            val dao = database.getDao()

            val result: List<TreeChars> =
                dao.getTreesWithIdAndCharacteristic(characteristicId, hasCharacteristic)
            val treeList = result.toMutableList()
            _uiState.value = _uiState.value.copy(
                treeListDBTest = treeList
            )
        }
    }
}