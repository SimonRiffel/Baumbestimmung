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

class QuestionViewModel (
    val logicController : LogicController = LogicController()
) : ViewModel() {


    private val possibleTreeCharacteristicsWritable = MutableStateFlow<List<TreeCharacteristicEntity>>(emptyList())
    val possibleTreeCharacteristicsReadOnly = possibleTreeCharacteristicsWritable.asStateFlow()
    private val questionWritable : MutableStateFlow<CharacteristicEntity?> = MutableStateFlow(null)
    val questionReadOnly = questionWritable.asStateFlow()



    init {
        /**
         * Setzt die Werte auf "Alle mögliche werte", sodass direkt alle Bäume verfügbar sind.
         */
        viewModelScope.launch {
            val treeCharacteristicList = logicController.loadAllTreeCharacters()
            possibleTreeCharacteristicsWritable.value = treeCharacteristicList

            val nextQuestion = logicController.findNextQuestion(treeCharacteristicList)
            questionWritable.value = nextQuestion
            val question = nextQuestion.question

            println(question)
        }
    }









    suspend fun databaseCheck (
        characteristicId: Int, hasCharacteristic: Boolean)
            : MutableList<TreeCharacteristicEntity>
    {
        val database = getDatabase()
        val dao = database.getDao()

        val result: List<TreeCharacteristicEntity> =
            dao.getTreesWithIdAndCharacteristic(characteristicId, hasCharacteristic)
        var treeList = result.toMutableList()

        return treeList
    }

    suspend fun searchNextQuestion () {}

    suspend fun showNextQuestion () {}

    suspend fun eliminateTrees() {}
}