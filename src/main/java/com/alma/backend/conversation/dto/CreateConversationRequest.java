package com.alma.backend.conversation.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateConversationRequest(
        @NotBlank String title
) {
}