package io.kommunicate.devkit.feed

import io.kommunicate.commons.json.JsonMarker
import io.kommunicate.devkit.api.account.user.UserDetail

/**
 * Created by sunil on 28/4/16.
 */
data class RegisteredUsersApiResponse(
    var users: Set<UserDetail>? = null,
    var lastFetchTime: Long = 0,
    var totalUnreadCount: Int? = null
) : JsonMarker()
