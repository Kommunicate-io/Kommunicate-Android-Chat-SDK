package io.kommunicate.ui

import android.content.Context
import android.text.TextUtils
import io.kommunicate.commons.json.JsonMarker
import io.kommunicate.ui.kommunicate.KmPrefSettings

data class KmSpeechSetting(
    @get:JvmName("isEnabled")
    var enabled: Boolean = false,
    var languageCode: String? = null,
    @get:JvmName("isSendMessageOnSpeechEnd")
    var sendMessageOnSpeechEnd: Boolean = false
) : JsonMarker() {

    companion object {
        @JvmStatic
        fun getSpeechToTextLanguageCode(context: Context?, customizationSettings: CustomizationSettings): String? {
            if (!TextUtils.isEmpty(KmPrefSettings.getInstance(context).speechToTextLanguage)) {
                return KmPrefSettings.getInstance(context).speechToTextLanguage
            }
            return customizationSettings.speechToText.languageCode
        }

        @JvmStatic
        fun getTextToSpeechLanguageCode(context: Context?, customizationSettings: CustomizationSettings): String? {
            if (!TextUtils.isEmpty(KmPrefSettings.getInstance(context).textToSpeechLanguage)) {
                return KmPrefSettings.getInstance(context).textToSpeechLanguage
            }
            return customizationSettings.textToSpeech.languageCode
        }
    }
}
