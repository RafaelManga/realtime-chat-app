package com.example.realtimechat.controller;

import com.example.realtimechat.model.ChatMessage;
import com.example.realtimechat.model.User;
import com.example.realtimechat.service.ChatService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ChatRestControllerTest {

    @Mock
    private ChatService chatService;

    @InjectMocks
    private ChatRestController chatRestController;

    @BeforeEach
    void setUp() {
    }

    @Test
    void testGetActiveUsers() {
        User user1 = new User("user1");
        User user2 = new User("user2");
        List<User> users = Arrays.asList(user1, user2);
        
        when(chatService.getActiveUsers()).thenReturn(users);

        ResponseEntity<List<User>> response = chatRestController.getActiveUsers();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        verify(chatService, times(1)).getActiveUsers();
    }

    @Test
    void testGetChatHistory() {
        ChatMessage msg1 = new ChatMessage(
            ChatMessage.MessageType.CHAT,
            "Hello",
            "user1"
        );
        ChatMessage msg2 = new ChatMessage(
            ChatMessage.MessageType.CHAT,
            "Hi",
            "user2"
        );
        List<ChatMessage> history = Arrays.asList(msg1, msg2);
        
        when(chatService.getChatHistory()).thenReturn(history);

        ResponseEntity<List<ChatMessage>> response = chatRestController.getChatHistory();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        verify(chatService, times(1)).getChatHistory();
    }

    @Test
    void testGetUserCount() {
        when(chatService.getActiveUserCount()).thenReturn(5);

        ResponseEntity<Integer> response = chatRestController.getUserCount();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(5, response.getBody());
        verify(chatService, times(1)).getActiveUserCount();
    }
}

