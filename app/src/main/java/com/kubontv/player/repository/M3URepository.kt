package com.kubontv.player.repository

import com.kubontv.player.model.Channel
import com.kubontv.player.utils.M3ULoader
import com.kubontv.player.utils.M3UParser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class M3URepository : ChannelRepository {
    override fun getChannels(): List<Channel> {
        // This is a blocking call, should be called within a CoroutineContext
        throw UnsupportedOperationException("Use getChannelsAsync")
    }

    suspend fun getChannelsAsync(url: String): List<Channel> = withContext(Dispatchers.IO) {
        try {
            val content = M3ULoader.load(url)
            M3UParser.parse(content)
        } catch (e: Exception) {
            emptyList()
        }
    }
}
