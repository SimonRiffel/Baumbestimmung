package simons.baumbestimmung.project

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.PrimaryKey
import androidx.room3.Index


/**
 * Datenklasse für Baum
 */
@Entity(
    tableName = "tree",
    indices = [ Index(value = ["name"], unique = true)]
)
data class TreeEntity(
    @PrimaryKey(autoGenerate = true) val treeId: Int = 0,
    val name: String,
    val latinName: String?,
    val description: String?,
)



/**
 * Datenbankklasse für Baumeigenschaften
 */
@Entity(
    tableName = "treeCharacteristic",
    primaryKeys = ["treeId", "characteristicId"],
    foreignKeys = [
        ForeignKey(
            entity = TreeEntity::class,
            parentColumns = ["treeId"],
            childColumns = ["treeId"]
        ),
        ForeignKey(
            entity = CharacteristicEntity::class,
            parentColumns = ["characteristicId"],
            childColumns = ["characteristicId"]
        )
    ]
)
data class TreeCharacteristicEntity(
    val treeId: Int,
    val characteristicId: Int,
    @ColumnInfo(defaultValue = "0") val hasCharacteristic: Boolean,
)


/**
 * Datenbankklasse für Eigenschaften
 */
@Entity(tableName = "characteristic")
data class CharacteristicEntity(
    @PrimaryKey val characteristicId: Int,
    val question: String,
    val pictureURL: String?,
)
