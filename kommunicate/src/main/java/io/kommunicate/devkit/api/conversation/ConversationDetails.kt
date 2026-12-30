package io.kommunicate.devkit.api.conversation

import io.kommunicate.commons.people.channel.Channel
import io.kommunicate.commons.people.contact.Contact

data class ConversationDetails(
    var channel: Channel? = null,
    var contact: Contact? = null,
    var message: Message? = null,
    var unreadCount: Int = 0
)
