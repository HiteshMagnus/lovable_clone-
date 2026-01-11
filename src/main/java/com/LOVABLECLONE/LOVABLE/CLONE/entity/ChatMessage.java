package com.LOVABLECLONE.LOVABLE.CLONE.entity;

import com.LOVABLECLONE.LOVABLE.CLONE.enums.MessageRole;

import java.time.Instant;

public class ChatMessage {

    Long id;
    ChatSession chatSession;

    MessageRole role;

    String content;

    String toolCalls;

    Integer tokensUsed;

    Instant createdAt;


}
