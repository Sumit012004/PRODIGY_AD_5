package com.example.tictactoe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tictactoe.ui.theme.TicTacToeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TicTacToeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TicTacToeScreen()
                }
            }
        }
    }
}

@Composable
fun TicTacToeScreen() {
    var board by remember { mutableStateOf(List(9) { "" }) }
    var isXTurn by remember { mutableStateOf(true) }
    val winner = calculateWinner(board)

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = when {
                winner != null -> "Winner: $winner"
                board.all { it.isNotEmpty() } -> "It's a draw!"
                else -> "Player ${if (isXTurn) "X" else "O"}'s turn"
            },
            fontSize = 32.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Board(board = board, onSquareClick = { index ->
            if (winner == null && board[index].isEmpty()) {
                val newBoard = board.toMutableList()
                newBoard[index] = if (isXTurn) "X" else "O"
                board = newBoard
                isXTurn = !isXTurn
            }
        })

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            board = List(9) { "" }
            isXTurn = true
        }) {
            Text(text = "Reset")
        }
    }
}

@Composable
fun Board(board: List<String>, onSquareClick: (Int) -> Unit) {
    Column {
        (0..2).forEach { row ->
            Row {
                (0..2).forEach { col ->
                    val index = row * 3 + col
                    Square(
                        text = board[index],
                        onClick = { onSquareClick(index) }
                    )
                }
            }
        }
    }
}

@Composable
fun Square(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .size(100.dp)
            .padding(4.dp)
    ) {
        Text(text = text, fontSize = 48.sp)
    }
}

fun calculateWinner(board: List<String>): String? {
    val lines = listOf(
        listOf(0, 1, 2),
        listOf(3, 4, 5),
        listOf(6, 7, 8),
        listOf(0, 3, 6),
        listOf(1, 4, 7),
        listOf(2, 5, 8),
        listOf(0, 4, 8),
        listOf(2, 4, 6)
    )
    for (line in lines) {
        val (a, b, c) = line
        if (board[a].isNotEmpty() && board[a] == board[b] && board[a] == board[c]) {
            return board[a]
        }
    }
    return null
}

@Preview(showBackground = true)
@Composable
fun TicTacToeScreenPreview() {
    TicTacToeTheme {
        TicTacToeScreen()
    }
}
