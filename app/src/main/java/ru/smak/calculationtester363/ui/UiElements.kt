package ru.smak.calculationtester363.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.smak.calculationtester363.models.CardModel
import ru.smak.calculationtester363.ui.theme.CalculationTester363Theme

@Composable
fun TestCard(
    card: CardModel,
    userValue: String,
    modifier: Modifier = Modifier,
    background: Color = Color.Unspecified,
    isChecked: Boolean = false,
    onUserInput: (String) -> Unit = {},
    onCheckResult: () -> Unit = {},
) {
    val task = "${card.op1} ${card.operation.symbol} ${card.op2} = "

    OutlinedCard(
        colors = CardDefaults.outlinedCardColors(containerColor = background),
        modifier = modifier
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    task,
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Blue,
                    textAlign = TextAlign.End,
                    maxLines = 1
                )
                Spacer(modifier = Modifier.width(8.dp))
                OutlinedTextField(
                    value = userValue,
                    onValueChange = {
                        if (!isChecked && (it.isEmpty() || it.toIntOrNull() != null || (it.startsWith("-") && it.length == 1))) {
                            onUserInput(it)
                        }
                    },
                    modifier = Modifier.widthIn(max = 80.dp),
                    textStyle = TextStyle(
                        color = Color.Black,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    singleLine = true,
                    enabled = !isChecked
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedIconButton(
                onClick = onCheckResult,
                modifier = Modifier.size(64.dp),
                enabled = !isChecked
            ) {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = "Check answer",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
