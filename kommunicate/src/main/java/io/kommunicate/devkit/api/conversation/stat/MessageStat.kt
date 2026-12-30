package io.kommunicate.devkit.api.conversation.stat

import com.google.gson.annotations.SerializedName
import java.io.Serializable

/**
 * Created by devashish on 26/8/14.
 */
data class MessageStat(
    @SerializedName("stat")
    @set:JvmName("setStat")
    var statList: List<Stat>? = null
) : Serializable
