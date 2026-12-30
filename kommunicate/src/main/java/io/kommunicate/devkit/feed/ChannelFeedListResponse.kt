package io.kommunicate.devkit.feed

import io.kommunicate.commons.json.JsonMarker

/**
 * Created by reytum on 22/6/17.
 */
data class ChannelFeedListResponse(
    var status: String? = null,
    var generatedAt: String? = null,
    var response: List<ChannelFeed>? = null,
    var errorResponse: List<ErrorResponseFeed>? = null
) : JsonMarker() {

    companion object {
        const val SUCCESS = "success"
    }
}
