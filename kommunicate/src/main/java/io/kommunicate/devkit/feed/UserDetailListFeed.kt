package io.kommunicate.devkit.feed

import io.kommunicate.commons.json.JsonMarker

/**
 * Created by sunil on 13/6/16.
 */
data class UserDetailListFeed(
    var userIdList: List<String>? = null,
    var phoneNumberList: List<String>? = null,
    @get:JvmName("isContactSync")
    var contactSync: Boolean = false
) : JsonMarker()
