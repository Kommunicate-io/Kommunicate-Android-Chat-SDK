package io.kommunicate.devkit

import io.kommunicate.commons.json.JsonMarker
import io.kommunicate.devkit.feed.ChannelFeed

/**
 * Created by sunil on 12/1/16.
 */
data class MultipleChannelFeedApiResponse(
    var status: String? = null,
    var generatedAt: String? = null,
    var response: List<ChannelFeed>? = null
) : JsonMarker() {

    val isSuccess: Boolean
        get() = SUCCESS == status

    companion object {
        private const val SUCCESS = "success"
    }
}
