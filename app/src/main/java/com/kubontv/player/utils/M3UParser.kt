package com.kubontv.player.utils

import com.kubontv.player.model.Channel
import java.util.UUID

object M3UParser {
    fun parse(content: String): List<Channel> {
        val channels = mutableListOf<Channel>()
        val lines = content.split("\n")
        
        var currentName = ""
        var currentLogo = ""
        var currentGroup = ""
        
        for (line in lines) {
            if (line.startsWith("#EXTINF:")) {
                currentName = line.substringAfter(",", "").trim()
                currentLogo = line.substringAfter("tvg-logo=", "").substringBefore(" ", "").trim('"')
                currentGroup = line.substringAfter("group-title=", "").substringBefore(" ", "").trim('"')

            } else if (line.startsWith("http")) {
                channels.add(
                    Channel(
                        id = UUID.randomUUID().toString(),
                        name = currentName,
                        tvgLogo = currentLogo,
                        groupTitle = currentGroup,
                        url = line.trim()
                    )
                )
            }
        }
        return channels
    }
}
