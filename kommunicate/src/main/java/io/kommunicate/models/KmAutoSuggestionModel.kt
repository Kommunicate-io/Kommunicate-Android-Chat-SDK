package io.kommunicate.models

import io.kommunicate.commons.json.JsonMarker

data class KmAutoSuggestionModel(
    var name: String? = null,
    var type: String? = null,
    var category: String? = null,
    var content: String? = null,
    @get:JvmName("isDeleted")
    var deleted: Boolean = false,
    @get:JvmName("getCreatedAt")
    @set:JvmName("setCreatedAt")
    var created_at: Long = 0,
    @get:JvmName("getUpdatedAt")
    @set:JvmName("setUpdatedAt")
    var updated_at: Long = 0,
    var userName: String? = null,
    var id: Long = 0,
    @get:JvmName("isSupportsRichMessage")
    var supportsRichMessage: Boolean = false
) : JsonMarker()
