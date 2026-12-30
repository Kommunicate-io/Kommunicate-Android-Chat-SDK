package io.kommunicate.feeds

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AdminUser(
    @SerializedName("id")
    @Expose
    var id: String? = null,
    @SerializedName("userId")
    @Expose
    var userId: String? = null,
    @SerializedName("email")
    @Expose
    var email: String? = null,
    @SerializedName("emailVerified")
    @Expose
    var emailVerified: Boolean? = null,
    @SerializedName("appVersionCode")
    @Expose
    var appVersionCode: Int? = null,
    @SerializedName("deviceType")
    @Expose
    var deviceType: Int? = null,
    @SerializedName("notificationMode")
    @Expose
    var notificationMode: Int? = null,
    @SerializedName("unreadCountType")
    @Expose
    var unreadCountType: Int? = null,
    @SerializedName("displayName")
    @Expose
    var displayName: String? = null,
    @SerializedName("state")
    @Expose
    var state: Int? = null,
    @SerializedName("totalUnreadCount")
    @Expose
    var totalUnreadCount: Int? = null,
    @SerializedName("resetUserStatus")
    @Expose
    var resetUserStatus: Boolean? = null,
    @SerializedName("chatNotificationMailSent")
    @Expose
    var chatNotificationMailSent: Boolean? = null,
    @SerializedName("enableEncryption")
    @Expose
    var enableEncryption: Boolean? = null,
    @SerializedName("metadata")
    @Expose
    var metadata: Metadata_? = null
)
