package com.assistent.jarvis.ui.ViewModel


import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.assistent.jarvis.speech.AndroidSpeaker
import com.assistent.jarvis.speech.Speaker
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class UiState(val message: String = "Tap to wake Jarvis")

class MainViewModel(private val speaker: Speaker): ViewModel() {

    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state.asStateFlow()

    fun onWakeClicked(){
        val ok = speaker.speak("Good evening, How may i help?")
        _state.update {
            it.copy(message = if (ok) "Speaking..." else "Voice engine isn't ready. Try again.")
        }
    }

    override fun onCleared() = speaker.shutDown()

    companion object{
        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as Application
                MainViewModel(AndroidSpeaker(app))
            }
        }
    }

}