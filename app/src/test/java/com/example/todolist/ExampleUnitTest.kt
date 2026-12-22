package com.example.todolist

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TodoUnitTest {
    private fun repository() = TodoRepositoryImpl {
        listOf(
            TodoItemDto(1, "A", "a", false),
            TodoItemDto(2, "B", "b", true),
            TodoItemDto(3, "C", "c", false)
        )
    }

    @Test
    fun getTodosUseCase_returnsThreeTasks() = runBlocking {
        val result = GetTodosUseCase(repository())()
        assertEquals(3, result.size)
    }

    @Test
    fun toggleTodo_changesIsCompleted() = runBlocking {
        val repository = repository()
        assertFalse(repository.getTodos().first().isCompleted)

        ToggleTodoUseCase(repository)(1)

        assertTrue(repository.getTodos().first().isCompleted)
    }
}
