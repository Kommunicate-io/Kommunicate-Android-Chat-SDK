package io.kommunicate.devkit.feed

import io.kommunicate.commons.json.JsonMarker
import io.kommunicate.devkit.api.conversation.Message

/**
 * Created by sunil on 30/12/15.
 */
data class GcmMessageResponse(
    var id: String? = null,
    var type: String? = null,
    var message: Message? = null,
    @get:JvmName("isNotifyUser")
    var notifyUser: Boolean = false
) : JsonMarker()
