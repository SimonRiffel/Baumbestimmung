package simons.baumbestimmung.project

class DBController {

    val database = getDatabase()
    val dao = database.getDao()


    suspend fun getAllTreeCharacteristics(): List<TreeCharacteristic>  {
        val allTrees: List<TreeCharacteristic> = dao.getAllTreeCharacteristic()
        return allTrees
    }

    suspend fun getCharacteristicById(characteristicId: Int): Characteristic {
        val characteristic: Characteristic = dao.getQuestionById(characteristicId)
        return characteristic
    }

    suspend fun getAllTrees(): List<Tree> {
        val allTrees: List<Tree> = dao.getAllTrees()
        return allTrees
    }
}

