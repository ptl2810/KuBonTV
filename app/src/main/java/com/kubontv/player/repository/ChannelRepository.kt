package com.kubontv.player.repository

import com.kubontv.player.model.Channel

interface ChannelRepository {
    fun getChannels(): List<Channel>
}
