package simons.baumbestimmung.project

import androidx.lifecycle.ViewModel

class LogicController : ViewModel() {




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
