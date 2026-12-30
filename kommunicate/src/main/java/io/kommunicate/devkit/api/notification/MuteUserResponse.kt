package io.kommunicate.devkit.api.notification

/**
 * Created by reytum on 20/11/17.
 */
data class MuteUserResponse(
    var userId: String? = null,
    @get:JvmName("isConnected")
    var connected: Boolean = false,
    var unreadCount: Int = 0,
    var imageLink: String? = null,
    @get:JvmName("isDeactivated")
    var deactivated: Boolean = false,
    var connectedClientCount: Int = 0,
    @get:JvmName("isActive")
    var active: Boolean = false,
    var metadata: Map<String, String>? = null,
    var notificationAfterTime: Long? = null
)
