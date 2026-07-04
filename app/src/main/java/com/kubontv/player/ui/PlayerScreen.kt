package com.kubontv.player.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Text
import androidx.tv.material3.Button
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.ui.PlayerView
import com.kubontv.player.model.Channel
import com.kubontv.player.player.PlayerManager

@Composable
fun PlayerScreen(channel: Channel, onBack: () -> Unit) {
    val context = LocalContext.current
    val playerManager = remember { PlayerManager(context) }

    DisposableEffect(Unit) {
        playerManager.play("https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8")
        onDispose {
            playerManager.release()
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { ctx ->
                PlayerView(ctx).apply {
                    player = playerManager.player
                    useController = false
                }
            }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = channel.name,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )
            Text(
                text = "URL: https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
                modifier = Modifier.padding(top = 8.dp)
            )

            // Placeholder logo
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .padding(vertical = 16.dp)
                    .background(Color.DarkGray)
            )

            Text(
                text = "Đang phát...",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White,
                modifier = Modifier.padding(top = 16.dp)
            )

            Spacer(modifier = Modifier.weight(1f))

            // Back Button
            Button(
                onClick = onBack,
                modifier = Modifier.padding(8.dp)
            ) {
                Text(text = "Back")
            }
        }
    }
}
