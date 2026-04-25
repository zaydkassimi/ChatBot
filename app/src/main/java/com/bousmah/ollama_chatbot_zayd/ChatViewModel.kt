package com.bousmah.ollama_chatbot_zayd

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.okhttp.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

class ChatViewModel : ViewModel() {
    private val client = HttpClient(OkHttp) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                prettyPrint = true
                encodeDefaults = true
            })
        }
        install(Logging) {
            level = LogLevel.BODY
        }
        install(HttpTimeout) {
            requestTimeoutMillis = 120000 // 2 minutes
            connectTimeoutMillis = 120000
            socketTimeoutMillis = 120000
        }
    }

    private val _messages = mutableStateListOf<Message>()
    val messages: List<Message> = _messages

    private val _favoriteMessages = mutableStateListOf<Message>()
    val favoriteMessages: List<Message> = _favoriteMessages

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun sendMessage(content: String) {
        if (content.isBlank()) return

        val userMessage = Message(role = "user", content = content)
        _messages.add(userMessage)
        
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response: ChatResponse = client.post("http://10.0.2.2:11434/api/chat") {
                    contentType(ContentType.Application.Json)
                    setBody(ChatRequest(
                        model = "deepseek-r1:8b",
                        messages = _messages.toList(),
                        stream = false
                    ))
                }.body()

                _messages.add(response.message)
            } catch (e: Exception) {
                _messages.add(Message(role = "assistant", content = "Error: ${e.message}"))
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun toggleFavorite(message: Message) {
        if (_favoriteMessages.contains(message)) {
            _favoriteMessages.remove(message)
        } else {
            _favoriteMessages.add(message)
        }
    }

    fun isFavorite(message: Message): Boolean {
        return _favoriteMessages.contains(message)
    }

    override fun onCleared() {
        super.onCleared()
        client.close()
    }
}
