package io.kommunicate.devkit.api.account.user

import io.kommunicate.commons.json.JsonMarker

/**
 * Created by sunil on 24/11/15.
 */
data class UserDetail(
    var userId: String? = null,
    @get:JvmName("isConnected")
    var connected: Boolean = false,
    var displayName: String? = null,
    var lastSeenAtTime: Long? = null,
    var imageLink: String? = null,
    var unreadCount: Int? = null,
    var phoneNumber: String? = null,
    var statusMessage: String? = null,
    var userTypeId: Short? = null,
    var deletedAtTime: Long? = null,
    var notificationAfterTime: Long? = null,
    var lastMessageAtTime: Long? = null,
    @get:JvmName("getEmailId")
    @set:JvmName("setEmailId")
    var email: String? = null,
    var metadata: Map<String, String>? = null,
    var roleType: Short? = null,
    var status: String? = null
) : JsonMarker()
