package io.kommunicate.devkit.api.conversation

/**
 * Created by devashish on 28/03/16.
 */

import io.kommunicate.commons.json.JsonMarker

data class MessageInfo(
    var userId: String? = null,
    var status: Short? = null
) : JsonMarker() {

    val isRead: Boolean
        get() = Message.Status.READ.value == status || Message.Status.DELIVERED_AND_READ.value == status

    val isDelivered: Boolean
        get() = Message.Status.DELIVERED.value == status
}
