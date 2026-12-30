package io.kommunicate.users

import io.kommunicate.commons.json.JsonMarker
import io.kommunicate.commons.people.channel.Channel
import io.kommunicate.devkit.api.account.user.UserDetail
import java.io.Serializable

/**
 * Created by ashish on 31/01/18.
 */
data class KmUserDetailResponse(
    var users: List<UserDetail>? = null,
    var groups: List<Channel>? = null,
    var devices: List<String>? = null,
    private var lastFetchTime: Long? = null,
    var lastFetchIndex: Int = 0,
    var totalUnreadCount: Int = 0
) : JsonMarker(), Serializable {

    fun getLastFetchTime(): Long = lastFetchTime!!

    fun setLastFetchTime(lastFetchTime: Long) {
        this.lastFetchTime = lastFetchTime
    }
}
