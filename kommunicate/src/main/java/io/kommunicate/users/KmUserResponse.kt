package io.kommunicate.users

import io.kommunicate.devkit.feed.ErrorResponseFeed

/**
 * Created by ashish on 30/01/18.
 */
data class KmUserResponse(
    var contactList: List<KmContact>? = null,
    var errorList: List<ErrorResponseFeed>? = null,
    var exception: Exception? = null,
    var isSuccess: Boolean = false
)
