package simons.baumbestimmung.project

import kotlin.math.absoluteValue

class LogicController {

    val dbController = DBController()
    var askedQuestionList = mutableListOf<CharacteristicEntity>()

    suspend fun loadAllTreeCharacters (): List<TreeCharacteristicEntity>  {
        dbController.getallTrees()
        return dbController.getallTrees()
    }
    //ist noch kaputt, ggf wegen datenklassen
    suspend fun findNextQuestion (possibleTreeList: List<TreeCharacteristicEntity>): CharacteristicEntity {
        val previousQuestionIds =  mutableListOf<Int>()
        var questionScoreList = mutableMapOf<Int, Int>()



        //Ids aus Asked Questions holen
        for(askedQuestion in askedQuestionList) {
            previousQuestionIds.add(askedQuestion.characteristicId)
        }


        // DAS MUSS ICH GROUPIEREN! NACH EIGENSCHAFTEN UND DAN NDIE GROUPOERTEN EIGENSCHAFTEN DURCHGEHEN!

        for(characteristic: TreeCharacteristicEntity in possibleTreeList) {
            //Wenn Frage schonmal gefragt: schleife überspringen
            if (characteristic.characteristicId in previousQuestionIds) {
                continue
            }

            //sonst score Berechnen
            var score = 0
            for (tree in possibleTreeList) {
                if (tree.hasCharacteristic == true) {
                    score++
                } else if (tree.hasCharacteristic == false) {
                    score--
                }
            }

            println("${characteristic.characteristicId}: ${score}")

                //wenn Score so groß wie die möglichen Bäume sind alle gleich => muss nicht gefragt werden
            if (score == possibleTreeList.size) {
                val allTheSame =
                    dbController.getCharacteristicById(characteristic.characteristicId)
                askedQuestionList.add(allTheSame)
                continue
            }
                //betrag von Score bilden und speichern
                questionScoreList[characteristic.characteristicId] = score.absoluteValue

        }

        //liefert besten Score
        val bestScore = questionScoreList.minByOrNull { it.value }
        val nextId = bestScore!!.key
        val nextQuestion = dbController.getCharacteristicById(nextId)
        askedQuestionList.add(nextQuestion)

        return nextQuestion
    }
}