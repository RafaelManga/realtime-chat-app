package com.example.realtimechat.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChatMessageTest {

    @Test
    void testChatMessageCreation() {
        ChatMessage message = new ChatMessage(
            ChatMessage.MessageType.CHAT,
            "Test content",
            "testUser"
        );

        assertEquals(ChatMessage.MessageType.CHAT, message.getType());
        assertEquals("Test content", message.getContent());
        assertEquals("testUser", message.getSender());
        assertNotNull(message.getTimestamp());
    }

    @Test
    void testDefaultConstructor() {
        ChatMessage message = new ChatMessage();
        
        assertNotNull(message.getTimestamp());
    }

    @Test
    void testSetters() {
        ChatMessage message = new ChatMessage();
        message.setType(ChatMessage.MessageType.JOIN);
        message.setContent("Joined");
        message.setSender("newUser");

        assertEquals(ChatMessage.MessageType.JOIN, message.getType());
        assertEquals("Joined", message.getContent());
        assertEquals("newUser", message.getSender());
    }

    @Test
    void testMessageTypes() {
        assertNotNull(ChatMessage.MessageType.CHAT);
        assertNotNull(ChatMessage.MessageType.JOIN);
        assertNotNull(ChatMessage.MessageType.LEAVE);
    }
}

