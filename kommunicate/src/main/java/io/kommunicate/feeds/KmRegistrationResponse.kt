package io.kommunicate.feeds

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class KmRegistrationResponse(
    @SerializedName("code")
    @Expose
    var code: String? = null,
    @SerializedName("result")
    @Expose
    var result: Result? = null
)
