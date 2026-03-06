package com.sergio.appchat.data.repository

import com.sergio.appchat.data.model.SendMessageRequest
import com.sergio.appchat.data.remote.RetrofitProvider

class ChatRepository {

    private val api = RetrofitProvider.api

    suspend fun getMessages() = api.getMessages()

    suspend fun sendMessage(author: String, text: String) {
        api.sendMessage(
            SendMessageRequest(
                author = author,
                text = text
            )
        )
    }
}
