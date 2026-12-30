package io.kommunicate.devkit.sync

import io.kommunicate.commons.json.JsonMarker
import io.kommunicate.devkit.feed.ChannelFeed

data class SyncChannelInfoFeed(
    var status: String? = null,
    var generatedAt: String? = null,
    var response: ChannelFeed? = null // Changed from groupPxys to ChannelFeed
) : JsonMarker() {

    val isSuccess: Boolean
        get() = SUCCESS == status

    companion object {
        private const val SUCCESS = "success"
    }
}
