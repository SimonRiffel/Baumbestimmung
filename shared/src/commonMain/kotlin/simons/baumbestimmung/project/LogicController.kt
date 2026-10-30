package simons.baumbestimmung.project

import kotlin.math.absoluteValue

class LogicController {

    var askedQuestionList = mutableListOf<Characteristic>()
    var treeListForUI = mutableListOf<Tree> ()
    var currentQuestion : Characteristic? = null
    var maxQuestions: Int = 0
    private val dbController = DBController()
    private var possibleTreeCharList = mutableListOf<TreeChars>()
    private var eliminatedQuestions = mutableListOf<Characteristic>()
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
        eliminatedQuestions.clear()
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
            //println("F: CharID ${characteristicId} Score ${score}")
            if (score == treeListForUI.size) {
                val allTheSame =
                    dbController.getCharacteristicById(characteristicId)
                println("F: CharID ${characteristicId}")
                eliminatedQuestions.add(allTheSame)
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
        println("EL: Anfang, fragen teilen")
        val questionId = currentQuestion!!.characteristicId
        val treesWithChosenChar = dbController.getTreeCharsByCharacteristic(questionId, userAnswer)

        val validTreeIds = treesWithChosenChar.map { it.treeId }.toSet()

        val (remainingTreeChars, eliminatedTreeChars) = possibleTreeCharList.partition { it.treeId in validTreeIds }
        val (remainingTreesForUI, eliminatedTreesForUi) = treeListForUI.partition { it.treeId in validTreeIds }

        possibleTreeCharList = remainingTreeChars.toMutableList()
        treeListForUI = remainingTreesForUI.toMutableList()

        println("EL: currentQuestion zu Listen hinzufügen")

        eliminatedQuestions.add(currentQuestion!!)
        askedQuestionList.add(currentQuestion!!)

        println("EL: Eliminierte Fragen.size:${eliminatedQuestions.size}")
        for (questions in eliminatedQuestions){
            println("EL: Eliminierte Fragen: ${questions.characteristicId}")
        }
        println("EL: Asked Questions.size. ${askedQuestionList.size}")
        for (questions in askedQuestionList){
            println("EL: Asked Questions: ${questions.characteristicId}")
        }

        println("EL:currentQuestion ${currentQuestion!!.characteristicId} ${currentQuestion!!.question}")
        for (char in eliminatedQuestions){
            println("EL: Char in Eliminated: ${char.characteristicId} ${char.question}")
        }

        println("El: AskedQuestions.size ${askedQuestionList.size}")
        println("EL: MaxQuestions $maxQuestions")
        println("EL: CurrentQuestion ${currentQuestion!!.question}")


        if (treeListForUI.size != 1 && askedQuestionList.size != maxQuestions +1) {
            findNextQuestion()
        }

        if (eliminatedTreeChars.isNotEmpty()){
            historyTreeChars.add(HistoryStepTreeChars(eliminatedQuestions.toList(), eliminatedTreeChars, false))
            historyTrees.add(HistoryStepTree(eliminatedQuestions.toList(), eliminatedTreesForUi, false))
        }

            eliminatedQuestions.clear()

        println("ELend: HistoryTreeChars.questionsize: ${historyTreeChars.size}")

        println("ELend: Eliminierte Fragen.size:${eliminatedQuestions.size}")
        for (questions in eliminatedQuestions){
            println("ELend: Eliminierte Fragen: ${questions.characteristicId}")
        }
        println("ELend: Asked Questions.size. ${askedQuestionList.size}")
        for (questions in askedQuestionList){
            println("EL: Asked Questions: ${questions.characteristicId}")
        }
        println("ELend: CurrentQUestion after find: ${currentQuestion!!.question}")


        return treeListForUI
    }


    /**
     * Frage überspringen
     */
    suspend fun onSkip () {
        eliminatedQuestions.add(currentQuestion!!)
        askedQuestionList.add(currentQuestion!!)

        historyTreeChars.add(HistoryStepTreeChars(eliminatedQuestions.toList(), emptyList(), true))
        historyTrees.add(HistoryStepTree(eliminatedQuestions.toList(), emptyList(), true))

        eliminatedQuestions = emptyList<Characteristic>().toMutableList()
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
            println("B: previousStepQuestions.size: ${previousStepTreeChars.question.size}")
            val previousStepTree = historyTrees.last()
            //println("previousQuestion: ${previousStepTree.question}")
            askedQuestionList.removeAll(previousStepTreeChars.question)
            possibleTreeCharList.addAll(previousStepTreeChars.eliminatedTrees)
            treeListForUI.addAll(previousStepTree.eliminatedTrees)
            historyTreeChars.removeLast()
            historyTrees.removeLast()
            eliminatedQuestions = emptyList<Characteristic>().toMutableList()
            currentQuestion = findNextQuestion()
        }
    }


    /**
     * Maximale anzahl an fragen aus DB
     */
    private suspend fun getQuestionCount (): Int {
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