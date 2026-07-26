package com.finsight.controller;

import com.finsight.dto.ChatRequest;
import com.finsight.dto.ChatResponse;
import com.finsight.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(
            ChatService chatService) {

        this.chatService = chatService;
    }

    @PostMapping
    public ChatResponse chat(
            @RequestBody ChatRequest request) {

        return chatService.getReply(
                request.getMessage()
        );
    }
}