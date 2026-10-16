package simons.baumbestimmung.project

import kotlin.math.absoluteValue

class LogicController {

    val dbController = DBController()
    var askedQuestionList = mutableListOf<CharacteristicEntity>()

    /**
     * Funktion um alle TreeChars zu laden für "Start"
     */
    suspend fun loadAllTreeCharacters (): List<TreeCharacteristicEntity>  {
        dbController.getallTrees()
        return dbController.getallTrees()
    }

    /**
     * Funktion um die nächste frage zu finden
     */
    suspend fun findNextQuestion (possibleTreeList: List<TreeCharacteristicEntity>): CharacteristicEntity {
        val previousQuestionIds =  mutableListOf<Int>()
        var questionScoreList = mutableMapOf<Int, Int>()
        //Ids aus Asked Questions holen
        for(askedQuestion in askedQuestionList) {
            previousQuestionIds.add(askedQuestion.characteristicId)
        }
        // DAS MUSS ICH GROUPIEREN! NACH EIGENSCHAFTEN UND DAN NDIE GROUPOERTEN EIGENSCHAFTEN DURCHGEHEN!
        val groupedCharcteristitcs = possibleTreeList.groupBy { it.characteristicId }

        for((characteristicId, entries) in groupedCharcteristitcs) {
            //Wenn Frage schonmal gefragt: schleife überspringen
            if (characteristicId in previousQuestionIds) {
                continue
            }
            //sonst score Berechnen
            var score = 0
            for (entry in entries) {
                if (entry.hasCharacteristic === true) {
                    score++
                } else if (entry.hasCharacteristic === false) {
                    score--
                }
            }
            println("${characteristicId}: ${score}")
            //wenn Score so groß wie die möglichen Bäume sind alle gleich => muss nicht gefragt werden
            if (score.absoluteValue === possibleTreeList.size) {
                val allTheSame =
                    dbController.getCharacteristicById(characteristicId)
                askedQuestionList.add(allTheSame)
                continue
            }
                //betrag von Score bilden und speichern
                questionScoreList[characteristicId] = score.absoluteValue
        }
        //liefert besten Score
        val bestScore = questionScoreList.minByOrNull { it.value }
        val nextId = bestScore!!.key
        val nextQuestion = dbController.getCharacteristicById(nextId)
        askedQuestionList.add(nextQuestion)
        return nextQuestion
    }
}