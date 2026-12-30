package io.kommunicate.models

import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date

/**
 * model class for the feedback response
 *
 * @author shubham
 * @date 25/July/2019
 */
data class KmFeedback(
    var groupId: Int = 0,
    private var id: Int = 0,
    var comments: Array<String>? = null,
    var rating: Int = 0,
    var type: Any? = null,
    var createdAt: String? = null,
    var updatedAt: String? = null,
    var deleteAt: String? = null
) {

    fun isLatestFeedbackSubmitted(messageTimeStamp: Long): Boolean {
        try {
            val calendar = Calendar.getInstance()
            val dateFormat = SimpleDateFormat(timeFormat)
            calendar.time = dateFormat.parse(updatedAt!!)!!
            val messageTimeOffset = Date(messageTimeStamp - Calendar.getInstance().timeZone.getOffset(messageTimeStamp)).time
            return calendar.timeInMillis > messageTimeOffset
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return false
    }

    companion object {
        private const val timeFormat = "yyyy-MM-dd'T'hh:mm:ss.SSS'Z'"
    }
}
