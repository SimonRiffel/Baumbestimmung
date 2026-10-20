package simons.baumbestimmung.project

class DBController {

    val database = getDatabase()
    val dao = database.getDao()


    suspend fun getAllTreeCharacteristics(): List<TreeChars>  {
        val allTrees: List<TreeChars> = dao.getAllTreeCharacteristic()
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

    suspend fun getTreeCharsByCharacteristic(characteristicId: Int, hasCharacteristic: Boolean): List<TreeChars> {
        val treeChars: List<TreeChars> = dao.getTreeCharsByCharacteristic(characteristicId, hasCharacteristic)
        return treeChars
    }

    suspend fun getTreesById(treeId: Int): List<Tree> {
        val trees: List<Tree> = dao.getTreesById(treeId)
        return trees
    }

    suspend fun getQuestionNumber (): Int {
        val questionNumber: Int = dao.getTotalQuestionNumber()
        return questionNumber
    }

}

