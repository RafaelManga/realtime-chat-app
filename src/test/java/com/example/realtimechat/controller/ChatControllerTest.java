package com.example.realtimechat.controller;

import com.example.realtimechat.model.ChatMessage;
import com.example.realtimechat.service.ChatService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ChatControllerTest {

    @Mock
    private ChatService chatService;

    @InjectMocks
    private ChatController chatController;

    private ChatMessage chatMessage;

    @BeforeEach
    void setUp() {
        chatMessage = new ChatMessage(
            ChatMessage.MessageType.CHAT,
            "Test message",
            "testUser"
        );
    }

    @Test
    void testSendMessage() {
        ChatMessage result = chatController.sendMessage(chatMessage);

        assertNotNull(result);
        assertEquals("Test message", result.getContent());
        assertEquals("testUser", result.getSender());
        verify(chatService, times(1)).addMessageToHistory(any(ChatMessage.class));
    }

    @Test
    void testAddUser() {
        chatMessage.setType(ChatMessage.MessageType.JOIN);
        SimpMessageHeaderAccessor headerAccessor = mock(SimpMessageHeaderAccessor.class);
        Map<String, Object> sessionAttributes = new HashMap<>();
        when(headerAccessor.getSessionAttributes()).thenReturn(sessionAttributes);

        ChatMessage result = chatController.addUser(chatMessage, headerAccessor);

        assertNotNull(result);
        assertEquals("testUser", result.getSender());
        verify(chatService, times(1)).addUser("testUser");
        assertEquals("testUser", sessionAttributes.get("username"));
    }

    @Test
    void testAddUserWithNullSessionAttributes() {
        chatMessage.setType(ChatMessage.MessageType.JOIN);
        SimpMessageHeaderAccessor headerAccessor = mock(SimpMessageHeaderAccessor.class);
        when(headerAccessor.getSessionAttributes()).thenReturn(null);

        ChatMessage result = chatController.addUser(chatMessage, headerAccessor);

        assertNotNull(result);
        verify(chatService, times(1)).addUser("testUser");
    }
}

