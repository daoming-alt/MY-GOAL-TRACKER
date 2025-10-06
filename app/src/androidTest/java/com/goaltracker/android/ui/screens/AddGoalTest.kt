package com.goaltracker.android.ui.screens

import androidx.activity.ComponentActivity
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.goaltracker.android.R
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@RunWith(JUnit4::class)
class AddGoalTest {

    @get:Before
    val androidComposeRule = createAndroidComposeRule<ComponentActivity>()

    val context = androidComposeRule.activity

    @Test
    fun addGoalAcceptsName() {
        val state = mutableStateOf<AddGoalUiState>(AddGoalUiState())
        androidComposeRule.setContent {
            AddGoal(
                onBack = {  },
                uiState = state.value,
                onNameChange = { state.value = state.value.copy(name = it) }
            )
        }

        androidComposeRule
            .onNodeWithText(context.getString(R.string.type_here))
            .assertExists()
            .assertIsEnabled()
            .performTextInput(context.getString(R.string.some_goal))

        androidComposeRule
            .onNodeWithText(context.getString(R.string.some_goal))
            .assertExists()

    }

    @Test
    fun addGoalAcceptsNameAndSwipesPager() {
        val state = mutableStateOf<AddGoalUiState>(AddGoalUiState())
        androidComposeRule.setContent {
            AddGoal(
                onBack = {  },
                uiState = state.value,
                onNameChange = { state.value = state.value.copy(name = it) }
            )
        }

        androidComposeRule
            .onNodeWithText(context.getString(R.string.name_your_goal))
            .assertExists("Invalid screen.")

        androidComposeRule
            .onNodeWithText(context.getString(R.string.type_here))
            .assertExists("No input field found.")
            .assertIsEnabled()
            .performTextInput(context.getString(R.string.some_goal))

        androidComposeRule
            .onNodeWithText(context.getString(R.string.some_goal))
            .assertExists("Text update failed.")
            .assertIsDisplayed()

        androidComposeRule
            .onNodeWithText(context.getString(R.string.proceed))
            .assertExists("No proceed button found.")
            .assertHasClickAction()
            .performClick()

        androidComposeRule
            .onNodeWithText(context.getString(R.string.set_goal_parameters))
            .assertExists("Second page not displayed.")


    }


}