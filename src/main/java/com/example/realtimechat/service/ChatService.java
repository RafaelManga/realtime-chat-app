package com.example.realtimechat.service;

import com.example.realtimechat.model.ChatMessage;
import com.example.realtimechat.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class ChatService {

    private final Set<String> activeUsers = ConcurrentHashMap.newKeySet();
    private final List<ChatMessage> chatHistory = new CopyOnWriteArrayList<>();
    private static final int MAX_HISTORY_SIZE = 100;

    public void addUser(String username) {
        activeUsers.add(username);
    }

    public void removeUser(String username) {
        activeUsers.remove(username);
    }

    public List<User> getActiveUsers() {
        List<User> users = new ArrayList<>();
        for (String username : activeUsers) {
            users.add(new User(username));
        }
        return users;
    }

    public void addMessageToHistory(ChatMessage message) {
        chatHistory.add(message);
        if (chatHistory.size() > MAX_HISTORY_SIZE) {
            chatHistory.remove(0);
        }
    }

    public List<ChatMessage> getChatHistory() {
        return new ArrayList<>(chatHistory);
    }

    public int getActiveUserCount() {
        return activeUsers.size();
    }

    public void clearHistory() {
        chatHistory.clear();
    }
}

