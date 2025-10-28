package com.example.realtimechat.service;

import com.example.realtimechat.model.ChatMessage;
import com.example.realtimechat.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ChatServiceTest {

    private ChatService chatService;

    @BeforeEach
    void setUp() {
        chatService = new ChatService();
    }

    @Test
    void testAddUser() {
        chatService.addUser("user1");
        assertEquals(1, chatService.getActiveUserCount());
    }

    @Test
    void testRemoveUser() {
        chatService.addUser("user1");
        chatService.addUser("user2");
        assertEquals(2, chatService.getActiveUserCount());
        
        chatService.removeUser("user1");
        assertEquals(1, chatService.getActiveUserCount());
    }

    @Test
    void testGetActiveUsers() {
        chatService.addUser("user1");
        chatService.addUser("user2");
        
        List<User> activeUsers = chatService.getActiveUsers();
        assertEquals(2, activeUsers.size());
    }

    @Test
    void testAddMessageToHistory() {
        ChatMessage message = new ChatMessage(
            ChatMessage.MessageType.CHAT,
            "Hello World",
            "user1"
        );
        
        chatService.addMessageToHistory(message);
        List<ChatMessage> history = chatService.getChatHistory();
        
        assertEquals(1, history.size());
        assertEquals("Hello World", history.get(0).getContent());
        assertEquals("user1", history.get(0).getSender());
    }

    @Test
    void testChatHistoryMaxSize() {
        for (int i = 0; i < 150; i++) {
            ChatMessage message = new ChatMessage(
                ChatMessage.MessageType.CHAT,
                "Message " + i,
                "user1"
            );
            chatService.addMessageToHistory(message);
        }
        
        List<ChatMessage> history = chatService.getChatHistory();
        assertTrue(history.size() <= 100);
    }

    @Test
    void testClearHistory() {
        ChatMessage message = new ChatMessage(
            ChatMessage.MessageType.CHAT,
            "Test message",
            "user1"
        );
        chatService.addMessageToHistory(message);
        
        chatService.clearHistory();
        assertEquals(0, chatService.getChatHistory().size());
    }

    @Test
    void testGetActiveUserCount() {
        assertEquals(0, chatService.getActiveUserCount());
        
        chatService.addUser("user1");
        chatService.addUser("user2");
        chatService.addUser("user3");
        
        assertEquals(3, chatService.getActiveUserCount());
    }
}

