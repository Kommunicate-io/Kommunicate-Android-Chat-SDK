package io.kommunicate.devkit.feed

import io.kommunicate.commons.json.JsonMarker

/**
 * Created by sunil on 28/11/15.
 */
data class MqttMessageResponse(
    var id: String? = null,
    var type: String? = null,
    var message: Any? = null,
    @get:JvmName("isNotifyUser")
    var notifyUser: Boolean = false
) : JsonMarker()
