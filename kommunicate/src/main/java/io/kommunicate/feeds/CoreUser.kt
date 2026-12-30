package io.kommunicate.feeds

import annotations.CleanUpRequired
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

@Deprecated("")
@CleanUpRequired(reason = "Not used anywhere")
data class CoreUser(
    @SerializedName("message")
    @Expose
    var message: String? = null,
    @SerializedName("userKey")
    @Expose
    var userKey: String? = null,
    @SerializedName("deviceKey")
    @Expose
    var deviceKey: String? = null,
    @SerializedName("userId")
    @Expose
    var userId: String? = null,
    @SerializedName("email")
    @Expose
    var email: String? = null,
    @SerializedName("displayName")
    @Expose
    var displayName: String? = null,
    @SerializedName("imageLink")
    @Expose
    var imageLink: String? = null,
    @SerializedName("lastSyncTime")
    @Expose
    var lastSyncTime: Int? = null,
    @SerializedName("currentTimeStamp")
    @Expose
    var currentTimeStamp: Int? = null,
    @SerializedName("deactivate")
    @Expose
    var deactivate: Boolean? = null,
    @SerializedName("brokerUrl")
    @Expose
    var brokerUrl: String? = null,
    @SerializedName("pricingPackage")
    @Expose
    var pricingPackage: Int? = null,
    @SerializedName("totalUnreadCount")
    @Expose
    var totalUnreadCount: Int? = null,
    @SerializedName("roleType")
    @Expose
    var roleType: Int? = null,
    @SerializedName("metadata")
    @Expose
    var metadata: Metadata? = null,
    @SerializedName("newUser")
    @Expose
    var newUser: Boolean? = null
)
