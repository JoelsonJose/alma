package com.alma.backend.conversation.service;

import com.alma.backend.conversation.entity.Conversation;
import com.alma.backend.conversation.repository.ConversationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ConversationService {

    private final ConversationRepository conversationRepository;

    public ConversationService(ConversationRepository conversationRepository) {
        this.conversationRepository = conversationRepository;
    }

    public Conversation createConversation (String title){
        Conversation conversation = new Conversation(title);
        return  conversationRepository.save(conversation);
    }

    public List<Conversation> findAllConversations() {
        return conversationRepository.findAll();
    }

}