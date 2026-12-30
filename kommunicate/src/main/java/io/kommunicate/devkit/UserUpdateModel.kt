package io.kommunicate.devkit

import io.kommunicate.commons.json.JsonMarker

data class UserUpdateModel(
    var displayName: String? = null,
    var imageLink: String? = null,
    var statusMessage: String? = null,
    var phoneNumber: String? = null,
    var email: String? = null,
    var metadata: Map<String, String>? = null
) : JsonMarker()
