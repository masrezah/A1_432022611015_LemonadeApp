package com.example.lemonade

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.lemonade.ui.theme.LemonadeTheme
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class LemonadeAppTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Before
    fun setUp() {
        composeTestRule.setContent {
            LemonadeTheme {
                // A fixed value makes the random squeeze state testable.
                LemonApp(randomSqueezeCount = { 2 })
            }
        }
    }

    @Test
    fun initialState_displaysLemonTree() {
        composeTestRule
            .onNodeWithText("Tap the lemon tree to select a lemon")
            .assertIsDisplayed()
        composeTestRule
            .onNodeWithContentDescription("Lemon tree")
            .assertIsDisplayed()
    }

    @Test
    fun twoSqueezes_areRequiredBeforeDrinkState() {
        composeTestRule.onNodeWithContentDescription("Lemon tree").performClick()
        composeTestRule.onNodeWithContentDescription("Lemon").assertIsDisplayed()

        composeTestRule.onNodeWithContentDescription("Lemon").performClick()
        composeTestRule.onNodeWithContentDescription("Lemon").assertIsDisplayed()

        composeTestRule.onNodeWithContentDescription("Lemon").performClick()
        composeTestRule
            .onNodeWithContentDescription("Glass of lemonade")
            .assertIsDisplayed()
    }

    @Test
    fun completeCycle_returnsToLemonTree() {
        composeTestRule.onNodeWithContentDescription("Lemon tree").performClick()
        repeat(2) {
            composeTestRule.onNodeWithContentDescription("Lemon").performClick()
        }
        composeTestRule.onNodeWithContentDescription("Glass of lemonade").performClick()
        composeTestRule.onNodeWithContentDescription("Empty glass").performClick()
        composeTestRule.onNodeWithContentDescription("Lemon tree").assertIsDisplayed()
    }
}
