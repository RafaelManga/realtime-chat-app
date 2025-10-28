package com.example.realtimechat.integration;

import com.example.realtimechat.model.ChatMessage;
import com.example.realtimechat.model.User;
import com.example.realtimechat.service.ChatService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ChatIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ChatService chatService;

    private String baseUrl;

    @BeforeEach
    void setUp() {
        baseUrl = "http://localhost:" + port + "/api";
        chatService.getActiveUsers().forEach(user -> chatService.removeUser(user.getUsername()));
        chatService.clearHistory();
    }

    @Test
    void testGetActiveUsers() {
        chatService.addUser("user1");
        chatService.addUser("user2");

        ResponseEntity<List<User>> response = restTemplate.exchange(
            baseUrl + "/users",
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<User>>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
    }

    @Test
    void testGetChatHistory() {
        ChatMessage message1 = new ChatMessage(
            ChatMessage.MessageType.CHAT,
            "Hello",
            "user1"
        );
        ChatMessage message2 = new ChatMessage(
            ChatMessage.MessageType.CHAT,
            "World",
            "user2"
        );
        
        chatService.addMessageToHistory(message1);
        chatService.addMessageToHistory(message2);

        ResponseEntity<List<ChatMessage>> response = restTemplate.exchange(
            baseUrl + "/history",
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<ChatMessage>>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
    }

    @Test
    void testGetUserCount() {
        chatService.addUser("user1");
        chatService.addUser("user2");
        chatService.addUser("user3");

        ResponseEntity<Integer> response = restTemplate.getForEntity(
            baseUrl + "/users/count",
            Integer.class
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(3, response.getBody());
    }

    @Test
    void testEmptyActiveUsers() {
        ResponseEntity<List<User>> response = restTemplate.exchange(
            baseUrl + "/users",
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<User>>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
    }

    @Test
    void testEmptyChatHistory() {
        ResponseEntity<List<ChatMessage>> response = restTemplate.exchange(
            baseUrl + "/history",
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<ChatMessage>>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
    }
}

