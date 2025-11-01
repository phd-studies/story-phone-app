package com.example.storybook

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.mediapipe.tasks.genai.LlmInference
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    private var llmInference: LlmInference? = null

    fun initializeLlm(context: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                _uiState.update { it.copy(isLoading = true) }
                val options = LlmInference.LlmInferenceOptions.builder()
                    .setModelPath("gemma-3n-e4b-it-int4.task")
                    .setMaxTokens(300)
                    .build()
                llmInference = LlmInference.createFromOptions(
                    context,
                    options
                )
                _uiState.update { it.copy(isLoading = false) }
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.localizedMessage, isLoading = false) }
            }
        }
    }

    fun generateStory(prompt: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(story = "Generating story...") }
            try {
                val result = llmInference?.generateResponse(prompt)
                _uiState.update { it.copy(story = result ?: "Error: Could not generate story.") }
            } catch (e: Exception) {
                _uiState.update { it.copy(story = "Error: ${e.localizedMessage}") }
            }
        }
    }
}

data class UiState(
    val story: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)