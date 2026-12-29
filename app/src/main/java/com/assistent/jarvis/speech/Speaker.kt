package com.assistent.jarvis.speech

interface Speaker {
    // returns false if the engine is not ready or refused the request
    fun speak(text: String): Boolean
    fun shutDown()
}