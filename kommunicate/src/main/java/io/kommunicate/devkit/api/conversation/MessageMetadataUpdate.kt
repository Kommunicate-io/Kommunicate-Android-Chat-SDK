package io.kommunicate.devkit.api.conversation

/**
 * Created by reytum on 17/11/17.
 */
data class MessageMetadataUpdate(
    var key: String? = null,
    var metadata: Map<String, String>? = null
)
