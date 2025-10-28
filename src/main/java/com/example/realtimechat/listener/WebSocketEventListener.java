package com.example.realtimechat.listener;

import com.example.realtimechat.model.ChatMessage;
import com.example.realtimechat.service.ChatService;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
public class WebSocketEventListener {

    private final SimpMessageSendingOperations messagingTemplate;
    private final ChatService chatService;

    public WebSocketEventListener(SimpMessageSendingOperations messagingTemplate, 
                                   ChatService chatService) {
        this.messagingTemplate = messagingTemplate;
        this.chatService = chatService;
    }

    @EventListener
    public void handleWebSocketDisconnectListener(SessionDisconnectEvent event) {
        StompHeaderAccessor headerAccessor = StompHeaderAccessor.wrap(event.getMessage());
        String username = (String) headerAccessor.getSessionAttributes().get("username");
        
        if (username != null) {
            chatService.removeUser(username);
            ChatMessage chatMessage = new ChatMessage(
                ChatMessage.MessageType.LEAVE,
                "",
                username
            );
            messagingTemplate.convertAndSend("/topic/public", chatMessage);
        }
    }
}

