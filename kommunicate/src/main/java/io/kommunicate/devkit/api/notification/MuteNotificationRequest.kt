package io.kommunicate.devkit.api.notification

import android.text.TextUtils
import com.google.gson.annotations.SerializedName
import io.kommunicate.commons.json.JsonMarker

/**
 * Created by Adarsh on 12/30/16.
 */
data class MuteNotificationRequest(
    var userId: String?,
    @SerializedName("id")
    @get:JvmName("getId")
    @set:JvmName("setId")
    var groupId: Int?,            //Group unique identifier
    var clientGroupId: String?,        //	Client Group unique identifier
    var notificationAfterTime: Long? //Time Interval for which notification has be be disabled
) : JsonMarker() {

    constructor(clientGroupId: String?, notificationAfterTime: Long?) :
            this(null, null, clientGroupId, notificationAfterTime)

    constructor(groupId: Int?, notificationAfterTime: Long?) :
            this(null, groupId, null, notificationAfterTime)

    constructor(notificationAfterTime: Long?, userId: String?) :
            this(userId, null, null, notificationAfterTime)

    val isRequestValid: Boolean
        get() = !((notificationAfterTime.let { it == null || it <= 0 }) ||
                (TextUtils.isEmpty(userId) && TextUtils.isEmpty(clientGroupId) && groupId == null))
}
