package io.kommunicate.devkit.feed

import io.kommunicate.commons.json.JsonMarker

/**
 * Created by sunil on 22/10/15.
 */
data class MessageResponse(
    var messageKey: String? = null,
    @get:JvmName("getCreatedAtTime")
    @set:JvmName("setCreatedAtTime")
    var createdAt: String? = null,
    var conversationId: Int? = null
) : JsonMarker()
