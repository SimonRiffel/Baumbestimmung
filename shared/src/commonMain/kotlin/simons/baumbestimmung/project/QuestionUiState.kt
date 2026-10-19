package simons.baumbestimmung.project

data class QuestionUiState (


    val possibleTreeCharacteristic: List<TreeCharacteristicEntity> = emptyList(),
    val treeListDBTest: List<TreeCharacteristicEntity> = emptyList(),
    val dbTest: Boolean? = null,
  //val characteristic: CharacteristicEntity?,
  //val characteristicId: Int?,
    val nextQuestion: String? = null,
    val askedQuestions: List<CharacteristicEntity> = emptyList(),
  //val possibleTreeList: List<TreeEntity>?,
  //val treeCharacteristic: TreeCharacteristicEntity?,
    val answer : Boolean? = null,
    )

