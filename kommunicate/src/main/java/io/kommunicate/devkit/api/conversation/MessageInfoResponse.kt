package io.kommunicate.devkit.api.conversation

import com.google.gson.annotations.SerializedName
import io.kommunicate.commons.json.JsonMarker

/**
 * Created by devashish on 28/03/16.
 */
data class MessageInfoResponse(
    @SerializedName("response")
    var messageInfoList: List<MessageInfo>? = null
) : JsonMarker() {

    val deliverdToUserList: List<MessageInfo>?
        get() = messageInfoList?.filter { it.isDelivered }

    val readByUserList: List<MessageInfo>?
        get() = messageInfoList?.filter { it.isRead }
}
