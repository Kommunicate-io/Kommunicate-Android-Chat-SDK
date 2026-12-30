package io.kommunicate.devkit.feed

import io.kommunicate.commons.json.JsonMarker

/**
 * Created by sunil on 11/3/16.
 */
data class ChannelName(
    var newName: String?,
    var groupId: Int?
) : JsonMarker()
