package io.github.elmergj.cinny

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import io.github.elmergj.cinny.presentation.navigation.AppNavigation
import io.github.elmergj.cinny.presentation.theme.CinnyTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            CinnyTheme(
                darkTheme = false,
                dynamicColor = false
            ) {
                AppNavigation()
            }
        }
    }
}