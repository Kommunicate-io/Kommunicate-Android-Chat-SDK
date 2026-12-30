package io.kommunicate.devkit.feed

import io.kommunicate.commons.json.JsonMarker
import io.kommunicate.commons.people.channel.Conversation

/**
 * Created by ninu on 27/04/17.
 */
data class ConversationFeed(
    var status: String? = null,
    var generatedAt: String? = null,
    private var response: Conversation? = null,
    var errorResponse: List<ErrorResponseFeed>? = null
) : JsonMarker() {

    val isSuccess: Boolean
        get() = SUCCESS == status

    fun getResponse(): Any? = response

    fun setResponse(response: Conversation?) {
        this.response = response
    }

    companion object {
        private const val SUCCESS = "success"
    }
}
