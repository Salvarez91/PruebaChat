package com.sergio.chatbackend.service;

import com.sergio.chatbackend.dto.MessageRequest;
import com.sergio.chatbackend.dto.MessageResponse;
import com.sergio.chatbackend.entity.MessageEntity;
import com.sergio.chatbackend.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService {

    private final MessageRepository repository;

    public MessageService(MessageRepository repository) {
        this.repository = repository;
    }

    public List<MessageResponse> getMessages() {
        return repository.findAllByOrderByCreatedAtAsc()
                .stream()
                .map(message -> new MessageResponse(
                        message.getId(),
                        message.getAuthor(),
                        message.getText(),
                        message.getCreatedAt()
                ))
                .toList();
    }

    public MessageResponse createMessage(MessageRequest request) {
        MessageEntity entity = new MessageEntity(
                request.getAuthor(),
                request.getText(),
                LocalDateTime.now()
        );

        MessageEntity saved = repository.save(entity);

        return new MessageResponse(
                saved.getId(),
                saved.getAuthor(),
                saved.getText(),
                saved.getCreatedAt()
        );
    }
}