package io.kommunicate.devkit.api.conversation.stat

data class SourceUrl(
    @get:JvmName("getTitle")
    @set:JvmName("setTitle")
    var name: String?,
    var url: String?
) {

    companion object {
        const val SOURCE_URL = "answerSource"
    }
}
