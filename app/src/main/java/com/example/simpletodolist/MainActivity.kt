package com.example.simpletodolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class TodoItem(
    val id: Long,
    val text: String,
    val isDone: Boolean = false
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    TodoApp()
                }
            }
        }
    }
}

@Composable
fun TodoApp() {
    var text by remember { mutableStateOf("") }
    val todoList = remember { mutableStateListOf<TodoItem>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // --- ЗАГОЛОВОК ---
        Text(
            text = "Трекер завдань",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(bottom = 24.dp) // Відступ знизу від заголовка
                .align(Alignment.CenterHorizontally) // Центрування
        )

        // --- Ввід і Кнопка ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = text,
                onValueChange = { newText -> text = newText },
                placeholder = { Text("Нова справа...") },
                modifier = Modifier.weight(1f),
                singleLine = true
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    if (text.isNotBlank()) {
                        todoList.add(TodoItem(id = System.currentTimeMillis(), text = text))
                        text = ""
                    }
                }
            ) {
                Text("Додати")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- Список ---
        LazyColumn {
            items(todoList, key = { it.id }) { item ->
                TodoRow(
                    item = item,
                    onToggle = {
                        val index = todoList.indexOfFirst { it.id == item.id }
                        if (index != -1) {
                            todoList[index] = item.copy(isDone = !item.isDone)
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun TodoRow(item: TodoItem, onToggle: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onToggle() },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = item.isDone,
                onCheckedChange = { onToggle() }
            )

            Text(
                text = item.text,
                modifier = Modifier.padding(start = 8.dp),
                textDecoration = if (item.isDone) TextDecoration.LineThrough else null,
                color = if (item.isDone) Color.Gray else Color.Unspecified
            )
        }
    }
}