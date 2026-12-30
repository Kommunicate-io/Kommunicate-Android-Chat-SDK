package io.kommunicate.devkit.api.notification

/**
 * Created by devashish on 12/11/14.
 */
data class MessageDeleteContent(
    var deleteKeyStrings: List<String>? = null,
    var contactNumber: String? = null
)
