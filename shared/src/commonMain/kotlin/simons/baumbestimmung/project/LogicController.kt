package simons.baumbestimmung.project

import kotlin.math.absoluteValue

class LogicController {

    val dbController = DBController()
    var askedQuestionList = mutableListOf<Characteristic>()
    var possibleTreeCharList = mutableListOf<TreeChars>()
    var treeListForUI = mutableListOf<Tree> ()
    var actualQuestion : Characteristic? = null
    var maxQuestions: Int = 0

    var allTreesForUI = mutableListOf<Tree>()

    var historyTreeChars = mutableListOf<HistoryStepTreeChars>()
    var historyTrees = mutableListOf<HistoryStepTree>()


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
        allTreesForUI = allTree.toMutableList()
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

        val (remainingTreeChars, eliminatedTreeChars) = possibleTreeCharList.partition { it.treeId in validTreeIds }
        val (remainingTreesForUI, eliminatedTreesForUi) = treeListForUI.partition { it.treeId in validTreeIds }

        if (eliminatedTreeChars.isNotEmpty()){
            historyTreeChars.add(HistoryStepTreeChars(actualQuestion!!, eliminatedTreeChars, false))
        }

        if (eliminatedTreesForUi.isNotEmpty()) {
            historyTrees.add(HistoryStepTree(actualQuestion!!, eliminatedTreesForUi, false))
        }

        possibleTreeCharList = remainingTreeChars.toMutableList()
        treeListForUI = remainingTreesForUI.toMutableList()

        /*possibleTreeCharList =
            possibleTreeCharList.filter { it.treeId in validTreeIds }.toMutableList()
        treeListForUI = treeListForUI.filter { it.treeId in validTreeIds }.toMutableList()
        */
        askedQuestionList.add(actualQuestion!!)

        if (treeListForUI.size != 1 && askedQuestionList.size != maxQuestions) {
            findNextQuestion()
        }
        return treeListForUI
    }

    suspend fun onBack () {
        val previousStepTreeChars = historyTreeChars.last()
        val previousStepTree = historyTrees.last()
        if (historyTreeChars.isNotEmpty()) {
            val previousQuestion = previousStepTreeChars.question
            val previousTreeChars = previousStepTreeChars.eliminatedTrees
            actualQuestion = previousQuestion
            askedQuestionList.remove(previousQuestion)
            possibleTreeCharList.addAll(previousTreeChars)
            treeListForUI.addAll(previousStepTree.eliminatedTrees)
            historyTreeChars.removeLast()
            historyTrees.removeLast()
        }
    }

    suspend fun onSkip () {
        askedQuestionList.add(actualQuestion!!)
        historyTreeChars.add(HistoryStepTreeChars(actualQuestion!!, emptyList(), true))
        historyTrees.add(HistoryStepTree(actualQuestion!!, emptyList(), true))
        if (askedQuestionList.size != maxQuestions) {
            findNextQuestion()
        }
    }


    suspend fun getQuestionCount (): Int {
        maxQuestions = dbController.getQuestionNumber()
        return maxQuestions
    }

}

data class HistoryStepTreeChars(
    val question: Characteristic,
    val eliminatedTrees: List<TreeChars>,
    val skiped: Boolean
)

data class HistoryStepTree(
    val question: Characteristic,
    val eliminatedTrees: List<Tree>,
    val skiped: Boolean
)