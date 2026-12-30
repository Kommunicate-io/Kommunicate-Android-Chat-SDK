package io.kommunicate.devkit.sync

import io.kommunicate.commons.json.JsonMarker

/**
 * Created by sunil on 3/3/16.
 */
data class SyncUserBlockFeed(
    var blockedTo: String? = null,
    var blockedBy: String? = null,
    var userBlocked: Boolean? = null,
    var applicationKey: String? = null,
    var updatedAtTime: Long? = null,
    var createdAtTime: Long? = null
) : JsonMarker()
