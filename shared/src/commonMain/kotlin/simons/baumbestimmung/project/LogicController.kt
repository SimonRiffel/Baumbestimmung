package simons.baumbestimmung.project

import kotlinx.coroutines.coroutineScope
import kotlin.math.absoluteValue

class LogicController {

    val dbController = DBController()
    var askedQuestionList = mutableListOf<Characteristic>()
    var possibleTreeCharList = mutableListOf<TreeChars>()
    var treeListForUI = mutableListOf<Tree> ()
    var actualQuestion : Characteristic? = null

    var maxQuestions: Int = 0



    suspend fun onRestart () {
        askedQuestionList.clear()
        possibleTreeCharList.clear()
        treeListForUI.clear()
        actualQuestion = null
        maxQuestions = getQuestionCount()

        loadAllTreeCharacters()
        findNextQuestion()
    }


    /**
     * Funktion um alle TreeChars zu laden für "Start"
     */
    suspend fun loadAllTreeCharacters (): List<Tree>  {
        val allTreeChars = dbController.getAllTreeCharacteristics()
        val allTree = dbController.getAllTrees()
        possibleTreeCharList = allTreeChars.toMutableList()
        treeListForUI = allTree.toMutableList()
        return allTree
    }


    /**
     * Funktion um die nächste frage zu finden
     */
    suspend fun findNextQuestion (): Characteristic {
        val previousQuestionIds =  mutableListOf<Int>()
        var questionScoreList = mutableMapOf<Int, Int>()

        //Ids aus Asked Questions holen
        for(askedQuestion in askedQuestionList) {
            previousQuestionIds.add(askedQuestion.characteristicId)
        }

        // DAS MUSS ICH GROUPIEREN! NACH EIGENSCHAFTEN UND DAN NDIE GROUPOERTEN EIGENSCHAFTEN DURCHGEHEN!
        val groupedCharcteristitcs = possibleTreeCharList.groupBy { it.characteristicId }

        //Wenn Frage schonmal gefragt: schleifendurchgang überspringen
        for((characteristicId, entries) in groupedCharcteristitcs) {
            if (characteristicId in previousQuestionIds) {
                continue
            }
            var score = setScore(entries)
            //println("Score $characteristicId: $score")
            //println(treeListForUI.size)
            //wenn Score so groß wie die möglichen Bäume sind alle gleich => muss nicht gefragt werden
            if (score == treeListForUI.size) {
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


    fun setScore (CharToScore: List<TreeChars>) : Int {
        var score = 0
        for (entry in CharToScore) {
            if (entry.hasCharacteristic == true) {
                score++
            } else if (entry.hasCharacteristic == false) {
                score--
            }
        }
        return score.absoluteValue
    }


    suspend fun eliminateTreesByAnswer(userAnswer: Boolean): List<Tree> {

        val questionId = actualQuestion!!.characteristicId
        val treesWithChosenChar = dbController.getTreeCharsByCharacteristic(questionId, userAnswer)

        val validTreeIds = treesWithChosenChar.map { it.treeId }.toSet()

        possibleTreeCharList =
            possibleTreeCharList.filter { it.treeId in validTreeIds }.toMutableList()
        treeListForUI = treeListForUI.filter { it.treeId in validTreeIds }.toMutableList()

        if (treeListForUI.size != 1 && askedQuestionList.size != maxQuestions) {
            findNextQuestion()
        }
        return treeListForUI
    }

    suspend fun getQuestionCount (): Int {
        maxQuestions = dbController.getQuestionNumber()
        return maxQuestions
    }

}