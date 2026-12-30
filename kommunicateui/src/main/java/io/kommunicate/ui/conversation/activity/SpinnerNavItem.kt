package io.kommunicate.ui.conversation.activity

import io.kommunicate.commons.people.contact.Contact

/**
 * Created by devashish on 23/2/14.
 */
data class SpinnerNavItem(
    var contact: Contact?,
    var contactNumber: String?,
    val type: String?,
    val icon: Int
)
