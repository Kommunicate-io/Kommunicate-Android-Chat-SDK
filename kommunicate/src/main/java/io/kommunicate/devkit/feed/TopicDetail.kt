package io.kommunicate.devkit.feed

import android.os.Parcel
import android.os.Parcelable
import io.kommunicate.commons.json.GsonUtils
import io.kommunicate.commons.json.JsonParcelableMarker

/**
 * Created by sunil on 19/2/16.
 */
data class TopicDetail(
    var title: String? = null,
    var subtitle: String? = null,
    var link: String? = null,
    var key1: String? = null,
    var value1: String? = null,
    var key2: String? = null,
    var value2: String? = null
) : JsonParcelableMarker() {

    private constructor(parcel: Parcel) : this(
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString()
    )

    override fun describeContents(): Int = 0

    override fun writeToParcel(dest: Parcel, flags: Int) {
        dest.writeString(title)
        dest.writeString(subtitle)
        dest.writeString(link)
        dest.writeString(key1)
        dest.writeString(value1)
        dest.writeString(key2)
        dest.writeString(value2)
    }

    fun getJson(): String? = GsonUtils.getJsonFromObject(this, TopicDetail::class.java)

    companion object {
        @JvmField
        val CREATOR: Parcelable.Creator<TopicDetail> = object : Parcelable.Creator<TopicDetail> {
            override fun createFromParcel(parcel: Parcel): TopicDetail = TopicDetail(parcel)

            override fun newArray(size: Int): Array<TopicDetail?> = arrayOfNulls(size)
        }
    }
}
