package io.kommunicate.commons.people.channel

import android.os.Parcel
import android.os.Parcelable
import io.kommunicate.commons.json.JsonMarker

/**
 * Created by sunil on 28/12/15.
 */
data class ChannelUserMapper(
    var key: Int? = null,
    var userKey: String? = null,
    var status: Short = 0,
    var unreadCount: Int = 0,
    private var role: Int? = null,
    var parentKey: Int? = null
) : JsonMarker(), Parcelable {

    private constructor(parcel: Parcel) : this(
        parcel.readValue(Int::class.java.classLoader) as Int?,
        parcel.readString(),
        parcel.readInt().toShort(),
        parcel.readInt(),
        parcel.readValue(Int::class.java.classLoader) as Int?,
        parcel.readValue(Int::class.java.classLoader) as Int?
    )

    override fun writeToParcel(dest: Parcel, flags: Int) {
        dest.writeValue(key)
        dest.writeString(userKey)
        dest.writeInt(status.toInt())
        dest.writeInt(unreadCount)
        dest.writeValue(role)
        dest.writeValue(parentKey)
    }

    override fun describeContents(): Int = 0

    constructor(key: Int?, userKey: String?, unreadCount: Int) : this(key, userKey, 0, unreadCount)

    constructor(key: Int?, userKey: String?) : this(key, userKey, 0, 0)

    fun getRole(): Int? = role ?: 0

    fun setRole(role: Int?) {
        this.role = role
    }

    enum class UserRole(val value: Int?) {
        ADMIN(1),
        MODERATOR(2),
        MEMBER(3)
    }

    companion object {
        @JvmField
        val CREATOR: Parcelable.Creator<ChannelUserMapper> = object : Parcelable.Creator<ChannelUserMapper> {
            override fun createFromParcel(parcel: Parcel): ChannelUserMapper = ChannelUserMapper(parcel)

            override fun newArray(size: Int): Array<ChannelUserMapper?> = arrayOfNulls(size)
        }
    }
}
