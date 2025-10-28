package com.example.realtimechat.controller;

import com.example.realtimechat.model.ChatMessage;
import com.example.realtimechat.model.User;
import com.example.realtimechat.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ChatRestController {

    private final ChatService chatService;

    public ChatRestController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getActiveUsers() {
        return ResponseEntity.ok(chatService.getActiveUsers());
    }

    @GetMapping("/history")
    public ResponseEntity<List<ChatMessage>> getChatHistory() {
        return ResponseEntity.ok(chatService.getChatHistory());
    }

    @GetMapping("/users/count")
    public ResponseEntity<Integer> getUserCount() {
        return ResponseEntity.ok(chatService.getActiveUserCount());
    }
}

