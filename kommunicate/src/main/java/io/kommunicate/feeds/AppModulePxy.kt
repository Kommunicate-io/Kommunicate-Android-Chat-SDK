package io.kommunicate.feeds

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AppModulePxy(
    @SerializedName("id")
    @Expose
    var id: Long? = null,
    @SerializedName("applicationId")
    @Expose
    var applicationId: String? = null,
    @SerializedName("name")
    @Expose
    var name: String? = null,
    @SerializedName("createdAt")
    @Expose
    var createdAt: String? = null
)
