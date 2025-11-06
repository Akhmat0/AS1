package ru.smak.calculationtester363

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.smak.calculationtester363.ui.TestCard
import ru.smak.calculationtester363.ui.theme.CalculationTester363Theme
import ru.smak.calculationtester363.viewmodels.MainViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculationTester363Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MainScreen(viewModel)
                }
            }
        }
    }
}

@Composable
fun MainScreen(viewModel: MainViewModel) {
    if (viewModel.showResult) {
        ResultScreen(viewModel.score) {
            viewModel.resetGame()
        }
    } else {
        TestCard(
            card = viewModel.card,
            userValue = viewModel.currentUserInput,
            isChecked = false,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            background = viewModel.cardColor,
            onUserInput = { viewModel.userInput(it) },
            onCheckResult = { viewModel.checkResult() }
        )
    }
}

@Composable
fun ResultScreen(score: Int, onRepeat: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Вы набрали $score из 5", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRepeat) {
            Text("Повторить")
        }
    }
}
