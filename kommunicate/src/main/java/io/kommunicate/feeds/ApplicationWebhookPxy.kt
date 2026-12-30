package io.kommunicate.feeds

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class ApplicationWebhookPxy(
    @SerializedName("key")
    @Expose
    var key: Int? = null,
    @SerializedName("type")
    @Expose
    var type: Int? = null,
    @SerializedName("url")
    @Expose
    var url: String? = null,
    @SerializedName("applicationId")
    @Expose
    var applicationId: String? = null,
    @SerializedName("notifyVia")
    @Expose
    var notifyVia: Long? = null,
    @SerializedName("fallbackTime")
    @Expose
    var fallbackTime: Long? = null,
    @SerializedName("createdAt")
    @Expose
    var createdAt: Long? = null,
    @SerializedName("updatedAt")
    @Expose
    var updatedAt: Long? = null
)
