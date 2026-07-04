package com.kubontv.player.ui

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.*
import com.kubontv.player.model.Channel

sealed class Screen {
    object Home : Screen()
    data class Player(val channel: Channel) : Screen()
    object Settings : Screen()
}

@Composable
fun AppNavigation() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }

    when (val screen = currentScreen) {
        is Screen.Home -> HomeScreen(onChannelClick = { channel ->
            currentScreen = Screen.Player(channel)
        })
        is Screen.Player -> {
            PlayerScreen(
                channel = screen.channel,
                onBack = { currentScreen = Screen.Home }
            )
            BackHandler { currentScreen = Screen.Home }
        }
        is Screen.Settings -> SettingsScreen()
    }
}
