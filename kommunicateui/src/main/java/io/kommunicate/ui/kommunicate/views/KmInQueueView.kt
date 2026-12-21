package io.kommunicate.ui.kommunicate.views

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import io.kommunicate.ui.CustomizationSettings
import io.kommunicate.ui.R

class KmInQueueView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayout(context, attrs, defStyleAttr) {

    val awayMessageTv: TextView

    init {
        LayoutInflater.from(context).inflate(R.layout.km_in_queue_layout, this, true)
        awayMessageTv = findViewById(R.id.km_in_queue_message)
    }

    fun setupInQueueMessage(rank: Int) {
        awayMessageTv.text = if (rank != 0) context.getString(R.string.in_queue_position, rank.toString()) else null
        visibility = if (rank != 0) VISIBLE else GONE
    }

    fun setupTheme(isDarkModeEnabled: Boolean, customizationSettings: CustomizationSettings) {
        setBackgroundColor(ContextCompat.getColor(context, if (isDarkModeEnabled) R.color.km_in_queue_background_dark else R.color.km_in_queue_background))
        awayMessageTv.setTextColor(ContextCompat.getColor(context, if (isDarkModeEnabled) R.color.km_in_queue_text_dark else R.color.km_in_queue_text))
    }
}
