package io.github.elmergj.cinny.presentation.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.github.elmergj.cinny.presentation.navigation.AppTab

@Composable
fun AppBottomBar(
    selectedTab: AppTab,
    onTabSelected: (AppTab) -> Unit,
    modifier: Modifier = Modifier,
    remindersEnabled: Boolean = true
) {
    NavigationBar(modifier = modifier) {
        NavigationBarItem(
            selected = selectedTab == AppTab.NOTES,
            onClick = { onTabSelected(AppTab.NOTES) },
            icon = {
                Icon(
                    imageVector = Icons.Default.List,
                    contentDescription = null
                )
            },
            label = { Text("Notes") }
        )

        NavigationBarItem(
            selected = selectedTab == AppTab.REMINDERS,
            onClick = { onTabSelected(AppTab.REMINDERS) },
            enabled = remindersEnabled,
            icon = {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = null
                )
            },
            label = { Text("Reminders") }
        )
    }
}