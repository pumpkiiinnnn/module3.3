package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.ui.component.TodoRow

@Composable
fun TodoListScreen(
    todos: List<TodoItem>,
    onClick: (Int) -> Unit,
    onToggle: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(todos, key = { it.id }) { item ->
            TodoRow(
                item = item,
                onClick = { onClick(item.id) },
                onToggle = { onToggle(item.id) }
            )
        }
    }
}
