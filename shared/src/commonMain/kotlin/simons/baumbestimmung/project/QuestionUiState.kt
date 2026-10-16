package simons.baumbestimmung.project

data class QuestionUiState (


    val possibleTreeCharacteristic: List<TreeCharacteristicEntity> = emptyList(),
    val treeListDBTest: List<TreeCharacteristicEntity> = emptyList(),
  //val characteristic: CharacteristicEntity?,
  //val characteristicId: Int?,
    val nextQuestion: String? = null,
  //val possibleTreeList: List<TreeEntity>?,
  //val treeCharacteristic: TreeCharacteristicEntity?,
    val answer : Boolean? = null,
    )

