package io.kommunicate.devkit.feed

import io.kommunicate.commons.json.JsonMarker

/**
 * Created by sunil on 1/12/16.
 */
data class ChannelUsersFeed(
    var userId: String? = null,
    var parentGroupKey: Int? = null,
    private var role: Int? = null
) : JsonMarker() {

    fun getRole(): Int? = role ?: 0

    fun setRole(role: Int?) {
        this.role = role
    }
}
