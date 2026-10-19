package simons.baumbestimmung.project

data class QuestionUiState (


    val possibleTreeList: List<Tree> = emptyList(),
    val treeListDBTest: List<TreeCharacteristic> = emptyList(),
    val dbTest: Boolean? = null,
  //val characteristic: CharacteristicEntity?,
  //val characteristicId: Int?,
    val nextQuestion: String? = null,
    val askedQuestions: List<Characteristic> = emptyList(),
  //val possibleTreeList: List<TreeEntity>?,
  //val treeCharacteristic: TreeCharacteristicEntity?,
    val answer : Boolean? = null,
    )

