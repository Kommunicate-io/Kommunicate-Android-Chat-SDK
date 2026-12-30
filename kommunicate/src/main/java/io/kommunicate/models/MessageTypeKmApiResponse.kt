package io.kommunicate.models

import io.kommunicate.commons.json.JsonMarker

data class MessageTypeKmApiResponse<T>(
    var message: String? = null,
    var data: T? = null
) : JsonMarker()
