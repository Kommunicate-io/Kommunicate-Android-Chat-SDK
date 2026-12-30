package io.kommunicate.devkit.sync

import io.kommunicate.commons.json.JsonMarker

/**
 * Created by sunil on 17/3/16.
 */
data class SyncUserBlockListFeed(
    var blockedByUserList: List<SyncUserBlockFeed>? = null,
    var blockedToUserList: List<SyncUserBlockFeed>? = null
) : JsonMarker()
