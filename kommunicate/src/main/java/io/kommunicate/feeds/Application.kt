package io.kommunicate.feeds

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class Application(
    @SerializedName("key")
    @Expose
    var key: String? = null,
    @SerializedName("applicationId")
    @Expose
    var applicationId: String? = null,
    @SerializedName("name")
    @Expose
    var name: String? = null,
    @SerializedName("adminUser")
    @Expose
    var adminUser: AdminUser? = null,
    @SerializedName("pricingPackage")
    @Expose
    var pricingPackage: Int? = null,
    @SerializedName("createdAtTime")
    @Expose
    var createdAtTime: Long? = null,
    @SerializedName("secretKey")
    @Expose
    var secretKey: String? = null,
    @SerializedName("websiteUrl")
    @Expose
    var websiteUrl: String? = null,
    @SerializedName("expectedReleaseDateTime")
    @Expose
    var expectedReleaseDateTime: Long? = null,
    @SerializedName("validUptoTime")
    @Expose
    var validUptoTime: Long? = null,
    @SerializedName("defaultModuleName")
    @Expose
    var defaultModuleName: String? = null,
    @SerializedName("defaultModuleId")
    @Expose
    var defaultModuleId: Int? = null,
    @SerializedName("monthlySmsSent")
    @Expose
    var monthlySmsSent: Int? = null,
    @SerializedName("monthlyEmailSent")
    @Expose
    var monthlyEmailSent: Int? = null,
    @SerializedName("totalSmsSent")
    @Expose
    var totalSmsSent: Int? = null,
    @SerializedName("totalEmailSent")
    @Expose
    var totalEmailSent: Int? = null,
    @SerializedName("smsCredits")
    @Expose
    var smsCredits: Int? = null,
    @SerializedName("encryptionEnabled")
    @Expose
    var encryptionEnabled: Boolean? = null,
    @SerializedName("expectedMAU")
    @Expose
    var expectedMAU: Int? = null,
    @SerializedName("broadcastGroupKey")
    @Expose
    var broadcastGroupKey: Int? = null,
    @SerializedName("groupUserLimit")
    @Expose
    var groupUserLimit: Int? = null,
    @SerializedName("appModulePxys")
    @Expose
    var appModulePxys: List<AppModulePxy>? = null,
    @SerializedName("applicationWebhookPxys")
    @Expose
    var applicationWebhookPxys: List<ApplicationWebhookPxy>? = null,
    @SerializedName("videoCallMinutes")
    @Expose
    var videoCallMinutes: Int? = null,
    @SerializedName("interestedIncareProgram")
    @Expose
    var interestedIncareProgram: Boolean? = null
)
