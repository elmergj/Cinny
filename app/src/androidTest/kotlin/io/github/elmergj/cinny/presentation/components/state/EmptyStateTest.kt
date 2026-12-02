package io.github.elmergj.cinny.presentation.components.state

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.elmergj.cinny.presentation.components.EmptyState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class EmptyStateTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `should display empty state message`() {
        composeTestRule.setContent {
            EmptyState(message = "No notes available")
        }

        composeTestRule
            .onNodeWithText("No notes available")
            .assertIsDisplayed()
    }
}