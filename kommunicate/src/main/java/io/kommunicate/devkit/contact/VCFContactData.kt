package io.kommunicate.devkit.contact

import android.graphics.Bitmap

/**
 * Created by devashish on 09/03/16.
 */
data class VCFContactData(
    var name: String? = null,
    var email: String? = null,
    var profilePic: Bitmap? = null,
    var telephoneNumber: String? = null
) {

    val isValid: Boolean
        get() = name != null && (telephoneNumber != null || email != null)
}
