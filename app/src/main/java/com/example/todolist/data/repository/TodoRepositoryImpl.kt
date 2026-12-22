package com.example.todolist.data.repository

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository

class TodoRepositoryImpl(
    private val load: () -> List<TodoItemDto>
) : TodoRepository {

    private val todos: MutableList<TodoItem> by lazy {
        load().map {
            TodoItem(it.id, it.title, it.description, it.isCompleted)
        }.toMutableList()
    }

    override suspend fun getTodos(): List<TodoItem> = todos.toList()

    override suspend fun toggleTodo(id: Int) {
        val index = todos.indexOfFirst { it.id == id }
        if (index >= 0) {
            todos[index] = todos[index].copy(isCompleted = !todos[index].isCompleted)
        }
    }
}
