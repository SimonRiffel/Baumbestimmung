package simons.baumbestimmung.project


data class QuestionUiState (
    val possibleTreeList: List<Tree> = emptyList(),
    val treeListDBTest: List<TreeChars> = emptyList(),
    val dbTest: Boolean? = null,
    val nextQuestion: String? = null,
    val askedQuestions: List<Characteristic> = emptyList(),
    val answer : Boolean? = null,
    val treeFound: Boolean = false
    )

