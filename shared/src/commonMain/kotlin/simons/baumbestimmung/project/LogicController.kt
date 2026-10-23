package simons.baumbestimmung.project

import kotlin.math.absoluteValue

class LogicController {

    var askedQuestionList = mutableListOf<Characteristic>()
    var treeListForUI = mutableListOf<Tree> ()
    var currentQuestion : Characteristic? = null
    var maxQuestions: Int = 0
    private val dbController = DBController()
    private var possibleTreeCharList = mutableListOf<TreeChars>()
    private var eliminatedChars = mutableListOf<Characteristic>()
    private var historyTreeChars = mutableListOf<HistoryStepTreeChars>()
    private var historyTrees = mutableListOf<HistoryStepTree>()


    suspend fun onRestart () {
        askedQuestionList.clear()
        possibleTreeCharList.clear()
        treeListForUI.clear()
        historyTreeChars.clear()
        historyTrees.clear()
        eliminatedChars.clear()
        currentQuestion = null
        maxQuestions = getQuestionCount()

        loadAllTreeCharacters()
        findNextQuestion()
    }


    /**
     * Funktion um alle TreeChars zu laden für "Start"
     */
    private suspend fun loadAllTreeCharacters (): List<Tree>  {
        val allTreeChars = dbController.getAllTreeCharacteristics()
        val allTree = dbController.getAllTrees()
        possibleTreeCharList = allTreeChars.toMutableList()
        treeListForUI = allTree.toMutableList()
        return allTree
    }


    /**
     * Funktion um die nächste frage zu finden
     */
    private suspend fun findNextQuestion (): Characteristic {
        val previousQuestionIds =  mutableListOf<Int>()
        val questionScoreList = mutableMapOf<Int, Int>()
        val groupedCharcteristitcs = possibleTreeCharList.groupBy { it.characteristicId }

        for(askedQuestion in askedQuestionList) {
            previousQuestionIds.add(askedQuestion.characteristicId)
        }

        for((characteristicId, entries) in groupedCharcteristitcs) {
            if (characteristicId in previousQuestionIds) {
                continue
            }
            val score = setScore(entries)
            if (score == treeListForUI.size) {
                val allTheSame =
                    dbController.getCharacteristicById(characteristicId)
                eliminatedChars.add(allTheSame)
                askedQuestionList.add(allTheSame)
                continue
            }
            println("Id: $characteristicId, Score: $score")
            questionScoreList[characteristicId] = score
        }
        val bestScore = questionScoreList.minByOrNull { it.value }
        val nextId = bestScore!!.key
        val nextQuestion = dbController.getCharacteristicById(nextId)
        eliminatedChars.add(nextQuestion)
        currentQuestion = nextQuestion
        return nextQuestion
    }


    private fun setScore (charToScore: List<TreeChars>) : Int {
        var score = 0
        for (entry in charToScore) {
            if (entry.hasCharacteristic) {
                score++
            } else if (!entry.hasCharacteristic) {
                score--
            }
        }
        return score.absoluteValue
    }

    suspend fun eliminateTreesByAnswer(userAnswer: Boolean): List<Tree> {

        val questionId = currentQuestion!!.characteristicId
        val treesWithChosenChar = dbController.getTreeCharsByCharacteristic(questionId, userAnswer)

        val validTreeIds = treesWithChosenChar.map { it.treeId }.toSet()

        val (remainingTreeChars, eliminatedTreeChars) = possibleTreeCharList.partition { it.treeId in validTreeIds }
        val (remainingTreesForUI, eliminatedTreesForUi) = treeListForUI.partition { it.treeId in validTreeIds }

        possibleTreeCharList = remainingTreeChars.toMutableList()
        treeListForUI = remainingTreesForUI.toMutableList()

        eliminatedChars = emptyList<Characteristic>().toMutableList()
        //ToDo: Fix letzte Frage - warum wird die verscchwindet die letzte frage aus möglichen Set?
        println(askedQuestionList.size)
        println(maxQuestions)
        println(currentQuestion!!.question)
        try {
            if (treeListForUI.size != 1 && askedQuestionList.size != maxQuestions + 1) {
                findNextQuestion()
            }
        } catch (e: Exception) {
            println("Error: $e")
        }

        if (eliminatedTreeChars.isNotEmpty()){
            historyTreeChars.add(HistoryStepTreeChars(eliminatedChars, eliminatedTreeChars, false))
        }

        if (eliminatedTreesForUi.isNotEmpty()) {
            historyTrees.add(HistoryStepTree(eliminatedChars, eliminatedTreesForUi, false))
        }

        askedQuestionList.add(currentQuestion!!)

        return treeListForUI
    }


    suspend fun onSkip () {
        historyTreeChars.add(HistoryStepTreeChars(eliminatedChars, emptyList(), true))
        historyTrees.add(HistoryStepTree(eliminatedChars, emptyList(), true))

        eliminatedChars = emptyList<Characteristic>().toMutableList()
        askedQuestionList.add(currentQuestion!!)
        try {
        if (askedQuestionList.size != maxQuestions +1 ) {
            findNextQuestion()
        }} catch (e: Exception) {
            println("Error: $e")
        }
    }

    suspend fun onBack () {
        if (historyTreeChars.isNotEmpty()) {
            val previousStepTreeChars = historyTreeChars.last()
            val previousStepTree = historyTrees.last()
            val previousQuestion = previousStepTreeChars.question
            val previousTreeChars = previousStepTreeChars.eliminatedTrees
            val previousTree = previousStepTree.eliminatedTrees
            println("previousQuestion: $previousQuestion")
            askedQuestionList.removeAll(previousQuestion)
            possibleTreeCharList.addAll(previousTreeChars)
            treeListForUI.addAll(previousTree)
            historyTreeChars.removeLast()
            historyTrees.removeLast()
            currentQuestion = findNextQuestion()
        }
    }

    suspend fun getQuestionCount (): Int {
        maxQuestions = dbController.getQuestionNumber()
        return maxQuestions
    }

}

data class HistoryStepTreeChars(
    val question: List<Characteristic>,
    val eliminatedTrees: List<TreeChars>,
    val skiped: Boolean
)

data class HistoryStepTree(
    val question: List<Characteristic>,
    val eliminatedTrees: List<Tree>,
    val skiped: Boolean
)