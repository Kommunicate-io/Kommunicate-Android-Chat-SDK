package io.kommunicate.ui.conversation.richmessaging.models

import io.kommunicate.commons.json.JsonMarker

/**
 * Created by ashish on 05/03/18.
 */
data class KmGuestCountModel(
    var NoOfAdults: String? = "1",
    var NoOfChild: String? = "0",
    var ChildAge: List<Int>? = ArrayList()
) : JsonMarker()
