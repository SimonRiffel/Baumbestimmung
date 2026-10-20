package simons.baumbestimmung.project

import androidx.room3.Dao
import androidx.room3.Query
import kotlinx.coroutines.selects.SelectClause

/**
 * Datenabfrageklasse via Dao
 */
@Dao
interface DatabaseDao {
    @Query("SELECT * FROM treeCharacteristic WHERE characteristicId = :characteristicId AND hasCharacteristic = :hasCharacteristic")
    suspend fun getTreesWithIdAndCharacteristic(
        characteristicId: Int,
        hasCharacteristic: Boolean
    ): List<TreeChars>

    @Query("SELECT * FROM characteristic c WHERE c.characteristicId = :characteristicId")
    suspend fun getQuestionById(characteristicId: Int): Characteristic

    @Query("SELECT * FROM treeCharacteristic")
    suspend fun getAllTreeCharacteristic(): List<TreeChars>

    @Query("SELECT * FROM tree")
    suspend fun getAllTrees(): List<Tree>

    @Query("Select * FROM treeCharacteristic WHERE characteristicId = :characteristicId AND hasCharacteristic = :hasCharacteristic")
    suspend fun getTreeCharsByCharacteristic(
        characteristicId: Int,
        hasCharacteristic: Boolean
    ): List<TreeChars>

    @Query("Select * FROM tree WHERE treeId = :treeId")
    suspend fun getTreesById(treeId: Int): List<Tree>

    @Query("Select COUNT(*) FROM characteristic")
    suspend fun getTotalQuestionNumber(): Int

}

