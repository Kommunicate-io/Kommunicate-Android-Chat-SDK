package io.kommunicate.ui.conversation.richmessaging.models.v2

import android.text.TextUtils
import io.kommunicate.commons.json.GsonUtils
import io.kommunicate.commons.json.JsonMarker
import io.kommunicate.devkit.api.conversation.Message

data class KmCustomInputModel(
    val templateId: Short = 0,
    val KM_FIELD: KmField? = null,
    val replyMetadata: Map<String, String>? = null
) {

    data class KmField(
        val label: String? = null,
        val field: String? = null,
        val fieldType: String? = null,
        val placeholder: String? = null,
        val action: Map<String, Any>? = null,
        val validation: Validation? = null
    )

    data class Validation(
        var regex: String? = null,
        var errorText: String? = null
    ) : JsonMarker()

    companion object {
        const val EMAIL = "EMAIL"
        const val NAME = "NAME"
        const val PHONE_NUMBER = "PHONE_NUMBER"
        const val UpdateUserDetails = "updateUserDetails"

        @JvmStatic
        fun parseCustomInputModel(message: Message): KmCustomInputModel? {
            if (!TextUtils.isEmpty(message.metadata[Message.KM_FIELD])) {
                return GsonUtils.getObjectFromJson(message.metadata.toString(), KmCustomInputModel::class.java)
            }
            return null
        }
    }
}
