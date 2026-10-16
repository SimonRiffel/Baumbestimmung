package simons.baumbestimmung.project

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

