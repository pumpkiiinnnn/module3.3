package com.example.todolist

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class TodoUiTest {
    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    @Test
    fun allThreeTasksAreDisplayed() {
        rule.onNodeWithText("Купить молоко").assertIsDisplayed()
        rule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        rule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkboxTogglesStatus() {
        rule.onNodeWithTag("checkbox_1").assertIsOff()
        rule.onNodeWithTag("checkbox_1").performClick()
        rule.onNodeWithTag("checkbox_1").assertIsOn()
    }

    @Test
    fun navigationListDetailList() {
        rule.onNodeWithText("Купить молоко").performClick()
        rule.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()

        rule.onNodeWithText("Назад").performClick()

        rule.onNodeWithText("Позвонить маме").assertIsDisplayed()
    }
}
