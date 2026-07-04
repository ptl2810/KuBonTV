package com.kubontv.player.ui

import android.content.Context
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.tv.foundation.lazy.list.TvLazyColumn
import androidx.tv.foundation.lazy.list.itemsIndexed
import androidx.tv.material3.*
import coil.compose.AsyncImage
import com.kubontv.player.model.Channel
import com.kubontv.player.repository.M3URepository
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(onChannelClick: (Channel) -> Unit) {
    val context = LocalContext.current
    val repository = remember { M3URepository() }
    val scope = rememberCoroutineScope()
    
    var allChannels by remember { mutableStateOf<List<Channel>>(emptyList()) }
    var filteredChannels by remember { mutableStateOf<List<Channel>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var searchQuery by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }

    fun loadChannels() {
        scope.launch {
            isLoading = true
            val prefs = context.getSharedPreferences("prefs", Context.MODE_PRIVATE)
            val url = prefs.getString("m3u_url", "https://iptv-org.github.io/iptv/countries/vn.m3u") ?: ""
            allChannels = repository.getChannelsAsync(url)
            filteredChannels = allChannels
            isLoading = false
        }
    }

    LaunchedEffect(Unit) { loadChannels() }

    LaunchedEffect(filteredChannels) {
        if (filteredChannels.isNotEmpty()) {
            focusRequester.requestFocus()
        }
    }

    LaunchedEffect(searchQuery) {
        filteredChannels = allChannels.filter {
            searchQuery.isEmpty() || it.name.contains(searchQuery, true)
        }
    }

    Column(modifier = Modifier.fillMaxSize().background(Color.Black).padding(16.dp)) {
        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text("KuBonTV", style = MaterialTheme.typography.headlineLarge, color = Color.White)
            Button(onClick = { loadChannels() }) { Text("Refresh") }
        }
        
        // Using basic text field, TV TextField is different
        OutlinedTextField(value = searchQuery, onValueChange = { searchQuery = it }, label = { Text("Tìm kiếm") }, modifier = Modifier.fillMaxWidth())

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        } else {
            TvLazyColumn {
                itemsIndexed(filteredChannels) { index, channel ->
                    ChannelItem(
                        channel = channel, 
                        onClick = { onChannelClick(channel) },
                        modifier = if (index == 0) Modifier.focusRequester(focusRequester) else Modifier
                    )
                }
            }
        }
    }
}

@Composable
fun ChannelItem(channel: Channel, onClick: () -> Unit, modifier: Modifier = Modifier) {
    var isFocused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (isFocused) 1.05f else 1f)
    val elevation by animateDpAsState(if (isFocused) 8.dp else 0.dp)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 8.dp)
            .scale(scale)
            .onFocusChanged { isFocused = it.isFocused }
            .background(if (isFocused) MaterialTheme.colorScheme.primaryContainer else Color.Transparent, RoundedCornerShape(8.dp))
            .border(if (isFocused) 2.dp else 0.dp, if (isFocused) Color.White else Color.Transparent, RoundedCornerShape(8.dp))
            .shadow(elevation, RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(model = channel.tvgLogo, contentDescription = null, modifier = Modifier.size(40.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = channel.name, color = Color.White)
    }
}
