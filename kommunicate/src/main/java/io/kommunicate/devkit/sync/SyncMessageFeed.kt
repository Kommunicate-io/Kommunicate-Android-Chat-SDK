package io.kommunicate.devkit.sync

/**
 * Created by devashish on 15/1/15.
 */

import io.kommunicate.commons.json.JsonMarker
import io.kommunicate.devkit.api.conversation.Message

/**
 * @author devashish
 */
data class SyncMessageFeed(
    var lastSyncTime: Long? = null,
    var currentSyncTime: Long? = null,
    var messages: List<Message>? = null,
    @get:JvmName("isRegIdInvalid")
    var regIdInvalid: Boolean = false,
    var deliveredMessageKeys: List<String>? = null
) : JsonMarker()
