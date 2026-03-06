package com.sergio.appchat.data.model

data class MessageDto(
    val id: Long,
    val author: String,
    val text: String,
    val createdAt: String
)
