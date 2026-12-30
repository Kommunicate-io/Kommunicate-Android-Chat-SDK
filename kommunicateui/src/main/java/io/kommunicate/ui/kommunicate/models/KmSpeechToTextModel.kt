package io.kommunicate.ui.kommunicate.models

import io.kommunicate.commons.json.JsonMarker

data class KmSpeechToTextModel(
    var code: String?,
    var name: String?,
    var messageToSend: String?,
    @get:JvmName("isSendMessageOnClick")
    var sendMessageOnClick: Boolean
) : JsonMarker() {

    constructor(code: String?, name: String?) : this(code, name, null, false)
}
