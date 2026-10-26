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
    var historyTrees = mutableListOf<HistoryStepTree>()

    /**
     * Initialisierung
     */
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
    private suspend fun findNextQuestion (): Characteristic? {
        val previousQuestionIds =  mutableListOf<Int>()
        val questionScoreList = mutableMapOf<Int, Int>()
        val groupedCharacteristics = possibleTreeCharList.groupBy { it.characteristicId }

        for(askedQuestion in askedQuestionList) {
            previousQuestionIds.add(askedQuestion.characteristicId)
        }

        for((characteristicId, entries) in groupedCharacteristics) {
            if (characteristicId in previousQuestionIds) {
                continue
            }
            val score = setScore(entries)
            println("CharID ${characteristicId} Score ${score}")
            if (score == treeListForUI.size) {
                val allTheSame =
                    dbController.getCharacteristicById(characteristicId)
                eliminatedChars.add(allTheSame)
                askedQuestionList.add(allTheSame)
                continue
            }
            questionScoreList[characteristicId] = score
        }
        val bestScore = questionScoreList.minByOrNull { it.value }
        //wegen Skip alles -> Back -> antwort -> findnextquestion Nullbug!
        if (bestScore == null) {
            currentQuestion == null
            return null
        }
        val nextId = bestScore.key
        val nextQuestion = dbController.getCharacteristicById(nextId)
        currentQuestion = nextQuestion
        return nextQuestion
    }


    /**
     * Scoring
     */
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


    /**
     * Elimination der Bäume
     */
    suspend fun eliminateTreesByAnswer(userAnswer: Boolean): List<Tree> {

        val questionId = currentQuestion!!.characteristicId
        val treesWithChosenChar = dbController.getTreeCharsByCharacteristic(questionId, userAnswer)

        val validTreeIds = treesWithChosenChar.map { it.treeId }.toSet()

        val (remainingTreeChars, eliminatedTreeChars) = possibleTreeCharList.partition { it.treeId in validTreeIds }
        val (remainingTreesForUI, eliminatedTreesForUi) = treeListForUI.partition { it.treeId in validTreeIds }

        eliminatedChars.add(currentQuestion!!)

        possibleTreeCharList = remainingTreeChars.toMutableList()
        treeListForUI = remainingTreesForUI.toMutableList()
        println(askedQuestionList.size)
        println(maxQuestions)
        println(currentQuestion!!.question)

        if (eliminatedTreeChars.isNotEmpty()){
            historyTreeChars.add(HistoryStepTreeChars(eliminatedChars, eliminatedTreeChars, false))
            historyTrees.add(HistoryStepTree(eliminatedChars, eliminatedTreesForUi, false))
        }

        if (treeListForUI.size != 1 && askedQuestionList.size != maxQuestions +1) {
            eliminatedChars = emptyList<Characteristic>().toMutableList()
            findNextQuestion()
        }

        println("EliminateTeeByAnswer: Asked Questions.size. ${askedQuestionList.size}")
        println("CurrentQUestion: ${currentQuestion!!.question}")

        askedQuestionList.add(currentQuestion!!)

        return treeListForUI
    }


    /**
     * Frage überspringen
     */
    suspend fun onSkip () {
        eliminatedChars.add(currentQuestion!!)
        askedQuestionList.add(currentQuestion!!)

        historyTreeChars.add(HistoryStepTreeChars(eliminatedChars, emptyList(), true))
        historyTrees.add(HistoryStepTree(eliminatedChars, emptyList(), true))

        eliminatedChars = emptyList<Characteristic>().toMutableList()
        println("LCONSkip before findNextQuestion, askedQuestions.size: ${askedQuestionList.size} ")
        if (askedQuestionList.size != maxQuestions) {
            findNextQuestion()
        }
    }


    /**
     * Zurück
     */
    suspend fun onBack () {
        if (historyTreeChars.isNotEmpty()) {
            val previousStepTreeChars = historyTreeChars.last()
            val previousStepTree = historyTrees.last()
            println("previousQuestion: ${previousStepTree.question}")
            askedQuestionList.removeAll(previousStepTreeChars.question)
            possibleTreeCharList.addAll(previousStepTreeChars.eliminatedTrees)
            treeListForUI.addAll(previousStepTree.eliminatedTrees)
            historyTreeChars.removeLast()
            historyTrees.removeLast()
            currentQuestion = findNextQuestion()
        }
    }


    /**
     * Maximale anzahl an fragen aus DB
     */
    suspend fun getQuestionCount (): Int {
        maxQuestions = dbController.getQuestionNumber()
        return maxQuestions
    }

}


/**
 * Datenklassen für History/Zurück
 */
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