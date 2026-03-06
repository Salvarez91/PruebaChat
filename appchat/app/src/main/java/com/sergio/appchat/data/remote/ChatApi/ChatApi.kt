package com.sergio.appchat.data.remote

import com.sergio.appchat.data.model.MessageDto
import com.sergio.appchat.data.model.SendMessageRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ChatApi {

    @GET("messages")
    suspend fun getMessages(): List<MessageDto>

    @POST("messages")
    suspend fun sendMessage(@Body request: SendMessageRequest): MessageDto
}
