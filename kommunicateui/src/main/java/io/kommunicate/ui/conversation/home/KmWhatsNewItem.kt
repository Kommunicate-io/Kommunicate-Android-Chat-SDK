package io.kommunicate.ui.conversation.home

import io.kommunicate.commons.json.JsonMarker
import java.util.Collections

/**
 * A card of the News tab, read from the "whatsNewList" array of the settings file. The field names
 * match the "whatsNewList" option of the web widget.
 */
data class KmWhatsNewItem(
    val title: String? = null,
    /**
     * Small uppercase label shown under the title, for example a date or a category.
     */
    val meta: String? = null,
    val description: String? = null,
    /**
     * Only http, https and mailto links are opened.
     */
    val link: String? = null,
    val linkText: String? = null
) : JsonMarker() {

    companion object {
        /**
         * Cards shown when the settings file has no "whatsNewList". Same as the iOS SDK's defaults.
         */
        @JvmField
        val DEFAULT_LIST: List<KmWhatsNewItem> = Collections.unmodifiableList(listOf(
            KmWhatsNewItem(
                "October 2025 Product Release Notes",
                "October 2025",
                "2FA, bulk delete, search URLs, and more.",
                "https://www.kommunicate.io/blog/product-release-notes-october-2025/",
                "Read release notes"),
            KmWhatsNewItem(
                "Brash Solutions automated 500 daily queries with Kommunicate",
                "Customer story",
                "Learn how they diverted phone calls to AI chatbots and scaled support.",
                "https://www.kommunicate.io/blog/brash-solutions/",
                "Read the case study")
        ))
    }
}
