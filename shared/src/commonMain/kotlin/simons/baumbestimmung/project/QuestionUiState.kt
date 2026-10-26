package simons.baumbestimmung.project

/**
 * UI-State
 */
data class QuestionUiState (
    val possibleTreeList: List<Tree> = emptyList(),
    val treeListDBTest: List<TreeChars> = emptyList(),
    val nextQuestion: String = "Platzhalterfrage",
    val questionImage: String = "Platzhalter für Bild",
    val askedQuestions: List<Characteristic> = emptyList(),
    val treeFound: Boolean = false,
    val allQuestionsAsked: Boolean = false,
    val backPossible: Boolean = false,
    val showPossibleAnswers : Boolean = false,
    )

