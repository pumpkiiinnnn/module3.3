package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoDetailScreen(item: TodoItem?, onBack: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (item != null) {
            Text(item.title, style = MaterialTheme.typography.headlineMedium)
            Text(item.description)
            Text("Статус: " + if (item.isCompleted) "выполнено" else "не выполнено")
        }
        Button(onClick = onBack) { Text("Назад") }
    }
}
