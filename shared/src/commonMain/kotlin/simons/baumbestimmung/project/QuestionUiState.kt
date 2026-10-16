package simons.baumbestimmung.project

sealed class QuestionUiState (
    open val possibleTreeCharacteristicReadOnly: List<TreeCharacteristicEntity>
){


    data class DuringIdentification (
        override val possibleTreeCharacteristicReadOnly: List<TreeCharacteristicEntity>,
  //      val characteristic: CharacteristicEntity?,
  //      val characteristicId: Int?,
        val question: String?,
  //      val possibleTreeList: List<TreeEntity>?,
  //      val treeCharacteristic: TreeCharacteristicEntity?,
  //      val answer : Boolean? = null,
    ) : QuestionUiState(possibleTreeCharacteristicReadOnly)

    data class AfterQuestion (
        override val possibleTreeCharacteristicReadOnly: List<TreeCharacteristicEntity>,
        val treeList: TreeEntity,
    ) : QuestionUiState(possibleTreeCharacteristicReadOnly)

}