package simons.baumbestimmung.project

import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

class DBController {

    val database = getDatabase()
    val dao = database.getDao()


    suspend fun getallTrees(): List<TreeCharacteristicEntity>  {
        val allTrees: List<TreeCharacteristicEntity> = dao.getAlltreeCharacteristic()
        return allTrees
    }

    suspend fun getCharacteristicById(characteristicId: Int): CharacteristicEntity {
        val characteristic: CharacteristicEntity = dao.getQuestionById(characteristicId)
        return characteristic
    }

}

