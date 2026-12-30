package io.kommunicate.devkit.sync

import io.kommunicate.commons.json.JsonMarker
import io.kommunicate.devkit.api.account.user.UserDetail

/**
 * Created by sunil on 19/12/15.
 */
data class SyncUserDetailsResponse(
    var status: String? = null,
    var generatedAt: String? = null,
    var response: List<UserDetail>? = null
) : JsonMarker()
