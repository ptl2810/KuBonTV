package com.kubontv.player.repository

import com.kubontv.player.model.Channel

class FakeChannelRepository : ChannelRepository {
    override fun getChannels(): List<Channel> {
        return List(10) { Channel(id = "${it + 1}", name = "Kênh ${it + 1}", tvgLogo = null, groupTitle = null, url = "") }
    }
}
