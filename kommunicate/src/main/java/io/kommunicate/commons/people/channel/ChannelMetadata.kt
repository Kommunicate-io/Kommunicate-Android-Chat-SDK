package io.kommunicate.commons.people.channel

import io.kommunicate.commons.json.JsonMarker

/**
 * Created by sunil on 3/9/16.
 */
data class ChannelMetadata(
    var createGroupMessage: String? = null,
    var removeMemberMessage: String? = null,
    var addMemberMessage: String? = null,
    var JoinMemberMessage: String? = null,
    var groupNameChangeMessage: String? = null,
    var groupIconChangeMessage: String? = null,
    var groupLeftMessage: String? = null,
    var deletedGroupMessage: String? = null,
    @get:JvmName("isHideMetaDataNotification")
    var hideMetaDataNotification: Boolean = false,
    private var alertMetaDataNotfication: Boolean = false,
    @get:JvmName("isDefaultMute")
    var defaultMute: Boolean = false,
    @get:JvmName("isContextBasedChat")
    var contextBasedChat: Boolean = false
) : JsonMarker() {

    private fun buildEmptyMetadata() {
        createGroupMessage = ""
        removeMemberMessage = ""
        addMemberMessage = ""
        JoinMemberMessage = ""
        groupIconChangeMessage = ""
        groupNameChangeMessage = ""
        groupLeftMessage = ""
        deletedGroupMessage = ""
    }

    fun hideAllMetadataMessages() {
        buildEmptyMetadata()
        hideMetaDataNotification = true
        alertMetaDataNotfication = false
    }

    fun isAlertMetaDataNotfication(): Boolean = alertMetaDataNotfication

    fun setAlertMetaDataNotfication(alertMetaDataNotfication: Boolean) {
        if (!alertMetaDataNotfication) {
            buildEmptyMetadata()
        }
        this.alertMetaDataNotfication = alertMetaDataNotfication
    }

    fun getMetadata(): Map<String, String?> {
        val metadata = HashMap<String, String?>()
        metadata[CREATE_GROUP_MESSAGE] = createGroupMessage
        metadata[ADD_MEMBER_MESSAGE] = addMemberMessage
        metadata[GROUP_NAME_CHANGE_MESSAGE] = groupNameChangeMessage
        metadata[GROUP_ICON_CHANGE_MESSAGE] = groupIconChangeMessage
        metadata[GROUP_LEFT_MESSAGE] = groupLeftMessage
        metadata[JOIN_MEMBER_MESSAGE] = JoinMemberMessage
        metadata[DELETED_GROUP_MESSAGE] = deletedGroupMessage
        metadata[REMOVE_MEMBER_MESSAGE] = removeMemberMessage
        metadata[HIDE_METADATA_NOTIFICATION] = hideMetaDataNotification.toString()
        metadata[ALERT_METADATA_NOTIFICATION] = alertMetaDataNotfication.toString()
        metadata[MUTE] = defaultMute.toString()
        return metadata
    }

    companion object {
        const val CREATE_GROUP_MESSAGE = "CREATE_GROUP_MESSAGE"
        const val REMOVE_MEMBER_MESSAGE = "REMOVE_MEMBER_MESSAGE"
        const val ADD_MEMBER_MESSAGE = "ADD_MEMBER_MESSAGE"
        const val JOIN_MEMBER_MESSAGE = "JOIN_MEMBER_MESSAGE"
        const val GROUP_NAME_CHANGE_MESSAGE = "GROUP_NAME_CHANGE_MESSAGE"
        const val GROUP_ICON_CHANGE_MESSAGE = "GROUP_ICON_CHANGE_MESSAGE"
        const val GROUP_LEFT_MESSAGE = "GROUP_LEFT_MESSAGE"
        const val DELETED_GROUP_MESSAGE = "DELETED_GROUP_MESSAGE"
        const val HIDE_METADATA_NOTIFICATION = "HIDE"
        const val ALERT_METADATA_NOTIFICATION = "ALERT"
        const val MUTE = "MUTE"
        const val AL_CONTEXT_BASED_CHAT = "AL_CONTEXT_BASED_CHAT"
        const val AL_CHANNEL_ACTION = "action"
        const val ADMIN_NAME = ":adminName"
        const val GROUP_NAME = ":groupName"
        const val USER_NAME = ":userName"
    }
}
