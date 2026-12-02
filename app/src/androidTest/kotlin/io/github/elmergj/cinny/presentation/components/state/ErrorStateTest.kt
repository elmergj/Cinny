package io.github.elmergj.cinny.presentation.components.state

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.elmergj.cinny.presentation.components.ErrorState
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ErrorStateTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `should display error message`() {
        composeTestRule.setContent {
            ErrorState(message = "Unable to load notes")
        }

        composeTestRule
            .onNodeWithText("Unable to load notes")
            .assertIsDisplayed()
    }

    @Test
    fun `should not display retry button when callback is absent`() {
        composeTestRule.setContent {
            ErrorState(message = "Unable to load notes")
        }

        composeTestRule
            .onNodeWithText("Retry")
            .assertDoesNotExist()
    }

    @Test
    fun `should invoke retry callback when button is clicked`() {
        var retryCalled = false

        composeTestRule.setContent {
            ErrorState(
                message = "Unable to load notes",
                onRetry = { retryCalled = true }
            )
        }

        composeTestRule
            .onNodeWithText("Retry")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.runOnIdle {
            assertTrue(retryCalled)
        }
    }
}