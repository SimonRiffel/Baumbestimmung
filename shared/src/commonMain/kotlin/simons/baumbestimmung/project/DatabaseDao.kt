package simons.baumbestimmung.project

import androidx.room3.Dao
import androidx.room3.Query

/**
 * Datenabfrageklasse via Dao
 */
@Dao
interface DatabaseDao {
    @Query("SELECT * FROM treeCharacteristic WHERE characteristicId = :characteristicId AND hasCharacteristic = :hasCharacteristic")
    suspend fun getTreesWithIdAndCharacteristic(characteristicId: Int, hasCharacteristic: Boolean): List<TreeCharacteristicEntity>

    @Query("SELECT treeId FROM treeCharacteristic WHERE characteristicId = :characteristicId AND hasCharacteristic = :hasCharacteristic")
    suspend fun getTreeIdsWithIdAndCharacteristic(characteristicId: Int, hasCharacteristic: Boolean): List<Int>

    @Query("SELECT c.question FROM characteristic c WHERE c.characteristicId = :characteristicId")
    suspend fun getQuestionById(characteristicId: Int): String

    @Query("SELECT t.name, t.latinName FROM tree t WHERE t.treeId = :treeId")
    suspend fun getTreeNameAndLatinNameById(treeId: Int): Pair<String, String?>

}


