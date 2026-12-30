package io.kommunicate.devkit.api.conversation

import io.kommunicate.commons.json.JsonMarker
import io.kommunicate.devkit.api.account.user.UserDetail
import io.kommunicate.devkit.feed.ChannelFeed

data class ConversationResponse(
    val message: Array<Message>? = null,
    val groupFeeds: Array<ChannelFeed>? = null,
    val userDetails: Array<UserDetail>? = null
) : JsonMarker()
