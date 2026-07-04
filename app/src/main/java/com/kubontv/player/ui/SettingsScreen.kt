package com.kubontv.player.ui

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextFieldDefaults
import androidx.tv.material3.Button
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("prefs", Context.MODE_PRIVATE) }
    var url by remember { mutableStateOf(prefs.getString("m3u_url", "https://iptv-org.github.io/iptv/countries/vn.m3u") ?: "") }

    Column(modifier = Modifier.fillMaxSize().background(Color.Black).padding(24.dp)) {
        Text("Cài đặt", style = MaterialTheme.typography.headlineLarge, color = Color.White)
        OutlinedTextField(
            value = url,
            onValueChange = { url = it },
            label = { Text("URL M3U") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
            colors = TextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White)
        )
        Button(onClick = {
            prefs.edit().putString("m3u_url", url).apply()
        }) {
            Text("Lưu URL")
        }
    }
}
