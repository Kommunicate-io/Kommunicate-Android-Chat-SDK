package io.kommunicate.devkit.feed

import io.kommunicate.commons.json.JsonMarker

/**
 * Created by sunil on 19/9/16.
 */
data class InstantMessageResponse(
    var id: String? = null,
    var type: String? = null,
    var message: String? = null,
    @get:JvmName("isNotifyUser")
    var notifyUser: Boolean = false,
    @get:JvmName("isSendAlert")
    val sendAlert: Boolean = false
) : JsonMarker()
