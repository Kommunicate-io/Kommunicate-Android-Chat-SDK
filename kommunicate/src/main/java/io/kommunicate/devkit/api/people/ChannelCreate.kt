package io.kommunicate.devkit.api.people

import io.kommunicate.commons.json.JsonMarker

/**
 * Created by sunil on 29/1/16.
 */
data class ChannelCreate(
    var groupName: String?,
    var groupMemberList: List<String>?
) : JsonMarker()
