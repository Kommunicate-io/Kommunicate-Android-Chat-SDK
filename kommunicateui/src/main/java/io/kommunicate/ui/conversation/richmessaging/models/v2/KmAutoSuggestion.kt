package io.kommunicate.ui.conversation.richmessaging.models.v2

import android.text.TextUtils
import io.kommunicate.commons.json.GsonUtils
import io.kommunicate.devkit.api.conversation.Message

data class KmAutoSuggestion(
    var placeholder: String? = null,
    var source: Any? = null
) {

    data class Source(
        var searchKey: String? = null,
        var message: String? = null,
        var url: String? = null,
        var headers: Map<String, String>? = null
    )

    companion object {
        @JvmStatic
        fun parseAutoSuggestion(message: Message): KmAutoSuggestion? {
            if (!TextUtils.isEmpty(message.metadata[Message.AUTO_SUGGESTION_TYPE_MESSAGE])) {
                return GsonUtils.getObjectFromJson(message.metadata[Message.AUTO_SUGGESTION_TYPE_MESSAGE], KmAutoSuggestion::class.java)
            }
            return null
        }
    }
}
