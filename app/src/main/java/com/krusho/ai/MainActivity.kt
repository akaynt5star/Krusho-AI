
package com.krusho.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KrushoAI()
        }
    }
}

@Composable
fun KrushoAI() {
    var message by remember { mutableStateOf("") }
    val messages = remember { mutableStateListOf<String>() }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF101014)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                "Krusho AI",
                color = Color(0xFFB18CFF),
                fontSize = 28.sp
            )

            Text(
                "Твой личный ИИ-помощник",
                color = Color.Gray
            )

            Spacer(Modifier.height(20.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(messages) { item ->
                    Text(
                        item,
                        color = Color.White,
                        modifier = Modifier
                            .background(
                                Color(0xFF252530),
                                RoundedCornerShape(12.dp)
                            )
                            .padding(14.dp)
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = message,
                    onValueChange = { message = it },
                    modifier = Modifier.weight(1f),
                    placeholder = {
                        Text("Напиши сообщение...")
                    }
                )

                Spacer(Modifier.width(8.dp))

                Button(onClick = {
                    if (message.isNotBlank()) {
                        messages.add("Ты: $message")
                        messages.add(
                            "Krusho AI: Пока я настраиваюсь!"
                        )
                        message = ""
                    }
                }) {
                    Text("➤")
                }
            }
        }
    }
}
