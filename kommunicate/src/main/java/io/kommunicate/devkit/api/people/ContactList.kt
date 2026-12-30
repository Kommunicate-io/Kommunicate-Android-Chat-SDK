package io.kommunicate.devkit.api.people

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import io.kommunicate.commons.people.contact.Contact

data class ContactList(
    @Expose
    @SerializedName("contactList")
    var contacts: List<Contact>? = null
)
