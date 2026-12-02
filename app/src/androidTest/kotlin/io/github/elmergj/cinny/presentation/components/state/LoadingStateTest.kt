package io.github.elmergj.cinny.presentation.components.state

import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasProgressBarRangeInfo
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.elmergj.cinny.presentation.components.LoadingState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoadingStateTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `should display loading indicator`() {
        composeTestRule.setContent {
            LoadingState()
        }

        composeTestRule
            .onNode(
                hasProgressBarRangeInfo(ProgressBarRangeInfo.Indeterminate)
            )
            .assertIsDisplayed()
    }
}