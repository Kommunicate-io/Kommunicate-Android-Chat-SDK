package io.kommunicate.commons.people.channel

import android.os.Parcel
import android.os.Parcelable
import io.kommunicate.commons.json.JsonMarker

/**
 * Created by sunil on 5/1/16.
 */
data class Conversation(
    var id: Int? = null,
    var topicId: String? = null,
    var topicDetail: String? = null,
    var userId: String? = null,
    var supportIds: List<String>? = null,
    @get:JvmName("isCreated")
    var created: Boolean = false,
    @get:JvmName("isClosed")
    var closed: Boolean = false,
    var senderUserName: String? = null,
    var applicationKey: String? = null,
    var groupId: Int? = null,
    private var fallBackTemplatesList: ArrayList<Any?>? = null,
    var topicLocalImageUri: String? = null
) : JsonMarker(), Parcelable {

    private constructor(parcel: Parcel) : this(
        parcel.readValue(Int::class.java.classLoader) as Int?,
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.createStringArrayList(),
        parcel.readByte() != 0.toByte(),
        parcel.readByte() != 0.toByte(),
        parcel.readString(),
        parcel.readString(),
        parcel.readValue(Int::class.java.classLoader) as Int?,
        parcel.readArrayList(Conversation::class.java.classLoader) as ArrayList<Any?>?,
        parcel.readString()
    )

    override fun writeToParcel(dest: Parcel, flags: Int) {
        dest.writeValue(id)
        dest.writeString(topicId)
        dest.writeString(topicDetail)
        dest.writeString(userId)
        dest.writeStringList(supportIds)
        dest.writeByte(if (created) 1 else 0)
        dest.writeByte(if (closed) 1 else 0)
        dest.writeString(senderUserName)
        dest.writeString(applicationKey)
        dest.writeValue(groupId)
        dest.writeList(fallBackTemplatesList)
        dest.writeString(topicLocalImageUri)
    }

    override fun describeContents(): Int = 0

    fun setSenderSmsFormat(userId: String?, format: String?) {
        setSmsFormat(userId, format)
    }

    fun setReceiverSmsFormat(userId: String?, format: String?) {
        setSmsFormat(userId, format)
    }

    fun setSmsFormat(userId: String?, smsFormat: String?) {
        val templates = fallBackTemplatesList ?: ArrayList<Any?>().also { fallBackTemplatesList = it }
        val map = HashMap<String, String?>()
        map[USER_ID_KEY] = userId
        map[FALL_BACK_TEMPLATE_KEY] = smsFormat
        templates.add(map)
    }

    companion object {
        const val USER_ID_KEY = "userId"
        const val FALL_BACK_TEMPLATE_KEY = "fallBackTemplate"

        @JvmField
        val CREATOR: Parcelable.Creator<Conversation> = object : Parcelable.Creator<Conversation> {
            override fun createFromParcel(parcel: Parcel): Conversation = Conversation(parcel)

            override fun newArray(size: Int): Array<Conversation?> = arrayOfNulls(size)
        }
    }
}
