package com.sergio.chatbackend.controller;

import com.sergio.chatbackend.dto.MessageRequest;
import com.sergio.chatbackend.dto.MessageResponse;
import com.sergio.chatbackend.service.MessageService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageService service;

    public MessageController(MessageService service) {
        this.service = service;
    }

    @GetMapping
    public List<MessageResponse> getMessages() {
        return service.getMessages();
    }

    @PostMapping
    public MessageResponse createMessage(@Valid @RequestBody MessageRequest request) {
        return service.createMessage(request);
    }
}