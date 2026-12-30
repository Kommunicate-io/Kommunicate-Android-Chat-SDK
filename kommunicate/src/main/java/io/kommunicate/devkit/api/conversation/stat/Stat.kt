package io.kommunicate.devkit.api.conversation.stat

import io.kommunicate.devkit.api.conversation.Message
import java.io.Serializable

/**
 * Created by devashish on 26/8/14.
 */
data class Stat(
    var sourceId: Short? = Message.Source.DEVICE_NATIVE_APP.value,
    var smsTypeId: Short? = null,
    var normalSmsCount: Int = 0,
    var selfDestructSmsCount: Int = 0
) : Serializable
