package com.example.basiccalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.basiccalculator.ui.theme.BasiccalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BasiccalculatorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CalculatorApp()
                }
            }
        }
    }
}

@Composable
fun CalculatorApp() {
    val display = remember { mutableStateOf("0") }

    fun onNumberClick(number: String) {
        if (display.value == "0") {
            display.value = number
        } else {
            display.value += number
        }
    }

    fun onOperatorClick(operator: String) {
        if (!display.value.contains(" ")) {
            display.value += " $operator "
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // Display
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.BottomEnd
        ) {
            Text(text = display.value, modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.headlineLarge)
        }

        // Buttons
        Column(modifier = Modifier.fillMaxWidth()) {
            val buttonModifier = Modifier.weight(1f)
            Row(modifier = Modifier.fillMaxWidth()) {
                Button(onClick = { onNumberClick("7") }, modifier = buttonModifier) {
                    Text(text = "7")
                }
                Button(onClick = { onNumberClick("8") }, modifier = buttonModifier) {
                    Text(text = "8")
                }
                Button(onClick = { onNumberClick("9") }, modifier = buttonModifier) {
                    Text(text = "9")
                }
                Button(onClick = { onOperatorClick("/") }, modifier = buttonModifier) {
                    Text(text = "/")
                }
            }
            Row(modifier = Modifier.fillMaxWidth()) {
                Button(onClick = { onNumberClick("4") }, modifier = buttonModifier) {
                    Text(text = "4")
                }
                Button(onClick = { onNumberClick("5") }, modifier = buttonModifier) {
                    Text(text = "5")
                }
                Button(onClick = { onNumberClick("6") }, modifier = buttonModifier) {
                    Text(text = "6")
                }
                Button(onClick = { onOperatorClick("*") }, modifier = buttonModifier) {
                    Text(text = "*")
                }
            }
            Row(modifier = Modifier.fillMaxWidth()) {
                Button(onClick = { onNumberClick("1") }, modifier = buttonModifier) {
                    Text(text = "1")
                }
                Button(onClick = { onNumberClick("2") }, modifier = buttonModifier) {
                    Text(text = "2")
                }
                Button(onClick = { onNumberClick("3") }, modifier = buttonModifier) {
                    Text(text = "3")
                }
                Button(onClick = { onOperatorClick("-") }, modifier = buttonModifier) {
                    Text(text = "-")
                }
            }
            Row(modifier = Modifier.fillMaxWidth()) {
                Button(onClick = { onNumberClick("0") }, modifier = buttonModifier) {
                    Text(text = "0")
                }
                Button(onClick = {
                    if (!display.value.contains(".")) {
                        display.value += "."
                    }
                }, modifier = buttonModifier) {
                    Text(text = ".")
                }
                Button(onClick = { display.value = "0" }, modifier = buttonModifier) {
                    Text(text = "C")
                }
                Button(onClick = { onOperatorClick("+") }, modifier = buttonModifier) {
                    Text(text = "+")
                }
            }
            Row(modifier = Modifier.fillMaxWidth()){
                Button(onClick = {
                    try {
                        val result = evaluateExpression(display.value)
                        display.value = result.toString()
                    } catch (e: ArithmeticException) {
                        display.value = "Error: Division by zero"
                    } catch (e: Exception) {
                        display.value = "Error"
                    }
                }, modifier = Modifier.fillMaxWidth()) {
                    Text(text = "=")
                }
            }
        }
    }
}

fun evaluateExpression(expression: String): Double {
    val tokens = expression.split(" ")
    if (tokens.size != 3) throw IllegalArgumentException("Invalid expression")
    val num1 = tokens[0].toDouble()
    val operator = tokens[1]
    val num2 = tokens[2].toDouble()

    if (operator == "/" && num2 == 0.0) {
        throw ArithmeticException("Division by zero")
    }

    return when (operator) {
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> num1 / num2
        else -> throw IllegalArgumentException("Invalid operator")
    }
}


@Preview(showBackground = true)
@Composable
fun CalculatorAppPreview() {
    BasiccalculatorTheme {
        CalculatorApp()
    }
}