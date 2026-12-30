package io.kommunicate.devkit.sync

import io.kommunicate.commons.json.JsonMarker
import io.kommunicate.devkit.api.conversation.Message

data class SmsSyncRequest(
    var smsList: List<Message>? = null
) : JsonMarker()
