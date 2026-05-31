package com.example.noughtsandcrosses

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TicTacToeApp()
        }
    }
}

@Composable
fun TicTacToeApp() {
    var board by remember { mutableStateOf(List(9) { "" }) }
    var player by remember { mutableStateOf("X") }
    var winner by remember { mutableStateOf<String?>(null) }

    fun checkWinner(b: List<String>): String? {
        val wins = listOf(
            listOf(0,1,2), listOf(3,4,5), listOf(6,7,8),
            listOf(0,3,6), listOf(1,4,7), listOf(2,5,8),
            listOf(0,4,8), listOf(2,4,6)
        )

        for (w in wins) {
            val (a,b1,c) = w
            if (b[a].isNotEmpty() && b[a] == b[b1] && b[a] == b[c]) {
                return b[a]
            }
        }
        return null
    }

    fun play(index: Int) {
        if (board[index].isNotEmpty() || winner != null) return

        val newBoard = board.toMutableList()
        newBoard[index] = player
        board = newBoard

        winner = checkWinner(board)

        if (winner == null) {
            player = if (player == "X") "O" else "X"
        }
    }

    fun reset() {
        board = List(9) { "" }
        player = "X"
        winner = null
    }

    MaterialTheme {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = winner?.let { "Vencedor: $it 🎉" } ?: "Vez do jogador: $player",
                fontSize = 22.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            for (row in 0..2) {
                Row {
                    for (col in 0..2) {
                        val index = row * 3 + col

                        Box(
                            modifier = Modifier
                                .size(90.dp)
                                .border(1.dp, MaterialTheme.colorScheme.primary)
                                .clickable { play(index) },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = board[index], fontSize = 32.sp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = { reset() }) {
                Text("Reiniciar")
            }
        }
    }
}