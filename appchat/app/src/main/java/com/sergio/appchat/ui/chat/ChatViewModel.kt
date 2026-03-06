package com.sergio.appchat.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sergio.appchat.data.model.MessageDto
import com.sergio.appchat.data.repository.ChatRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ChatUiState(
    val messages: List<MessageDto> = emptyList(),
    val currentText: String = "",
    val selectedRole: String = "Mayor",
    val error: String? = null,
    val isLoading: Boolean = false
)

class ChatViewModel : ViewModel() {

    private val repository = ChatRepository()

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    private var pollingJob: Job? = null

    init {
        startPolling()
    }

    fun onTextChange(value: String) {
        _uiState.value = _uiState.value.copy(currentText = value)
    }

    fun onRoleChange(value: String) {
        _uiState.value = _uiState.value.copy(selectedRole = value)
    }

    fun sendMessage() {
        val text = _uiState.value.currentText.trim()
        val role = _uiState.value.selectedRole

        if (text.isBlank()) return

        viewModelScope.launch {
            try {
                repository.sendMessage(role, text)
                _uiState.value = _uiState.value.copy(currentText = "", error = null)
                loadMessages()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }

    private fun startPolling() {
        pollingJob?.cancel()
        pollingJob = viewModelScope.launch {
            while (true) {
                loadMessages()
                delay(3000)
            }
        }
    }

    private suspend fun loadMessages() {
        try {
            val messages = repository.getMessages()
            _uiState.value = _uiState.value.copy(messages = messages, error = null)
        } catch (e: Exception) {
            _uiState.value = _uiState.value.copy(error = e.message)
        }
    }

    override fun onCleared() {
        pollingJob?.cancel()
        super.onCleared()
    }
}