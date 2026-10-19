package simons.baumbestimmung.project

import kotlin.math.absoluteValue

class LogicController {

    val dbController = DBController()

    var askedQuestionList = mutableListOf<CharacteristicEntity>()
    var possibleTreesList : List<TreeCharacteristicEntity> = emptyList()
    var actualQuestion : CharacteristicEntity? = null

    /**
     * Funktion um alle TreeChars zu laden für "Start"
     */
    suspend fun loadAllTreeCharacters (): List<TreeCharacteristicEntity>  {
        val allTreeChars = dbController.getallTrees()
        possibleTreesList = allTreeChars
        return allTreeChars

    }

    /**
     * Funktion um die nächste frage zu finden
     */
    suspend fun findNextQuestion (): CharacteristicEntity {
        val previousQuestionIds =  mutableListOf<Int>()
        var questionScoreList = mutableMapOf<Int, Int>()

        //Ids aus Asked Questions holen
        for(askedQuestion in askedQuestionList) {
            previousQuestionIds.add(askedQuestion.characteristicId)
        }

        // DAS MUSS ICH GROUPIEREN! NACH EIGENSCHAFTEN UND DAN NDIE GROUPOERTEN EIGENSCHAFTEN DURCHGEHEN!
        val groupedCharcteristitcs = possibleTreesList.groupBy { it.characteristicId }

        //Wenn Frage schonmal gefragt: schleifendurchgang überspringen
        for((characteristicId, entries) in groupedCharcteristitcs) {
            if (characteristicId in previousQuestionIds) {
                continue
            }

            var score = setScore(entries)

            println("ScoreCharID(${characteristicId}): ${score}")

            //wenn Score so groß wie die möglichen Bäume sind alle gleich => muss nicht gefragt werden
            if (score.absoluteValue === possibleTreesList.size) {
                val allTheSame =
                    dbController.getCharacteristicById(characteristicId)
                askedQuestionList.add(allTheSame)
                continue
            }

            questionScoreList[characteristicId] = score
        }

        val bestScore = questionScoreList.minByOrNull { it.value }
        val nextId = bestScore!!.key
        val nextQuestion = dbController.getCharacteristicById(nextId)
        askedQuestionList.add(nextQuestion)
        actualQuestion = nextQuestion
        return nextQuestion
    }

    fun setScore (CharToScore: List<TreeCharacteristicEntity>) : Int {
        var score = 0
        for (entry in CharToScore) {
            if (entry.hasCharacteristic === true) {
                score++
            } else if (entry.hasCharacteristic === false) {
                score--
            }
        }
        return score.absoluteValue
    }



}