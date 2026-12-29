package com.assistent.jarvis.speech

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class AndroidSpeaker(context: Context): Speaker {

    @Volatile private var ready = false
    private val tts: TextToSpeech = TextToSpeech(context.applicationContext) { status ->
        // called on the main thread once the engine has started
        if(status == TextToSpeech.SUCCESS) {
            ready = tts.setLanguage(Locale.UK) >= TextToSpeech.LANG_AVAILABLE
        }
    }

    override fun speak(text: String): Boolean =
        ready && tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "jarvis") == TextToSpeech.SUCCESS

    override fun shutDown() = tts.shutdown()

}