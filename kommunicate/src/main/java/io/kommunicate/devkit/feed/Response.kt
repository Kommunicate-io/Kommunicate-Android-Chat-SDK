package io.kommunicate.devkit.feed

data class Response(
    var status: String? = null,
    var response: Any? = null,
    var exception: Exception? = null
) {

    val isSuccess: Boolean
        get() = SUCCESS == status

    companion object {
        const val SUCCESS = "success"
        const val ERROR = "error"
    }
}
