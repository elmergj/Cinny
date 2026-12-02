package io.github.elmergj.cinny.presentation.components.dialog

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.elmergj.cinny.presentation.components.ConfirmationDialog
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ConfirmationDialogTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `should display dialog title and message`() {
        composeTestRule.setContent {
            ConfirmationDialog(
                title = "Delete note",
                message = "Are you sure?",
                confirmLabel = "Delete",
                onConfirm = {},
                onDismiss = {}
            )
        }

        composeTestRule
            .onNodeWithText("Delete note")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Are you sure?")
            .assertIsDisplayed()
    }

    @Test
    fun `should display confirmation and dismissal buttons`() {
        composeTestRule.setContent {
            ConfirmationDialog(
                title = "Delete note",
                message = "Are you sure?",
                confirmLabel = "Delete",
                onConfirm = {},
                onDismiss = {}
            )
        }

        composeTestRule
            .onNodeWithText("Delete")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Cancel")
            .assertIsDisplayed()
    }

    @Test
    fun `should invoke confirmation callback`() {
        var confirmed = false

        composeTestRule.setContent {
            ConfirmationDialog(
                title = "Delete note",
                message = "Are you sure?",
                confirmLabel = "Delete",
                onConfirm = { confirmed = true },
                onDismiss = {}
            )
        }

        composeTestRule
            .onNodeWithText("Delete")
            .performClick()

        composeTestRule.runOnIdle {
            assertTrue(confirmed)
        }
    }

    @Test
    fun `should invoke dismissal callback`() {
        var dismissed = false

        composeTestRule.setContent {
            ConfirmationDialog(
                title = "Delete note",
                message = "Are you sure?",
                confirmLabel = "Delete",
                onConfirm = {},
                onDismiss = { dismissed = true }
            )
        }

        composeTestRule
            .onNodeWithText("Cancel")
            .performClick()

        composeTestRule.runOnIdle {
            assertTrue(dismissed)
        }
    }
}