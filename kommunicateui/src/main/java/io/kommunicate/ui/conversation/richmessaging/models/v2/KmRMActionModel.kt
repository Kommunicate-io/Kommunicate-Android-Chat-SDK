package io.kommunicate.ui.conversation.richmessaging.models.v2

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import io.kommunicate.commons.json.GsonUtils
import io.kommunicate.commons.json.JsonMarker

data class KmRMActionModel<T>(
    var name: String? = null,
    var type: String? = null,
    var action: T? = null,
    @JvmField
    var label: String? = null,
    var postBackToKommunicate: String? = null,
    var message: String? = null,
    var requestType: String? = null,
    var formAction: String? = null
) : JsonMarker() {

    fun getLabel(): String? = label

    fun setLabel(label: String?) {
        this.label = label
    }

    fun getDialogFlowAction(): SubmitButton? {
        return Gson().fromJson(GsonUtils.getJsonFromObject(this, this.javaClass), object : TypeToken<SubmitButton>() {}.type)
    }

    enum class Type(val value: String) {
        SUBMIT("submit"), LINK("link"), SUGGESTED_REPLY("suggestedReply")
    }

    data class SubmitButton(
        var message: String? = null,
        var formData: Map<String, String>? = null,
        var formAction: String? = null,
        var requestType: String? = null,
        var postFormDataAsMessage: String? = null,
        var addFormLabelInMessage: String? = "true",
        val postBackToKommunicate: String? = null,
        var metadata: Map<String, Any>? = null,
        var replyMetadata: Map<String, Any>? = null,
        @JvmField
        var label: String? = null,
        @JvmField
        var type: String? = null
    ) : JsonMarker() {

        fun getLabel(): String? = label

        fun setLabel(label: String?) {
            this.label = label
        }

        fun getType(): String? = type

        fun setType(type: String?) {
            this.type = type
        }

        companion object {
            const val KM_POST_DATA_TO_BOT_PLATFORM = "postBackToBotPlatform"
        }
    }
}
