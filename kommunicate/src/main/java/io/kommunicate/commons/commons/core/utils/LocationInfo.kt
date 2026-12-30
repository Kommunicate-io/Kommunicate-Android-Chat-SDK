package io.kommunicate.commons.commons.core.utils

import io.kommunicate.commons.json.JsonMarker

data class LocationInfo(
    @JvmField var lat: Double,
    @JvmField var lon: Double
) : JsonMarker()
