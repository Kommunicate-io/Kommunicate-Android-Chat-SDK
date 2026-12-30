package io.kommunicate.devkit.feed

import io.kommunicate.commons.json.JsonMarker
import io.kommunicate.devkit.sync.SyncUserBlockListFeed

/**
 * Created by sunil on 17/3/16.
 */
data class SyncBlockUserApiResponse(
    var status: String? = null,
    var generatedAt: String? = null,
    var response: SyncUserBlockListFeed? = null
) : JsonMarker() {

    fun isSuccess(): Boolean = SUCCESS == status

    companion object {
        const val SUCCESS = "success"
    }
}
