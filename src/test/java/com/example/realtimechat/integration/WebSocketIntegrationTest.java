package com.example.realtimechat.integration;

import com.example.realtimechat.model.ChatMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandlerAdapter;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;

import java.lang.reflect.Type;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class WebSocketIntegrationTest {

    @LocalServerPort
    private int port;

    private WebSocketStompClient stompClient;
    private String wsUrl;

    @BeforeEach
    void setUp() {
        wsUrl = "ws://localhost:" + port + "/ws-chat";
        stompClient = new WebSocketStompClient(new StandardWebSocketClient());
        stompClient.setMessageConverter(new MappingJackson2MessageConverter());
    }

    @Test
    void testWebSocketConnection() throws Exception {
        BlockingQueue<ChatMessage> blockingQueue = new LinkedBlockingDeque<>();

        StompSession session = stompClient
            .connect(wsUrl, new StompSessionHandlerAdapter() {})
            .get(5, TimeUnit.SECONDS);

        assertNotNull(session);
        assertTrue(session.isConnected());

        session.subscribe("/topic/public", new StompFrameHandler() {
            @Override
            public Type getPayloadType(StompHeaders headers) {
                return ChatMessage.class;
            }

            @Override
            public void handleFrame(StompHeaders headers, Object payload) {
                blockingQueue.add((ChatMessage) payload);
            }
        });

        ChatMessage message = new ChatMessage(
            ChatMessage.MessageType.CHAT,
            "Test message",
            "testUser"
        );

        session.send("/app/chat.sendMessage", message);

        ChatMessage receivedMessage = blockingQueue.poll(5, TimeUnit.SECONDS);

        assertNotNull(receivedMessage);
        assertEquals("Test message", receivedMessage.getContent());
        assertEquals("testUser", receivedMessage.getSender());

        session.disconnect();
    }

    @Test
    void testUserJoinMessage() throws Exception {
        BlockingQueue<ChatMessage> blockingQueue = new LinkedBlockingDeque<>();

        StompSession session = stompClient
            .connect(wsUrl, new StompSessionHandlerAdapter() {})
            .get(5, TimeUnit.SECONDS);

        session.subscribe("/topic/public", new StompFrameHandler() {
            @Override
            public Type getPayloadType(StompHeaders headers) {
                return ChatMessage.class;
            }

            @Override
            public void handleFrame(StompHeaders headers, Object payload) {
                blockingQueue.add((ChatMessage) payload);
            }
        });

        ChatMessage joinMessage = new ChatMessage(
            ChatMessage.MessageType.JOIN,
            "",
            "newUser"
        );

        session.send("/app/chat.addUser", joinMessage);

        ChatMessage receivedMessage = blockingQueue.poll(5, TimeUnit.SECONDS);

        assertNotNull(receivedMessage);
        assertEquals(ChatMessage.MessageType.JOIN, receivedMessage.getType());
        assertEquals("newUser", receivedMessage.getSender());

        session.disconnect();
    }
}

