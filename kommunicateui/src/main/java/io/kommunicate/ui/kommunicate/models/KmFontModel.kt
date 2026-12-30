package io.kommunicate.ui.kommunicate.models

import io.kommunicate.commons.json.JsonMarker

data class KmFontModel(
    val messageTextFont: String? = null,
    val createdAtTimeFont: String? = null,
    val messageDisplayNameFont: String? = null,
    val toolbarTitleFont: String? = null,
    val toolbarSubtitleFont: String? = null,
    val messageEditTextFont: String? = null
) : JsonMarker()
