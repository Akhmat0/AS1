package ru.smak.calculationtester363.viewmodels

import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import ru.smak.calculationtester363.models.CardModel

class MainViewModel : ViewModel() {

    private val totalCards = 5
    private val cards = mutableListOf<CardModel>()
    private val userInputs = mutableListOf<String>()
    private val checkedStates = mutableListOf<Boolean>()

    var currentIndex by mutableStateOf(0)
        private set
    var score by mutableStateOf(0)
        private set
    var currentUserInput by mutableStateOf("")
    var card: CardModel
        get() = cards.getOrNull(currentIndex) ?: CardModel()
        private set(_) {}
    var cardColor by mutableStateOf(Color.Unspecified)

    var showResult by mutableStateOf(false)

    init {
        resetGame()
    }

    fun resetGame() {
        cards.clear()
        userInputs.clear()
        checkedStates.clear()

        repeat(totalCards) {
            cards.add(CardModel())
            userInputs.add("")
            checkedStates.add(false)
        }

        currentIndex = 0
        score = 0
        currentUserInput = ""
        showResult = false
        cardColor = Color.Unspecified
    }

    fun userInput(input: String) {
        if (!checkedStates[currentIndex]) {
            userInputs[currentIndex] = input
            currentUserInput = input
        }
    }

    fun checkResult() {
        if (checkedStates[currentIndex]) return
        val userVal = userInputs[currentIndex].toIntOrNull()
        val isCorrect = cards[currentIndex].isCorrect(userVal)

        if (isCorrect) {
            score++
            cardColor = Color.Green.copy(alpha = 0.3f)
        } else {
            cardColor = Color.Red.copy(alpha = 0.3f)
        }
        checkedStates[currentIndex] = true
        currentUserInput = userInputs.getOrNull(currentIndex) ?: ""

        if (currentIndex < totalCards - 1) {
            currentIndex++
            currentUserInput = userInputs[currentIndex]
            cardColor = Color.Unspecified
        } else {
            showResult = true
        }
    }
}
