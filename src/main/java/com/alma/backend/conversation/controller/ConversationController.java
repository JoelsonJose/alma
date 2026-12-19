package com.alma.backend.conversation.controller;

import com.alma.backend.conversation.dto.ConversationResponse;
import com.alma.backend.conversation.dto.CreateConversationRequest;
import com.alma.backend.conversation.entity.Conversation;
import com.alma.backend.conversation.service.ConversationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/conversations")
public class ConversationController {

    private final ConversationService conversationService;

    public ConversationController(ConversationService conversationService) {
        this.conversationService = conversationService;
    }

    @PostMapping
    public ResponseEntity<ConversationResponse> createConversation(
            @Valid @RequestBody CreateConversationRequest request) {

        Conversation conversation =
                conversationService.createConversation(request.title());

        ConversationResponse response = new ConversationResponse(
                conversation.getId(),
                conversation.getTitle(),
                conversation.getCreatedAt()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<ConversationResponse> getAllConversations() {
        return conversationService.findAllConversations()
            .stream()
            .map(conversation -> new ConversationResponse(
                    conversation.getId(),
                    conversation.getTitle(),
                    conversation.getCreatedAt()
            ))
            .toList();
}
}