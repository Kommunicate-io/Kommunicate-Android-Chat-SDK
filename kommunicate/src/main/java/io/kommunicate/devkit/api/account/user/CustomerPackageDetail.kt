package io.kommunicate.devkit.api.account.user

import io.kommunicate.commons.json.JsonMarker

/**
 * Created by Rahul-PC on 17-05-2017.
 */
data class CustomerPackageDetail(
    var applicationKey: String? = null,
    var packageName: String? = null,
    var bundleIdentifier: String? = null,
    var webInfo: String? = null
) : JsonMarker()
