package com.example.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

@Composable
fun AppNavigation(viewModel: TodoViewModel, modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val todos by viewModel.todos.collectAsState()

    NavHost(navController, startDestination = "list", modifier = modifier) {
        composable("list") {
            TodoListScreen(
                todos = todos,
                onClick = { navController.navigate("detail/$it") },
                onToggle = viewModel::toggle
            )
        }
        composable("detail/{id}") { entry ->
            val id = entry.arguments?.getString("id")?.toIntOrNull()
            TodoDetailScreen(
                item = todos.find { it.id == id },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
